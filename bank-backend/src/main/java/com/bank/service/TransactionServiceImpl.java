package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.TransactionMapper;
import com.bank.model.dto.request.CreateTransactionRequest;
import com.bank.model.dto.response.PageResponse;
import com.bank.model.dto.response.TransactionResponse;
import com.bank.model.entity.Account;
import com.bank.model.entity.Transaction;
import com.bank.model.enums.AccountStatus;
import com.bank.model.enums.TransactionType;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper transactionMapper;

    @Override
    @Transactional
    public TransactionResponse create(CreateTransactionRequest request) {
        log.info("Processing {} of {} for account: {}", request.type(), request.amount(), request.accountId());

        // Only allow DEPOSIT, WITHDRAWAL, TRANSFER_OUT from the public API
        return switch (request.type()) {
            case DEPOSIT -> handleDeposit(request);
            case WITHDRAWAL -> handleWithdrawal(request);
            case TRANSFER_OUT -> handleTransfer(request);
            case TRANSFER_IN -> throw new BusinessException(
                    "TRANSFER_IN cannot be created directly. Use TRANSFER_OUT from the source account.");
        };
    }

    @Override
    public TransactionResponse findById(UUID id) {
        return transactionRepository.findById(id)
                .map(transactionMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", id));
    }

    @Override
    public PageResponse<TransactionResponse> findByAccount(UUID accountId, Pageable pageable) {
        if (!accountRepository.existsById(accountId)) {
            throw new ResourceNotFoundException("Account", accountId);
        }
        return PageResponse.from(
                transactionRepository.findByAccountId(accountId, pageable)
                        .map(transactionMapper::toResponse)
        );
    }

    private TransactionResponse handleDeposit(CreateTransactionRequest request) {
        var account = getActiveAccountForUpdate(request.accountId());
        account.setBalance(account.getBalance().add(request.amount()));
        accountRepository.save(account);

        var tx = buildTransaction(account, null, TransactionType.DEPOSIT, request.amount(), request.description());
        return transactionMapper.toResponse(transactionRepository.save(tx));
    }

    private TransactionResponse handleWithdrawal(CreateTransactionRequest request) {
        var account = getActiveAccountForUpdate(request.accountId());
        assertSufficientFunds(account, request.amount());

        account.setBalance(account.getBalance().subtract(request.amount()));
        accountRepository.save(account);

        var tx = buildTransaction(account, null, TransactionType.WITHDRAWAL, request.amount(), request.description());
        return transactionMapper.toResponse(transactionRepository.save(tx));
    }

    private TransactionResponse handleTransfer(CreateTransactionRequest request) {
        if (request.targetAccountId() == null) {
            throw new BusinessException("Target account ID is required for TRANSFER");
        }
        if (request.accountId().equals(request.targetAccountId())) {
            throw new BusinessException("Cannot transfer to the same account");
        }

        var source = getActiveAccountForUpdate(request.accountId());
        var target = getActiveAccountForUpdate(request.targetAccountId());

        assertSufficientFunds(source, request.amount());

        source.setBalance(source.getBalance().subtract(request.amount()));
        target.setBalance(target.getBalance().add(request.amount()));

        accountRepository.save(source);
        accountRepository.save(target);

        // Two ledger entries — one per side
        var debit  = buildTransaction(source, target, TransactionType.TRANSFER_OUT, request.amount(), request.description());
        var credit = buildTransaction(target, source, TransactionType.TRANSFER_IN,  request.amount(), request.description());

        // Share the same reference number so both sides can be linked
        String sharedRef = debit.getReferenceNumber();
        credit.setReferenceNumber(sharedRef + "-IN");

        transactionRepository.save(debit);
        transactionRepository.save(credit);

        log.info("Transfer {} → {}: {} {}", source.getAccountNumber(), target.getAccountNumber(),
                request.amount(), source.getCurrency());

        return transactionMapper.toResponse(debit);
    }

    private Account getActiveAccountForUpdate(UUID accountId) {
        var account = accountRepository.findByIdForUpdate(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account", accountId));
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new BusinessException("Account %s is not active".formatted(account.getAccountNumber()));
        }
        return account;
    }

    private void assertSufficientFunds(Account account, BigDecimal amount) {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(account.getAccountNumber(), account.getBalance(), amount);
        }
    }

    private Transaction buildTransaction(Account account, Account referenceAccount,
                                         TransactionType type, BigDecimal amount, String description) {
        var tx = new Transaction();
        tx.setAccount(account);
        tx.setReferenceAccount(referenceAccount);
        tx.setTransactionType(type);
        tx.setAmount(amount);
        tx.setCurrency(account.getCurrency());
        tx.setDescription(description);
        tx.setReferenceNumber(generateReferenceNumber());
        return tx;
    }

    private String generateReferenceNumber() {
        String ref;
        do {
            ref = "TXN" + Instant.now().toEpochMilli() + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        } while (transactionRepository.existsByReferenceNumber(ref));
        return ref;
    }
}

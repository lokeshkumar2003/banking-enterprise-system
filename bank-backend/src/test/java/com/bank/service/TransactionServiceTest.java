package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.TransactionMapper;
import com.bank.model.dto.request.CreateTransactionRequest;
import com.bank.model.dto.response.TransactionResponse;
import com.bank.model.entity.Account;
import com.bank.model.entity.Transaction;
import com.bank.model.enums.AccountStatus;
import com.bank.model.enums.AccountType;
import com.bank.model.enums.TransactionStatus;
import com.bank.model.enums.TransactionType;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock TransactionRepository transactionRepository;
    @Mock AccountRepository accountRepository;
    @Mock TransactionMapper transactionMapper;

    @InjectMocks TransactionServiceImpl transactionService;

    private Account account;
    private final UUID accountId = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        account = new Account();
        account.setAccountNumber("ACC0000000001");
        account.setStatus(AccountStatus.ACTIVE);
        account.setBalance(BigDecimal.valueOf(500));
        account.setCurrency("USD");
    }

    @Test
    void deposit_increasesBalance() {
        var request = new CreateTransactionRequest(accountId, TransactionType.DEPOSIT,
                BigDecimal.valueOf(200), "Salary", null);
        var tx = new Transaction();

        when(accountRepository.findByIdForUpdate(accountId)).thenReturn(Optional.of(account));
        when(transactionRepository.existsByReferenceNumber(any())).thenReturn(false);
        when(transactionRepository.save(any())).thenReturn(tx);
        when(transactionMapper.toResponse(tx)).thenReturn(mockTxResponse());

        transactionService.create(request);

        assertThat(account.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(700));
        verify(accountRepository).save(account);
    }

    @Test
    void withdrawal_decreasesBalance() {
        var request = new CreateTransactionRequest(accountId, TransactionType.WITHDRAWAL,
                BigDecimal.valueOf(100), "ATM", null);
        var tx = new Transaction();

        when(accountRepository.findByIdForUpdate(accountId)).thenReturn(Optional.of(account));
        when(transactionRepository.existsByReferenceNumber(any())).thenReturn(false);
        when(transactionRepository.save(any())).thenReturn(tx);
        when(transactionMapper.toResponse(tx)).thenReturn(mockTxResponse());

        transactionService.create(request);

        assertThat(account.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(400));
    }

    @Test
    void withdrawal_insufficientFunds_throwsException() {
        var request = new CreateTransactionRequest(accountId, TransactionType.WITHDRAWAL,
                BigDecimal.valueOf(1000), "ATM", null);

        when(accountRepository.findByIdForUpdate(accountId)).thenReturn(Optional.of(account));

        assertThatThrownBy(() -> transactionService.create(request))
                .isInstanceOf(InsufficientFundsException.class);

        verify(transactionRepository, never()).save(any());
    }

    @Test
    void transfer_sameAccount_throwsBusinessException() {
        // same-account check fires before any repo call — no stub needed
        var request = new CreateTransactionRequest(accountId, TransactionType.TRANSFER_OUT,
                BigDecimal.valueOf(100), "Self", accountId);

        assertThatThrownBy(() -> transactionService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("same account");
    }

    @Test
    void transfer_noTargetAccount_throwsBusinessException() {
        // null-target check fires before any repo call — no stub needed
        var request = new CreateTransactionRequest(accountId, TransactionType.TRANSFER_OUT,
                BigDecimal.valueOf(100), null, null);

        assertThatThrownBy(() -> transactionService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Target account");
    }

    @Test
    void transfer_inactiveAccount_throwsBusinessException() {
        account.setStatus(AccountStatus.INACTIVE);
        var request = new CreateTransactionRequest(accountId, TransactionType.DEPOSIT,
                BigDecimal.valueOf(100), null, null);

        when(accountRepository.findByIdForUpdate(accountId)).thenReturn(Optional.of(account));

        assertThatThrownBy(() -> transactionService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("not active");
    }

    @Test
    void createTransferIn_directlyThrows() {
        var request = new CreateTransactionRequest(accountId, TransactionType.TRANSFER_IN,
                BigDecimal.valueOf(100), null, null);

        assertThatThrownBy(() -> transactionService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("TRANSFER_IN");
    }

    @Test
    void findById_notFound_throwsResourceNotFoundException() {
        var id = UUID.randomUUID();
        when(transactionRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> transactionService.findById(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    private TransactionResponse mockTxResponse() {
        return new TransactionResponse(UUID.randomUUID(), accountId, "ACC0000000001",
                null, null, TransactionType.DEPOSIT, TransactionStatus.COMPLETED,
                BigDecimal.valueOf(200), "USD", null, "TXN123", null);
    }
}

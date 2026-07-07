package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.AccountMapper;
import com.bank.model.dto.request.CreateAccountRequest;
import com.bank.model.dto.request.UpdateAccountStatusRequest;
import com.bank.model.dto.response.AccountResponse;
import com.bank.model.dto.response.PageResponse;
import com.bank.model.entity.Account;
import com.bank.model.enums.AccountStatus;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.util.AccountNumberGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountNumberGenerator accountNumberGenerator;
    private final AccountMapper accountMapper;

    @Override
    @Transactional
    public AccountResponse create(CreateAccountRequest request) {
        log.info("Creating {} account for customer: {}", request.accountType(), request.customerId());

        var customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", request.customerId()));

        var account = new Account();
        account.setCustomer(customer);
        account.setAccountType(request.accountType());
        account.setAccountNumber(generateUniqueAccountNumber());
        account.setCurrency(request.currency());
        account.setStatus(AccountStatus.ACTIVE);

        var saved = accountRepository.save(account);
        log.info("Account created: {} for customer: {}", saved.getAccountNumber(), request.customerId());

        return accountMapper.toResponse(saved);
    }

    @Override
    public AccountResponse findById(UUID id) {
        return accountRepository.findById(id)
                .map(accountMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id));
    }

    @Override
    public PageResponse<AccountResponse> findAll(UUID customerId, Pageable pageable) {
        var page = (customerId != null)
                ? accountRepository.findByCustomerId(customerId, pageable)
                : accountRepository.findAll(pageable);
        return PageResponse.from(page.map(accountMapper::toResponse));
    }

    @Override
    @Transactional
    public AccountResponse updateStatus(UUID id, UpdateAccountStatusRequest request) {
        log.info("Updating account {} status to {}", id, request.status());

        var account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id));

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BusinessException("Cannot change status of a closed account");
        }

        account.setStatus(request.status());
        return accountMapper.toResponse(accountRepository.save(account));
    }

    private String generateUniqueAccountNumber() {
        String number;
        int attempts = 0;
        do {
            if (++attempts > 10) {
                throw new BusinessException("Failed to generate unique account number");
            }
            number = accountNumberGenerator.generate();
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }
}

package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.AccountMapper;
import com.bank.model.dto.request.CreateAccountRequest;
import com.bank.model.dto.request.UpdateAccountStatusRequest;
import com.bank.model.dto.response.AccountResponse;
import com.bank.model.entity.Account;
import com.bank.model.entity.Customer;
import com.bank.model.enums.AccountStatus;
import com.bank.model.enums.AccountType;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.util.AccountNumberGenerator;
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
class AccountServiceTest {

    @Mock AccountRepository accountRepository;
    @Mock CustomerRepository customerRepository;
    @Mock AccountNumberGenerator accountNumberGenerator;
    @Mock AccountMapper accountMapper;

    @InjectMocks AccountServiceImpl accountService;

    private Customer customer;
    private Account account;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setFirstName("Jane");
        customer.setLastName("Doe");

        account = new Account();
        account.setCustomer(customer);
        account.setAccountNumber("ACC0000000001");
        account.setAccountType(AccountType.CHECKING);
        account.setStatus(AccountStatus.ACTIVE);
        account.setBalance(BigDecimal.valueOf(1000));
        account.setCurrency("USD");
    }

    @Test
    void create_success() {
        var customerId = UUID.randomUUID();
        var request = new CreateAccountRequest(customerId, AccountType.CHECKING, "USD");

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(accountNumberGenerator.generate()).thenReturn("ACC0000000001");
        when(accountRepository.existsByAccountNumber("ACC0000000001")).thenReturn(false);
        when(accountRepository.save(any(Account.class))).thenReturn(account);
        when(accountMapper.toResponse(account)).thenReturn(mockResponse());

        var result = accountService.create(request);
        assertThat(result).isNotNull();
        verify(accountRepository).save(any(Account.class));
    }

    @Test
    void create_customerNotFound_throwsResourceNotFoundException() {
        var customerId = UUID.randomUUID();
        var request = new CreateAccountRequest(customerId, AccountType.SAVINGS, "USD");

        when(customerRepository.findById(customerId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> accountService.create(request))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void updateStatus_closedAccount_throwsBusinessException() {
        var id = UUID.randomUUID();
        account.setStatus(AccountStatus.CLOSED);

        when(accountRepository.findById(id)).thenReturn(Optional.of(account));

        assertThatThrownBy(() -> accountService.updateStatus(id, new UpdateAccountStatusRequest(AccountStatus.ACTIVE)))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("closed");
    }

    @Test
    void updateStatus_success() {
        var id = UUID.randomUUID();
        when(accountRepository.findById(id)).thenReturn(Optional.of(account));
        when(accountRepository.save(account)).thenReturn(account);
        when(accountMapper.toResponse(account)).thenReturn(mockResponse());

        var result = accountService.updateStatus(id, new UpdateAccountStatusRequest(AccountStatus.INACTIVE));
        assertThat(result).isNotNull();
        assertThat(account.getStatus()).isEqualTo(AccountStatus.INACTIVE);
    }

    private AccountResponse mockResponse() {
        return new AccountResponse(UUID.randomUUID(), UUID.randomUUID(), "Jane Doe",
                "ACC0000000001", AccountType.CHECKING, AccountStatus.ACTIVE,
                BigDecimal.valueOf(1000), "USD", null, null);
    }
}

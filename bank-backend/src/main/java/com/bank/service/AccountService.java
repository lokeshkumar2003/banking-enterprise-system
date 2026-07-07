package com.bank.service;

import com.bank.model.dto.request.CreateAccountRequest;
import com.bank.model.dto.request.UpdateAccountStatusRequest;
import com.bank.model.dto.response.AccountResponse;
import com.bank.model.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface AccountService {

    AccountResponse create(CreateAccountRequest request);

    AccountResponse findById(UUID id);

    PageResponse<AccountResponse> findAll(UUID customerId, Pageable pageable);

    AccountResponse updateStatus(UUID id, UpdateAccountStatusRequest request);
}

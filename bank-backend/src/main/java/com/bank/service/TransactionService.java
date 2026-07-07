package com.bank.service;

import com.bank.model.dto.request.CreateTransactionRequest;
import com.bank.model.dto.response.PageResponse;
import com.bank.model.dto.response.TransactionResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TransactionService {

    TransactionResponse create(CreateTransactionRequest request);

    TransactionResponse findById(UUID id);

    PageResponse<TransactionResponse> findByAccount(UUID accountId, Pageable pageable);
}

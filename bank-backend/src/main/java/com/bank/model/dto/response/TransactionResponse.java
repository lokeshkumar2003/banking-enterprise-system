package com.bank.model.dto.response;

import com.bank.model.enums.TransactionStatus;
import com.bank.model.enums.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionResponse(
        UUID id,
        UUID accountId,
        String accountNumber,
        UUID referenceAccountId,
        String referenceAccountNumber,
        TransactionType transactionType,
        TransactionStatus status,
        BigDecimal amount,
        String currency,
        String description,
        String referenceNumber,
        Instant createdAt
) {}

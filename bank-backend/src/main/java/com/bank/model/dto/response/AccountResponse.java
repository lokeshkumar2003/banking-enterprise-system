package com.bank.model.dto.response;

import com.bank.model.enums.AccountStatus;
import com.bank.model.enums.AccountType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        UUID customerId,
        String customerName,
        String accountNumber,
        AccountType accountType,
        AccountStatus status,
        BigDecimal balance,
        String currency,
        Instant createdAt,
        Instant updatedAt
) {}

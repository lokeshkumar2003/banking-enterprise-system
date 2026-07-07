package com.bank.model.dto.response;

import com.bank.model.enums.CustomerType;
import com.bank.model.enums.KycStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String email,
        String firstName,
        String lastName,
        String fullName,
        String phone,
        LocalDate dateOfBirth,
        String address,
        String nationalId,
        CustomerType customerType,
        KycStatus kycStatus,
        String segment,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {}

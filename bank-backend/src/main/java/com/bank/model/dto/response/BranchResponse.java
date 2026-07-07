package com.bank.model.dto.response;

import com.bank.model.enums.BranchType;

import java.time.Instant;
import java.util.UUID;

public record BranchResponse(
        UUID id,
        String code,
        String name,
        BranchType branchType,
        String street,
        String city,
        String state,
        String postalCode,
        String country,
        String phone,
        String email,
        UUID managerId,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {}

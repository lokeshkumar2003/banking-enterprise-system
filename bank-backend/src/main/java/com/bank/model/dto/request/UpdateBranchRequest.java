package com.bank.model.dto.request;

import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateBranchRequest(
        @Size(max = 100)
        String name,

        @Size(max = 255)
        String street,

        @Size(max = 100)
        String city,

        @Size(max = 100)
        String state,

        @Size(max = 20)
        String postalCode,

        @Size(max = 2)
        String country,

        @Size(max = 20)
        String phone,

        @Size(max = 255)
        String email,

        UUID managerId,

        Boolean isActive
) {}

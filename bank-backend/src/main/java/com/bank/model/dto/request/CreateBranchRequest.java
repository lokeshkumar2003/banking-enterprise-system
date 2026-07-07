package com.bank.model.dto.request;

import com.bank.model.enums.BranchType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBranchRequest(
        @NotBlank(message = "Branch code is required")
        @Size(max = 20)
        String code,

        @NotBlank(message = "Branch name is required")
        @Size(max = 100)
        String name,

        BranchType branchType,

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
        String email
) {}

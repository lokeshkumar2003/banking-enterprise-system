package com.bank.model.dto.request;

import com.bank.model.enums.EmployeeStatus;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateEmployeeRequest(
        @Size(max = 100)
        String firstName,

        @Size(max = 100)
        String lastName,

        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Phone must be a valid number")
        String phone,

        @Size(max = 100)
        String position,

        @Size(max = 100)
        String department,

        UUID branchId,

        EmployeeStatus empStatus
) {}

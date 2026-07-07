package com.bank.model.dto.request;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.UUID;

public record CreateEmployeeRequest(
        @NotBlank(message = "First name is required")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100)
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 255)
        String email,

        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Phone must be a valid number")
        String phone,

        @Size(max = 100)
        String position,

        @Size(max = 100)
        String department,

        UUID branchId,

        @PastOrPresent(message = "Hire date cannot be in the future")
        LocalDate hireDate
) {}

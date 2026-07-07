package com.bank.model.dto.response;

import com.bank.model.enums.EmployeeStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        String employeeCode,
        String firstName,
        String lastName,
        String fullName,
        String email,
        String phone,
        String position,
        String department,
        UUID branchId,
        String branchName,
        UUID userId,
        LocalDate hireDate,
        EmployeeStatus empStatus,
        Instant createdAt,
        Instant updatedAt
) {}

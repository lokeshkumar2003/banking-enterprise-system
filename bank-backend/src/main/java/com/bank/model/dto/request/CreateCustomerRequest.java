package com.bank.model.dto.request;

import com.bank.model.enums.CustomerType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateCustomerRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 255, message = "Email must not exceed 255 characters")
        String email,

        @NotBlank(message = "First name is required")
        @Size(max = 100, message = "First name must not exceed 100 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100, message = "Last name must not exceed 100 characters")
        String lastName,

        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Phone must be a valid number (7-15 digits, optional + prefix)")
        String phone,

        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        String address,

        @Size(max = 50)
        String nationalId,

        CustomerType customerType,

        @Size(max = 50)
        String segment
) {}

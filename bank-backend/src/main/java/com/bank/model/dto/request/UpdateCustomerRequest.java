package com.bank.model.dto.request;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateCustomerRequest(

        @Size(max = 100, message = "First name must not exceed 100 characters")
        String firstName,

        @Size(max = 100, message = "Last name must not exceed 100 characters")
        String lastName,

        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Phone must be a valid number (7-15 digits, optional + prefix)")
        String phone,

        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        String address,

        @Size(max = 50)
        String nationalId,

        @Size(max = 50)
        String segment
) {}

package com.bank.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateProfileRequest(

        @NotBlank
        @Size(max = 200)
        String fullName,

        @Size(max = 20)
        String phone,

        LocalDate dateOfBirth,

        @Size(max = 1000)
        String bio,

        @Size(max = 500)
        String avatarUrl
) {}

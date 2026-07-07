package com.bank.model.dto.response;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

public record UserProfileResponse(
        UUID id,
        String fullName,
        String phone,
        LocalDate dateOfBirth,
        String bio,
        String avatarUrl,
        Set<String> roles
) {}

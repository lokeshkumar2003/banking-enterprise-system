package com.bank.model.dto.response;

import java.util.Set;
import java.util.UUID;

public record AuthUserResponse(
        UUID userId,
        String email,
        String fullName,
        String avatarUrl,
        Set<String> roles,
        Set<String> permissions
) {}

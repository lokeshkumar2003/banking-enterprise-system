package com.bank.controller;

import com.bank.auth.BankUserDetails;
import com.bank.model.dto.response.AuthUserResponse;
import com.bank.model.entity.UserProfile;
import com.bank.repository.UserProfileRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/auth")
@Tag(name = "Authentication")
@RequiredArgsConstructor
public class AuthController {

    private final UserProfileRepository userProfileRepository;

    @GetMapping("/me")
    @Operation(summary = "Get current authenticated user", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<AuthUserResponse> me(@AuthenticationPrincipal BankUserDetails principal) {
        log.debug("GET /v1/auth/me for userId={}", principal.getUserId());

        String fullName = null;
        String avatarUrl = null;
        UserProfile profile = userProfileRepository.findById(principal.getUserId()).orElse(null);
        if (profile != null) {
            fullName = profile.getFullName();
            avatarUrl = profile.getAvatarUrl();
        }

        AuthUserResponse response = new AuthUserResponse(
                principal.getUserId(),
                principal.getEmail(),
                fullName,
                avatarUrl,
                principal.getRoles(),
                principal.getPermissions()
        );

        return ResponseEntity.ok(response);
    }
}

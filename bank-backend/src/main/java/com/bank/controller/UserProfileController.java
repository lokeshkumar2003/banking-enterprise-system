package com.bank.controller;

import com.bank.auth.BankUserDetails;
import com.bank.model.dto.request.UpdateProfileRequest;
import com.bank.model.dto.response.UserProfileResponse;
import com.bank.model.entity.UserProfile;
import com.bank.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/v1/users")
@Tag(name = "User Profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @GetMapping("/me")
    @Operation(summary = "Get current user profile", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<UserProfileResponse> getMyProfile(@AuthenticationPrincipal BankUserDetails principal) {
        log.debug("GET /v1/users/me for userId={}", principal.getUserId());
        UserProfile profile = userProfileService.getProfile(principal.getUserId());
        return ResponseEntity.ok(toResponse(profile, principal.getRoles()));
    }

    @PutMapping("/me")
    @Operation(summary = "Update current user profile", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<UserProfileResponse> updateMyProfile(
            @AuthenticationPrincipal BankUserDetails principal,
            @Valid @RequestBody UpdateProfileRequest request) {
        log.debug("PUT /v1/users/me for userId={}", principal.getUserId());
        UserProfile updated = userProfileService.updateProfile(principal.getUserId(), request);
        return ResponseEntity.ok(toResponse(updated, principal.getRoles()));
    }

    private UserProfileResponse toResponse(UserProfile profile, java.util.Set<String> roles) {
        return new UserProfileResponse(
                profile.getId(),
                profile.getFullName(),
                profile.getPhone(),
                profile.getDateOfBirth(),
                profile.getBio(),
                profile.getAvatarUrl(),
                roles
        );
    }
}

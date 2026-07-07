package com.bank.service;

import com.bank.exception.ResourceNotFoundException;
import com.bank.model.dto.request.UpdateProfileRequest;
import com.bank.model.entity.UserProfile;
import com.bank.repository.UserProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserProfileServiceTest {

    @Mock
    private UserProfileRepository userProfileRepository;

    @InjectMocks
    private UserProfileServiceImpl userProfileService;

    private UUID userId;
    private UserProfile profile;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        profile = UserProfile.builder()
                .id(userId)
                .fullName("Jane Doe")
                .phone("+1234567890")
                .dateOfBirth(LocalDate.of(1990, 1, 15))
                .bio("Test bio")
                .avatarUrl("https://example.com/avatar.png")
                .isDeleted(false)
                .version(0)
                .build();
    }

    @Test
    void getProfile_found_returnsProfile() {
        when(userProfileRepository.findById(userId)).thenReturn(Optional.of(profile));

        UserProfile result = userProfileService.getProfile(userId);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(userId);
        assertThat(result.getFullName()).isEqualTo("Jane Doe");
        verify(userProfileRepository).findById(userId);
    }

    @Test
    void getProfile_notFound_throwsResourceNotFoundException() {
        when(userProfileRepository.findById(userId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userProfileService.getProfile(userId))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("UserProfile")
                .hasMessageContaining(userId.toString());

        verify(userProfileRepository).findById(userId);
    }

    @Test
    void updateProfile_existingUser_updatesAndReturns() {
        UpdateProfileRequest request = new UpdateProfileRequest(
                "John Updated",
                "+9876543210",
                LocalDate.of(1985, 6, 20),
                "Updated bio",
                "https://example.com/new-avatar.png"
        );

        when(userProfileRepository.findById(userId)).thenReturn(Optional.of(profile));
        when(userProfileRepository.save(any(UserProfile.class))).thenAnswer(inv -> inv.getArgument(0));

        UserProfile result = userProfileService.updateProfile(userId, request);

        assertThat(result.getFullName()).isEqualTo("John Updated");
        assertThat(result.getPhone()).isEqualTo("+9876543210");
        assertThat(result.getDateOfBirth()).isEqualTo(LocalDate.of(1985, 6, 20));
        assertThat(result.getBio()).isEqualTo("Updated bio");
        assertThat(result.getAvatarUrl()).isEqualTo("https://example.com/new-avatar.png");

        verify(userProfileRepository).findById(userId);
        verify(userProfileRepository).save(profile);
    }

    @Test
    void updateProfile_notFound_throwsResourceNotFoundException() {
        UpdateProfileRequest request = new UpdateProfileRequest(
                "John Updated", null, null, null, null
        );

        when(userProfileRepository.findById(userId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userProfileService.updateProfile(userId, request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("UserProfile");

        verify(userProfileRepository).findById(userId);
        verify(userProfileRepository, never()).save(any());
    }
}

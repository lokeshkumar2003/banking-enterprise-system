package com.bank.service;

import com.bank.exception.ResourceNotFoundException;
import com.bank.model.dto.request.UpdateProfileRequest;
import com.bank.model.entity.UserProfile;
import com.bank.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;

    @Override
    @Transactional(readOnly = true)
    public UserProfile getProfile(UUID userId) {
        log.debug("Fetching profile for userId={}", userId);
        return userProfileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("UserProfile", userId));
    }

    @Override
    @Transactional
    public UserProfile updateProfile(UUID userId, UpdateProfileRequest request) {
        log.debug("Updating profile for userId={}", userId);
        UserProfile profile = userProfileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("UserProfile", userId));

        profile.setFullName(request.fullName());
        profile.setPhone(request.phone());
        profile.setDateOfBirth(request.dateOfBirth());
        profile.setBio(request.bio());
        profile.setAvatarUrl(request.avatarUrl());

        return userProfileRepository.save(profile);
    }
}

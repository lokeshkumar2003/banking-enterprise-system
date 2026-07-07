package com.bank.service;

import com.bank.model.dto.request.UpdateProfileRequest;
import com.bank.model.entity.UserProfile;

import java.util.UUID;

public interface UserProfileService {

    UserProfile getProfile(UUID userId);

    UserProfile updateProfile(UUID userId, UpdateProfileRequest request);
}

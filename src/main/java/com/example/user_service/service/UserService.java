package com.example.user_service.service;

import com.example.user_service.dto.UserProfileRequest;
import com.example.user_service.model.UserProfile;
import com.example.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserProfile createUserProfile(UserProfileRequest request) {

        // prevent duplicates from auth-service retries
        userRepository.findByAuthUserId(request.getAuthUserId())
                .ifPresent(u -> { throw new RuntimeException("User already exists"); });

        UserProfile profile = UserProfile.builder()
                .authUserId(request.getAuthUserId())
                .name(request.getName())
                .phone(request.getPhone())
                .monthlyLimit(request.getMonthlyLimit())
                .savingsGoal(request.getSavingsGoal())
                .build();

        return userRepository.save(profile);
    }

    public UserProfile getUser(Long authUserId) {
        return userRepository.findByAuthUserId(authUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}

package com.example.user_service.controller;

import com.example.user_service.dto.UserProfileRequest;
import com.example.user_service.model.UserProfile;
import com.example.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/user/create")
    public ResponseEntity<UserProfile> createProfile(@RequestBody UserProfileRequest request) {
        return ResponseEntity.ok(userService.createUserProfile(request));
    }

    @GetMapping("/user/{authUserId}")
    public ResponseEntity<UserProfile> getUser(@PathVariable Long authUserId) {
        return ResponseEntity.ok(userService.getUser(authUserId));
    }
}

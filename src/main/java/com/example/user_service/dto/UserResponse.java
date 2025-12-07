package com.example.user_service.dto;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String bio;
    private Double monthlyLimit;
    private Double savingsGoal;
}

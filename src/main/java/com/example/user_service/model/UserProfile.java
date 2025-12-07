package com.example.user_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // links to auth-service user ID
    @Column(nullable = false, unique = true)
    private Long authUserId;

    private String name;
    private String phone;
    private Double monthlyLimit;
    private Double savingsGoal;
}

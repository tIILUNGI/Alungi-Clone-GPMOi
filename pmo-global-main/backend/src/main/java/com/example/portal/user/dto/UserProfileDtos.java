package com.example.portal.user.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class UserProfileDtos {
    
    public record UserProfileResponse(
        String userId,
        String name, // Full name from User entity
        String avatarUrl, // Avatar URL from User entity
        LocalDate dateOfBirth,
        String phone,
        String linkedin,
        String personalWebsite,
        String address,
        String city,
        String state,
        String country,
        String postalCode,
        String currentJobTitle,
        String currentCompany,
        String industry,
        Integer yearsOfExperience,
        String education,
        String pmoExperience,
        String currentPMORole,
        String areasOfInterest,
        String targetCertifications,
        String motivationForCertification,
        Boolean profileCompleted,
        Integer completionPercentage, // NEW: completion percentage (0-100)
        java.time.Instant lastUpdated
    ) {}
    
    public record UpdateUserProfileRequest(
        LocalDate dateOfBirth,
        @Size(max = 20) String phone,
        @Size(max = 200) String linkedin,
        @Size(max = 200) String personalWebsite,
        @Size(max = 500) String address,
        @Size(max = 100) String city,
        @Size(max = 100) String state,
        @Size(max = 100) String country,
        @Size(max = 20) String postalCode,
        @Size(max = 200) String currentJobTitle,
        @Size(max = 200) String currentCompany,
        @Size(max = 100) String industry,
        @Min(0) @Max(50) Integer yearsOfExperience,
        @Size(max = 2000) String education,
        @Size(max = 2000) String pmoExperience,
        @Size(max = 200) String currentPMORole,
        @Size(max = 500) String areasOfInterest,
        @Size(max = 200) String targetCertifications,
        @Size(max = 1000) String motivationForCertification
    ) {}
}

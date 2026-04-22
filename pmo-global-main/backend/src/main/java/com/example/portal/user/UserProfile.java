package com.example.portal.user;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    // Personal Information (name is in User entity)
    private LocalDate dateOfBirth;
    private String phone;
    private String linkedin;
    private String personalWebsite;
    
    // Address Information
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    
    // Professional Information
    private String currentJobTitle;
    private String currentCompany;
    private String industry;
    private Integer yearsOfExperience;
    
    // Education
    @Column(length = 2000)
    private String education; // JSON or structured text
    
    // GPMOi Specific
    @Column(length = 2000) 
    private String pmoExperience; // Detailed PMO experience
    private String currentPMORole;
    private String areasOfInterest; // Comma-separated or JSON
    
    // Certification Goals
    private String targetCertifications; // Which GPMOi certs they want
    private String motivationForCertification; // Why they want certification
    
    // Profile completion tracking
    @Builder.Default
    private Boolean profileCompleted = false;
    private java.time.Instant lastUpdated;
    
    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        this.lastUpdated = java.time.Instant.now();
    }
}

package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "User profile information DTO")
public class MeDto {
    
    @Schema(description = "User ID", example = "user-123")
    private String id;
    
    @Schema(description = "User name", example = "John Doe")
    private String name;
    
    @Schema(description = "User email", example = "john@example.com")
    private String email;
    
    @Schema(description = "User role", example = "USER")
    private String role;
    
    @Schema(description = "User locale", example = "en_US")
    private String locale;
    
    @Schema(description = "User timezone", example = "America/New_York")
    private String timezone;
    
    @Schema(description = "Avatar URL", example = "https://example.com/avatar.jpg")
    private String avatarUrl;
    
    @Schema(description = "Membership type", example = "NONE")
    private String membershipType;
    
    @Schema(description = "Creation timestamp")
    private Instant createdAt;
    
    @Schema(description = "Update timestamp")
    private Instant updatedAt;
    
    @Schema(description = "Version for optimistic locking")
    private Long version;
}
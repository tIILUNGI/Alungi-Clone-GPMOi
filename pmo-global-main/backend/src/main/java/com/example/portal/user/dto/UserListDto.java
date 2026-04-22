package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "User list item DTO")
public class UserListDto {
    
    @Schema(description = "User ID", example = "user-123")
    private String id;
    
    @Schema(description = "User name", example = "John Doe")
    private String name;
    
    @Schema(description = "User email", example = "john@example.com")
    private String email;
    
    @Schema(description = "User role", example = "USER")
    private String role;
    
    @Schema(description = "Account locked status", example = "false")
    private boolean locked;
    
    @Schema(description = "Creation timestamp")
    private Instant createdAt;
    
    @Schema(description = "Update timestamp")
    private Instant updatedAt;
    
    @Schema(description = "Soft delete status", example = "false")
    private boolean deleted;
    
    @Schema(description = "Membership type", example = "NONE")
    private String membershipType;
}
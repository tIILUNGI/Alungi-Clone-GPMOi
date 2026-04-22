package com.example.portal.user.api;

import org.springframework.http.ResponseEntity;
import com.example.portal.security.CurrentUser;
import com.example.portal.security.UserPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.portal.common.error.ApiError;
import com.example.portal.user.dto.UserProfileDtos.UpdateUserProfileRequest;
import com.example.portal.user.dto.UserProfileDtos.UserProfileResponse;
import com.example.portal.user.service.UserProfileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Profile", description = "User profile management and personal information")
@RequiredArgsConstructor
public class UserProfileController {
    
    private final UserProfileService profileService;
    
    @GetMapping("/me/profile")
    @Operation(
        summary = "Get user profile details",
        description = "Retrieves complete profile information for the authenticated user",
        responses = {
            @ApiResponse(responseCode = "200", description = "Profile retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "User profile not found",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserProfileResponse> getProfile(@CurrentUser UserPrincipal currentUser) {
        String userId = currentUser.getId();
        UserProfileResponse profile = profileService.getUserProfile(userId);
        return ResponseEntity.ok(profile);
    }
    
    @PutMapping("/me/profile")
    @Operation(
        summary = "Update user profile",
        description = "Updates profile information for the authenticated user including personal details and preferences",
        responses = {
            @ApiResponse(responseCode = "200", description = "Profile updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "401", description = "User not authenticated",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "User profile not found",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserProfileResponse> updateProfile(
        @CurrentUser UserPrincipal currentUser, 
        @Valid @RequestBody UpdateUserProfileRequest request
    ) {
        String userId = currentUser.getId();
        UserProfileResponse updated = profileService.updateUserProfile(userId, request);
        return ResponseEntity.ok(updated);
    }
    
    @PostMapping("/me/avatar")
    @Operation(
        summary = "Upload user avatar",
        description = "Uploads and sets a new avatar image for the authenticated user",
        responses = {
            @ApiResponse(responseCode = "200", description = "Avatar uploaded successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid file format or size", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "401", description = "User not authenticated", content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<String> uploadAvatar(
        @RequestParam("file") org.springframework.web.multipart.MultipartFile file,
        @CurrentUser UserPrincipal currentUser
    ) {
        String userId = currentUser.getId();
        String avatarUrl = profileService.uploadAvatar(userId, file);
        return ResponseEntity.ok(avatarUrl);
    }
    
    @DeleteMapping("/me/avatar")
    @Operation(
        summary = "Remove user avatar",
        description = "Removes the current avatar image for the authenticated user",
        responses = {
            @ApiResponse(responseCode = "200", description = "Avatar removed successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated", content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<Void> removeAvatar(@CurrentUser UserPrincipal currentUser) {
        String userId = currentUser.getId();
        profileService.removeAvatar(userId);
        return ResponseEntity.ok().build();
    }
}

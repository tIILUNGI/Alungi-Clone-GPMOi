package com.example.portal.user.dto;

import jakarta.validation.constraints.*;
import com.example.portal.user.validation.StrongPassword;

public class AuthDtos {
    public record RegisterRequest(
        @NotBlank(message="user.name.required") @Size(max=120, message="user.name.size") String name,
        @Email(message="user.email.invalid") @NotBlank(message="user.email.required") String email,
        @NotBlank(message="user.password.required") @Size(min=6, max=120, message="user.password.size") @StrongPassword String password) {}
    public record LoginRequest(
        @Email(message="user.email.invalid") @NotBlank(message="user.email.required") String email,
        @NotBlank(message="user.password.required") String password) {}
    public record AuthResponse(UserDto user, String token, String refreshToken) {}
    public record UserDto(String id, String name, String email, String role, String locale, String timezone, String avatarUrl, boolean emailVerified, String membershipType) {}
    public record RefreshRequest(@NotBlank(message="token.refresh.required") String refreshToken) {}
    public record LogoutRequest(@NotBlank(message="token.refresh.required") String refreshToken) {}
    public record RequestEmailVerificationResponse(boolean sent) {}
    public record VerifyEmailRequest(@NotBlank(message="verify.token.required") String token) {}
    public record VerifyEmailResponse(boolean verified) {}
    public record ResendVerificationRequest(@Email(message="user.email.invalid") @NotBlank(message="user.email.required") String email) {}
    public record ForgotPasswordRequest(@Email(message="user.email.invalid") @NotBlank(message="user.email.required") String email) {}
    public record ForgotPasswordResponse(boolean sent) {}
    public record ResetPasswordRequest(@NotBlank(message="reset.token.required") String token, @NotBlank(message="user.password.required") @Size(min=6,max=120, message="user.password.size") @StrongPassword String newPassword) {}
    public record ResetPasswordResponse(boolean reset) {}
}

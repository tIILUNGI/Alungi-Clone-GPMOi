package com.example.portal.user.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {
    
    // Password patterns for strength validation
    private static final Pattern UPPERCASE = Pattern.compile("[A-Z]");
    private static final Pattern LOWERCASE = Pattern.compile("[a-z]");
    private static final Pattern DIGIT = Pattern.compile("[0-9]");
    private static final Pattern SPECIAL = Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]");
    
    // Common weak passwords
    private static final String[] WEAK_PASSWORDS = {
        "password", "123456", "12345678", "qwerty", "abc123", "password123",
        "admin", "letmein", "welcome", "monkey", "1234567890", "password1",
        "123456789", "welcome123", "admin123", "qwerty123", "111111", "000000"
    };

    @Override
    public void initialize(StrongPassword constraintAnnotation) {
        // No initialization needed
    }

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null || password.length() < 6) {
            return false; // Let @Size handle this
        }

        // Check for common weak passwords
        String lowerPassword = password.toLowerCase();
        for (String weak : WEAK_PASSWORDS) {
            if (lowerPassword.equals(weak) || lowerPassword.contains(weak)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("user.password.too_common")
                    .addConstraintViolation();
                return false;
            }
        }

        // Check for sequential patterns
        if (hasSequentialPattern(password)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("user.password.sequential")
                .addConstraintViolation();
            return false;
        }

        // Check for repeated characters (more than 3 in a row)
        if (hasRepeatedChars(password)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("user.password.repeated")
                .addConstraintViolation();
            return false;
        }

        // For passwords 6-7 characters, require at least 3 character types
        if (password.length() <= 7) {
            int characterTypes = 0;
            if (UPPERCASE.matcher(password).find()) characterTypes++;
            if (LOWERCASE.matcher(password).find()) characterTypes++;
            if (DIGIT.matcher(password).find()) characterTypes++;
            if (SPECIAL.matcher(password).find()) characterTypes++;
            
            if (characterTypes < 3) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("user.password.complexity")
                    .addConstraintViolation();
                return false;
            }
        }

        // For passwords 8+ characters, require at least 2 character types
        if (password.length() >= 8) {
            int characterTypes = 0;
            if (UPPERCASE.matcher(password).find()) characterTypes++;
            if (LOWERCASE.matcher(password).find()) characterTypes++;
            if (DIGIT.matcher(password).find()) characterTypes++;
            if (SPECIAL.matcher(password).find()) characterTypes++;
            
            if (characterTypes < 2) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("user.password.complexity")
                    .addConstraintViolation();
                return false;
            }
        }

        return true;
    }

    private boolean hasSequentialPattern(String password) {
        String lower = password.toLowerCase();
        
        // Check for ascending sequences (abc, 123, etc)
        for (int i = 0; i < lower.length() - 2; i++) {
            char c1 = lower.charAt(i);
            char c2 = lower.charAt(i + 1);
            char c3 = lower.charAt(i + 2);
            
            if (c2 == c1 + 1 && c3 == c2 + 1) {
                return true;
            }
        }
        
        // Check for descending sequences (cba, 321, etc)
        for (int i = 0; i < lower.length() - 2; i++) {
            char c1 = lower.charAt(i);
            char c2 = lower.charAt(i + 1);
            char c3 = lower.charAt(i + 2);
            
            if (c2 == c1 - 1 && c3 == c2 - 1) {
                return true;
            }
        }
        
        return false;
    }

    private boolean hasRepeatedChars(String password) {
        for (int i = 0; i < password.length() - 3; i++) {
            char c = password.charAt(i);
            if (password.charAt(i + 1) == c && 
                password.charAt(i + 2) == c && 
                password.charAt(i + 3) == c) {
                return true;
            }
        }
        return false;
    }
}
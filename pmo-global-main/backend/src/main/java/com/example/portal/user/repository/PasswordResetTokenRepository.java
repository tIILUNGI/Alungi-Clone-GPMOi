package com.example.portal.user.repository;

import com.example.portal.user.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, String> {
    
    Optional<PasswordResetToken> findByTokenAndUsedFalse(String token);
    
    void deleteByExpiresAtBefore(Instant instant);
    
    // New cleanup methods
    @Modifying
    @Query("DELETE FROM PasswordResetToken prt WHERE prt.expiresAt < :expiredBefore OR prt.used = :used")
    int deleteByExpiresAtBeforeOrUsed(@Param("expiredBefore") Instant expiredBefore, @Param("used") boolean used);
    
    // Count methods for statistics
    long countByExpiresAtAfterAndUsed(Instant expiresAt, boolean used);
    
    long countByExpiresAtBeforeOrUsed(Instant expiresAt, boolean used);
    
    // Find valid token
    @Query("SELECT prt FROM PasswordResetToken prt WHERE prt.token = :token AND prt.expiresAt > :now AND prt.used = false")
    Optional<PasswordResetToken> findValidToken(@Param("token") String token, @Param("now") Instant now);
}

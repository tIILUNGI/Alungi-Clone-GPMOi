package com.example.portal.user.repository;

import com.example.portal.user.EmailVerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface EmailVerificationTokenRepository extends JpaRepository<EmailVerificationToken, String> {
    
    Optional<EmailVerificationToken> findByTokenAndUsedFalse(String token);
    
    void deleteByExpiresAtBefore(Instant instant);
    
    // New cleanup methods
    @Modifying
    @Query("DELETE FROM EmailVerificationToken evt WHERE evt.expiresAt < :expiredBefore OR evt.used = :used")
    int deleteByExpiresAtBeforeOrUsed(@Param("expiredBefore") Instant expiredBefore, @Param("used") boolean used);
    
    // Count methods for statistics
    long countByExpiresAtAfterAndUsed(Instant expiresAt, boolean used);
    
    long countByExpiresAtBeforeOrUsed(Instant expiresAt, boolean used);
    
    // Find valid token
    @Query("SELECT evt FROM EmailVerificationToken evt WHERE evt.token = :token AND evt.expiresAt > :now AND evt.used = false")
    Optional<EmailVerificationToken> findValidToken(@Param("token") String token, @Param("now") Instant now);
}

package com.example.portal.user.repository;

import com.example.portal.user.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    
    Optional<RefreshToken> findByIdAndRevokedFalse(String id);
    
    void deleteByExpiresAtBefore(Instant instant);
    
    // New cleanup methods
    @Modifying
    @Query("DELETE FROM RefreshToken rt WHERE rt.expiresAt < :expiredBefore OR rt.revoked = :revoked")
    int deleteByExpiresAtBeforeOrRevoked(@Param("expiredBefore") Instant expiredBefore, @Param("revoked") boolean revoked);
    
    // Count methods for statistics
    long countByExpiresAtAfterAndRevoked(Instant expiresAt, boolean revoked);
    
    long countByExpiresAtBeforeOrRevoked(Instant expiresAt, boolean revoked);
    
    // Find valid tokens for a user
    @Query("SELECT rt FROM RefreshToken rt WHERE rt.user.id = :userId AND rt.expiresAt > :now AND rt.revoked = false")
    Optional<RefreshToken> findValidTokenByUserId(@Param("userId") String userId, @Param("now") Instant now);

    // Bulk revoke all valid refresh tokens for a user
    @Modifying
    @Query("UPDATE RefreshToken rt SET rt.revoked = true WHERE rt.user.id = :userId AND rt.revoked = false")
    int revokeAllByUserId(@Param("userId") String userId);
}

package com.example.portal.common.service;

import java.time.Instant;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.portal.user.repository.EmailVerificationTokenRepository;
import com.example.portal.user.repository.PasswordResetTokenRepository;
import com.example.portal.user.repository.RefreshTokenRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service responsible for cleaning up expired tokens and maintaining database hygiene.
 * Runs scheduled jobs to remove expired tokens and improve performance.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TokenCleanupService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailVerificationTokenRepository emailVerificationTokenRepository;

    /**
     * Cleans up expired refresh tokens.
     * Runs every hour to maintain optimal database performance.
     */
    @Scheduled(fixedRate = 3600000) // 1 hour
    @Transactional
    public void cleanupExpiredRefreshTokens() {
        performRefreshTokenCleanup();
    }

    /**
     * Manual cleanup for refresh tokens that returns count.
     */
    @Transactional
    public int performRefreshTokenCleanup() {
        log.info("Starting cleanup of expired refresh tokens");
        
        try {
            Instant now = Instant.now();
            int deletedCount = refreshTokenRepository.deleteByExpiresAtBeforeOrRevoked(now, true);
            
            log.info("Cleaned up {} expired/revoked refresh tokens", deletedCount);
            return deletedCount;
        } catch (Exception e) {
            log.error("Error cleaning up refresh tokens", e);
            return 0;
        }
    }

    /**
     * Cleans up expired password reset tokens.
     * Runs every 6 hours as these tokens have shorter lifespan.
     */
    @Scheduled(fixedRate = 21600000) // 6 hours
    @Transactional
    public void cleanupExpiredPasswordResetTokens() {
        performPasswordResetTokenCleanup();
    }

    /**
     * Manual cleanup for password reset tokens that returns count.
     */
    @Transactional
    public int performPasswordResetTokenCleanup() {
        log.info("Starting cleanup of expired password reset tokens");
        
        try {
            Instant now = Instant.now();
            int deletedCount = passwordResetTokenRepository.deleteByExpiresAtBeforeOrUsed(now, true);
            
            log.info("Cleaned up {} expired/used password reset tokens", deletedCount);
            return deletedCount;
        } catch (Exception e) {
            log.error("Error cleaning up password reset tokens", e);
            return 0;
        }
    }

    /**
     * Cleans up expired email verification tokens.
     * Runs every 12 hours as these tokens are less frequent.
     */
    @Scheduled(fixedRate = 43200000) // 12 hours
    @Transactional
    public void cleanupExpiredEmailVerificationTokens() {
        performEmailVerificationTokenCleanup();
    }

    /**
     * Manual cleanup for email verification tokens that returns count.
     */
    @Transactional
    public int performEmailVerificationTokenCleanup() {
        log.info("Starting cleanup of expired email verification tokens");
        
        try {
            Instant now = Instant.now();
            int deletedCount = emailVerificationTokenRepository.deleteByExpiresAtBeforeOrUsed(now, true);
            
            log.info("Cleaned up {} expired/used email verification tokens", deletedCount);
            return deletedCount;
        } catch (Exception e) {
            log.error("Error cleaning up email verification tokens", e);
            return 0;
        }
    }

}
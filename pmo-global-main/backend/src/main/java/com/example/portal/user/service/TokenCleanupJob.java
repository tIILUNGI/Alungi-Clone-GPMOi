package com.example.portal.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.portal.user.repository.RefreshTokenRepository;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class TokenCleanupJob {
    private final RefreshTokenRepository refreshTokens;

    // Executa a cada hora removendo tokens expirados (definitivo).
    @Scheduled(cron = "0 0 * * * *")
    public void removeExpired(){
        refreshTokens.deleteByExpiresAtBefore(Instant.now());
    }
}

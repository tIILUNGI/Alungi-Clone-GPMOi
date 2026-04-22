package com.example.portal.membership.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Job agendado para expirar memberships vencidos e enviar notificações
 * de memberships prestes a expirar.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class MembershipExpirationJob {

    private final MembershipService membershipService;

    /**
     * Executa diariamente à 1:00 AM UTC para verificar memberships expirados
     */
    @Scheduled(cron = "0 0 1 * * *")
    public void expireMemberships() {
        log.info("Running membership expiration job...");
        try {
            int expired = membershipService.expireOverdueMemberships();
            if (expired > 0) {
                log.info("Membership expiration job completed: {} memberships expired", expired);
            } else {
                log.debug("Membership expiration job completed: no memberships to expire");
            }
        } catch (Exception e) {
            log.error("Error running membership expiration job", e);
        }
    }
}

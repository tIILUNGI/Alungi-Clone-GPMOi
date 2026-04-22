package com.example.portal.exam.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Serviço agendado para processar tentativas de exame expiradas
 * Executa a cada 5 minutos para submeter e avaliar automaticamente
 * tentativas cujo tempo limite foi excedido
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AttemptExpirationScheduler {

    private final AttemptService attemptService;

    /**
     * Processa tentativas expiradas a cada 5 minutos
     * Submete automaticamente e avalia as tentativas cujo tempo expirou
     */
    @Scheduled(fixedRate = 300000) // 5 minutos = 300000ms
    public void processExpiredAttempts() {
        try {
            log.debug("Iniciando processamento de tentativas expiradas...");
            int count = attemptService.processExpiredAttempts();
            
            if (count > 0) {
                log.info("Processadas {} tentativa(s) expirada(s) - submetidas e avaliadas automaticamente", count);
            } else {
                log.debug("Nenhuma tentativa expirada encontrada");
            }
        } catch (Exception e) {
            log.error("Erro ao processar tentativas expiradas: {}", e.getMessage(), e);
        }
    }
}

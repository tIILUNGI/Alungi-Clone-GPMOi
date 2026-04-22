package com.example.portal.exam.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Tarefas agendadas para manutenção das sessões de exame oficiais.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ExamSessionScheduler {

    private final ExamSessionService examSessionService;

    /**
     * Atualiza periodicamente sessões expiradas (a cada 5 minutos).
     */
    @Scheduled(fixedRate = 300_000)
    public void processExpiredSessions() {
        try {
            examSessionService.updateExpiredSessions();
        } catch (Exception e) {
            log.error("Erro ao processar sessões expiradas", e);
        }
    }
}

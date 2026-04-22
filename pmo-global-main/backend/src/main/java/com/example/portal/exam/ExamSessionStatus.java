package com.example.portal.exam;

/**
 * Status possíveis para uma sessão de exame
 */
public enum ExamSessionStatus {
    SCHEDULED,   // Sessão agendada, mas ainda não iniciada
    IN_PROGRESS, // Sessão em andamento (candidato iniciou o exame)
    COMPLETED,   // Sessão concluída (candidato passou ou esgotou tentativas)
    CANCELLED,   // Sessão cancelada pelo candidato
    EXPIRED      // Sessão expirou (candidato não iniciou dentro do prazo)
}
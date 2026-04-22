package com.example.portal.exam;

/**
 * Status possíveis para uma tentativa de exame
 */
public enum AttemptStatus {
    CREATED,      // Criada, mas não iniciada
    IN_PROGRESS,  // Em andamento
    SUBMITTED,    // Enviada pelo usuário
    EXPIRED,      // Expirou pelo tempo limite
    GRADED,       // Corrigida e avaliada
    ABANDONED,    // Abandonada pelo usuário
    CANCELLED     // Cancelada por um administrador
}
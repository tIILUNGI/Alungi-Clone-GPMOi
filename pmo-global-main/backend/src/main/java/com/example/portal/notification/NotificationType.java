package com.example.portal.notification;

/**
 * Tipos de notificações disponíveis no sistema
 */
public enum NotificationType {
    INFO,               // Informativa geral
    SUCCESS,            // Sucesso em alguma operação
    WARNING,            // Aviso ou alerta
    DANGER,             // Alerta crítico ou erro
    EXAM_SCHEDULED,     // Exame agendado
    EXAM_REMINDER,      // Lembrete de exame próximo
    EXAM_RESULT,        // Resultado de exame disponível
    CERTIFICATE_ISSUED, // Certificado emitido
    CERTIFICATE_EXPIRING, // Certificado prestes a expirar
    APPLICATION_STATUS, // Atualização no status de candidatura
    PAYMENT_RECEIVED,   // Pagamento recebido
    PAYMENT_PENDING,    // Pagamento pendente
    MEMBERSHIP_APPROVED,  // Membership aprovado
    MEMBERSHIP_REJECTED,  // Membership rejeitado
    MEMBERSHIP_EXPIRED    // Membership expirado
}
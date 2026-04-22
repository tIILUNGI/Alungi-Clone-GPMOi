package com.example.portal.exam;

/**
 * Status de uma atribuição de exame / candidatura
 */
public enum ExamAssignmentStatus {
    PENDING_APPROVAL,     // Aguardando aprovação do admin
    APPROVED,             // Aprovado pelo admin, aguardando pagamento
    AWAITING_PAYMENT,     // Aprovado, enviadas instruções de pagamento
    PAYMENT_CONFIRMED,    // Pagamento confirmado, acesso concedido
    REJECTED,             // Rejeitado pelo admin
    CANCELLED,            // Cancelado pelo usuário ou admin
    ASSIGNED,             // Atribuído ao usuário (com sessão de exame agendada)
    IN_PROGRESS,          // Candidato iniciou o exame
    COMPLETED,            // Exame realizado
    EXPIRED               // Expirou sem realização
}
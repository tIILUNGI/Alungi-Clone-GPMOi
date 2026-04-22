package com.example.portal.payment;

/**
 * Status possíveis para um pagamento
 */
public enum PaymentStatus {
    PENDING,    // Pagamento pendente
    PROCESSING, // Pagamento sendo processado
    COMPLETED,  // Pagamento concluído com sucesso
    FAILED,     // Pagamento falhou
    REFUNDED,   // Pagamento reembolsado
    CANCELED    // Pagamento cancelado
}
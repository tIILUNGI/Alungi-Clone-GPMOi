package com.example.portal.exam;

/**
 * Status de pagamento para uma atribuição de exame
 */
public enum PaymentStatus {
    PENDING,      // Pagamento pendente
    PAID,         // Pago
    CONFIRMED,    // Pagamento confirmado
    FAILED,       // Falha no pagamento
    REFUNDED,     // Valor reembolsado
    WAIVED,       // Taxa dispensada (gratuito)
    NOT_REQUIRED  // Pagamento não necessário
}
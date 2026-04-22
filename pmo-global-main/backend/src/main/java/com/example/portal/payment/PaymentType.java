package com.example.portal.payment;

/**
 * Tipos de pagamento suportados
 */
public enum PaymentType {
    CREDIT_CARD,    // Cartão de crédito
    DEBIT_CARD,     // Cartão de débito
    BANK_TRANSFER,  // Transferência bancária
    PIX,            // PIX (sistema de pagamento brasileiro)
    BOLETO,         // Boleto bancário (sistema de pagamento brasileiro)
    PAYPAL,         // PayPal
    STRIPE,         // Stripe
    OTHER           // Outros métodos
}
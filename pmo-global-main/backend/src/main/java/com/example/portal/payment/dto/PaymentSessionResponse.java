package com.example.portal.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de criação de pagamento
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentSessionResponse {
    private String paymentId;
    private String sessionId;
    private String checkoutUrl;
    private String clientSecret; // Para pagamentos com Stripe no frontend
    private boolean requiresAction;
    private String actionUrl;
    private String externalPaymentId;
}
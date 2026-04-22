package com.example.portal.payment.dto;

import com.example.portal.payment.PaymentStatus;
import com.example.portal.payment.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO para resposta contendo informações de um pagamento
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {
    private String id;
    private String userId;
    private String userName;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private PaymentType paymentType;
    private String referenceType;
    private String referenceId;
    private String referenceDescription; // Descrição legível do item pago
    private String externalId;
    private String sessionId;
    private String receiptUrl;
    private String receiptNumber;
    private String metadata;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant completedAt;
}
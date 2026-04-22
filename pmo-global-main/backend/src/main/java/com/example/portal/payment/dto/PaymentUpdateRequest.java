package com.example.portal.payment.dto;

import com.example.portal.payment.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para atualização de status de pagamento
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentUpdateRequest {
    private PaymentStatus status;
    private String externalId;
    private String receiptUrl;
    private String receiptNumber;
    private String errorMessage;
}
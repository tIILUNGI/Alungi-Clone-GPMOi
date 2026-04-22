package com.example.portal.payment.dto;

import com.example.portal.payment.PaymentType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para criação de um novo pagamento
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentCreateRequest {
    @NotBlank(message = "ID do usuário é obrigatório")
    private String userId;
    
    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor deve ser maior que zero")
    private BigDecimal amount;
    
    @NotBlank(message = "Moeda é obrigatória")
    private String currency;
    
    @NotNull(message = "Tipo de pagamento é obrigatório")
    private PaymentType paymentType;
    
    @NotBlank(message = "Tipo de referência é obrigatório")
    private String referenceType;
    
    @NotBlank(message = "ID de referência é obrigatório")
    private String referenceId;
    
    private String metadata;
    
    // Informações do cartão (opcional, depende do método de pagamento)
    private PaymentCardInfo cardInfo;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PaymentCardInfo {
        private String cardNumber;
        private String cardHolder;
        private String expiryMonth;
        private String expiryYear;
        private String cvv;
    }
}
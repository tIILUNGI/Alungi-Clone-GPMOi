package com.example.portal.certificate.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de revogação de certificado
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateRevocationRequest {
    @NotBlank(message = "Motivo da revogação é obrigatório")
    private String revocationReason;
}
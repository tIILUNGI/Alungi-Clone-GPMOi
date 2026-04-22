package com.example.portal.certificate.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para verificação de certificado por código ou número de série
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateVerificationRequest {
    @NotBlank(message = "Código de verificação ou número de série é obrigatório")
    @Size(min = 5, max = 50, message = "O código deve ter entre 5 e 50 caracteres")
    private String code;
}
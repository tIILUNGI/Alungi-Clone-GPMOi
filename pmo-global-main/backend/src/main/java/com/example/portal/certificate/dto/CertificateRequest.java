package com.example.portal.certificate.dto;

import com.example.portal.certificate.CertificateStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para criação de um certificado
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateRequest {
    @NotBlank(message = "O ID do usuário é obrigatório")
    private String userId;
    
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    private String attemptId; // Opcional para certificados manuais
    
    @NotBlank(message = "O ID do template é obrigatório")
    private String templateId;
    
    @NotNull(message = "A data de emissão é obrigatória")
    private LocalDate issueDate;
    
    @NotNull(message = "A data de expiração é obrigatória")
    private LocalDate expireDate;
    
    private CertificateStatus status;
    
    @Size(max = 2000, message = "Os metadados devem ter no máximo 2000 caracteres")
    private String metadata;
}
package com.example.portal.certificate.dto;

import com.example.portal.certificate.CertificateStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para atualização de um certificado
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateUpdateRequest {
    @NotBlank(message = "O ID do certificado é obrigatório")
    private String certificateId;
    
    private CertificateStatus status;
    
    @Size(max = 500, message = "O motivo da revogação deve ter no máximo 500 caracteres")
    private String revocationReason;
    
    private LocalDate expireDate;
}
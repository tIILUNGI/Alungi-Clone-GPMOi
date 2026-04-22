package com.example.portal.certificate.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Estatísticas de certificados do usuário")
public class CertificateStatsResponse {
    
    @Schema(description = "Total de certificados", example = "10")
    private long total;
    
    @Schema(description = "Certificados ativos (não revogados e não expirados)", example = "7")
    private long active;
    
    @Schema(description = "Certificados expirando nos próximos 30 dias", example = "2")
    private long expiringSoon;
    
    @Schema(description = "Certificados expirados", example = "1")
    private long expired;
    
    @Schema(description = "Certificados revogados", example = "0")
    private long revoked;
    
    @Schema(description = "Nível profissional baseado na quantidade de certificados", 
            example = "Advanced", 
            allowableValues = {"Beginner", "Intermediate", "Advanced", "Expert"})
    private String professionalLevel;
}

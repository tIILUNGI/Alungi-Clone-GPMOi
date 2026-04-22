package com.example.portal.user.dto;

import com.example.portal.certificate.dto.CertificateSummaryResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta do progresso em certificações
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Progresso do usuário em certificações baseado em dados reais")
public class DashboardCertificationProgressResponse {
    
    @Schema(description = "Lista de certificações em progresso com dados reais de tentativas e materiais")
    private List<CertificationProgressItem> certifications;
    
    @Schema(description = "Recomendações de certificações (requer implementação de algoritmo de recomendação)")
    private List<CertificationRecommendation> recommendations;

    @Schema(description = "Certificados emitidos mais recentes do usuário")
    private List<CertificateSummaryResponse> latestCertificates;
}
package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para recomendação de certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Recomendação de certificação para o usuário")
public class CertificationRecommendation {
    
    @Schema(description = "ID da certificação")
    private String certificationId;
    
    @Schema(description = "Nome da certificação", example = "Agile Certified Practitioner (PMI-ACP)")
    private String name;
    
    @Schema(description = "Razão da recomendação", example = "Baseado no seu perfil profissional")
    private String reason;
    
    @Schema(description = "Nível de dificuldade", example = "INTERMEDIATE")
    private String difficulty;
    
    @Schema(description = "Pontuação de relevância (0-100)", example = "85")
    private Integer relevanceScore;
}
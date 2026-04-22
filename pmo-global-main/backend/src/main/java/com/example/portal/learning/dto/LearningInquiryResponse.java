package com.example.portal.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "LearningInquiryResponse", description = "Resposta genérica para solicitações públicas de aprendizagem")
public record LearningInquiryResponse(
        @Schema(description = "Indica se a solicitação foi aceite para processamento", example = "true")
        boolean accepted
) {
}

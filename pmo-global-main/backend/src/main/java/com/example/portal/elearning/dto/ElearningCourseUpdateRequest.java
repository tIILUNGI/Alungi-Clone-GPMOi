package com.example.portal.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para atualizar um curso existente.
 * 
 * A certificação NÃO é obrigatória pois já foi definida na criação do curso.
 * Apenas title, description e sequential podem ser atualizados.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourseUpdateRequest {

    @NotBlank(message = "O título do curso é obrigatório")
    @Size(max = 200, message = "O título deve ter no máximo 200 caracteres")
    private String title;

    private String description;

    private String thumbnailUrl;

    @Builder.Default
    private boolean sequential = true;
}

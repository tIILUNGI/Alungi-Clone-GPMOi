package com.example.portal.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para atualizar uma lição existente.
 * 
 * O tipo de conteúdo (lessonType) NÃO é obrigatório e NÃO pode ser alterado após a criação.
 * O URL do conteúdo (contentUrl) NÃO pode ser alterado através deste endpoint.
 * Apenas title, description e required podem ser atualizados.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonUpdateRequest {

    @NotBlank(message = "O título da lição é obrigatório")
    private String title;

    private String description;

    private Boolean required;
}

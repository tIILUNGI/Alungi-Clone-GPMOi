package com.example.portal.elearning.dto;

import com.example.portal.elearning.ElearningLessonType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonRequest {

    // Para UPDATE: ID da lição a atualizar
    private String id;

    @NotBlank(message = "O título da lição é obrigatório")
    private String title;

    private String description;

    @NotNull(message = "O tipo da lição é obrigatório")
    private ElearningLessonType lessonType;

    /**
     * URL do conteúdo (resultado do upload de arquivo)
     * Para vídeos: será processado pelo backend para extrair thumbnail e duração
     */
    private String contentUrl;

    // Thumbnail da lição (opcional para vídeos, auto-extraído)
    private String thumbnailUrl;

    // Duração em segundos (opcional para vídeos, auto-extraído)
    private Integer durationSeconds;

    private Integer displayOrder;

    private Boolean required;
}

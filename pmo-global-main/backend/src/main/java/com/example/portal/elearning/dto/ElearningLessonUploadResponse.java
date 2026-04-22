package com.example.portal.elearning.dto;

import lombok.*;

/**
 * Resposta do upload de vídeo com metadados
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonUploadResponse {
    
    /**
     * URL pública do vídeo armazenado
     */
    private String contentUrl;
    
    /**
     * URL pública da thumbnail armazenada
     */
    private String thumbnailUrl;
    
    /**
     * Duração do vídeo em segundos (extraída no frontend)
     */
    private Integer durationSeconds;
    
    /**
     * Tamanho do arquivo de vídeo em bytes
     */
    private Long fileSizeBytes;
    
    /**
     * Timestamp do upload em milissegundos
     */
    private Long uploadedAt;
}

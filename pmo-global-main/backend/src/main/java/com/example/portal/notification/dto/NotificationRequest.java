package com.example.portal.notification.dto;

import com.example.portal.notification.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para criação de uma notificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRequest {
    @NotBlank(message = "O ID do usuário é obrigatório")
    private String userId;
    
    @NotBlank(message = "O título é obrigatório")
    @Size(min = 3, max = 200, message = "O título deve ter entre 3 e 200 caracteres")
    private String title;
    
    @NotBlank(message = "O conteúdo é obrigatório")
    @Size(min = 10, max = 2000, message = "O conteúdo deve ter entre 10 e 2000 caracteres")
    private String content;
    
    @NotNull(message = "O tipo de notificação é obrigatório")
    private NotificationType notificationType;
    
    @Size(max = 500, message = "A URL da ação deve ter no máximo 500 caracteres")
    private String actionUrl;
    
    @Size(max = 100, message = "O texto da ação deve ter no máximo 100 caracteres")
    private String actionText;
    
    @Size(max = 50, message = "O tipo de referência deve ter no máximo 50 caracteres")
    private String referenceType;
    
    @Size(max = 50, message = "O ID de referência deve ter no máximo 50 caracteres")
    private String referenceId;
    
    @Size(max = 2000, message = "Os metadados devem ter no máximo 2000 caracteres")
    private String metadata;
}
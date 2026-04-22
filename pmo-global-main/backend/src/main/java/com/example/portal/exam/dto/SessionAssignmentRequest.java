package com.example.portal.exam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para requisição de atribuição de sessão a usuários
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionAssignmentRequest {
    @NotBlank(message = "O ID da sessão é obrigatório")
    private String sessionId;
    
    @NotNull(message = "A lista de IDs de usuários é obrigatória")
    private List<String> userIds;
    
    private String notes;
}
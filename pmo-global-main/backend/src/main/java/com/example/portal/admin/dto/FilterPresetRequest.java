package com.example.portal.admin.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para salvar um preset de filtro
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FilterPresetRequest {
    @NotEmpty(message = "O nome do preset não pode estar vazio")
    private String name;
    
    @NotEmpty(message = "A descrição do preset não pode estar vazia")
    private String description;
    
    @NotNull(message = "Os parâmetros do filtro não podem estar vazios")
    private DashboardFilterRequest filter;
    
    private boolean isDefault;
}
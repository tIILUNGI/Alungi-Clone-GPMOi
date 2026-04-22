package com.example.portal.certification.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para representação de um domínio de conhecimento
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DomainDto {
    @NotBlank(message = "O nome do domínio é obrigatório")
    @Size(min = 3, max = 100, message = "O nome do domínio deve ter entre 3 e 100 caracteres")
    private String name;
    
    @NotNull(message = "O peso do domínio é obrigatório")
    @DecimalMin(value = "1.0", message = "O peso deve ser pelo menos 1.0")
    @DecimalMax(value = "100.0", message = "O peso não pode exceder 100.0")
    private Double weightPercentage;
    
    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
    private String description;
}
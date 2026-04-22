package com.example.portal.admin.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para paginação e ordenação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagingAndSortingRequest {
    @Min(value = 0, message = "O número da página não pode ser negativo")
    private int page;
    
    @Min(value = 1, message = "O tamanho da página deve ser pelo menos 1")
    private int size;
    
    private String sortBy;
    private String sortDirection;
}
package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para opção em uma questão de tentativa
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptOptionDto {
    private String id;
    private String text;
    private Integer displayOrder;
}
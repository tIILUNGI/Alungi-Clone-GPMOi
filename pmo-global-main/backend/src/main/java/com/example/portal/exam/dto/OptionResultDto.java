package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resultado de opção
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptionResultDto {
    private String id;
    private String text;
    private Boolean correct;
    private String explanation;
}
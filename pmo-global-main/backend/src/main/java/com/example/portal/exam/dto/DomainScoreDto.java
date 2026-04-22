package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para pontuação de domínio
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DomainScoreDto {
    private String domainName;
    private Double score;
    private Double maxScore;
    private Double percentage;
    private Integer correctCount;
    private Integer totalCount;
}
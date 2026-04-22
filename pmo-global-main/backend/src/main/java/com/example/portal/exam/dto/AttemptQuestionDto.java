package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * DTO para questão em uma tentativa
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptQuestionDto {
    private String id;
    private String questionId;
    private String content;
    private Integer displayOrder;
    private String domain;
    private String type;
    private List<AttemptOptionDto> options;
    private Set<String> selectedOptionIds;
    private Boolean flagged;
}
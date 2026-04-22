package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * DTO para resultado de questão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResultDto {
    private String attemptQuestionId;
    private String content;
    private Boolean correct;
    private String explanation;
    private List<OptionResultDto> options;
    private Set<String> selectedOptionIds;
    private Set<String> correctOptionIds;
}
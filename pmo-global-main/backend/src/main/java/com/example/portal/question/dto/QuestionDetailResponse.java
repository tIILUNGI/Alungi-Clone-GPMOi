package com.example.portal.question.dto;

import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * DTO para resposta detalhada de questão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDetailResponse {
    private String id;
    private String certificationId;
    private String certificationTitle;
    private String content;
    private String explanation;
    private QuestionType type;
    private String domain;
    private QuestionDifficulty difficulty;
    private List<QuestionOptionDto> options;
    private Set<String> tags;
    private Boolean active;
}
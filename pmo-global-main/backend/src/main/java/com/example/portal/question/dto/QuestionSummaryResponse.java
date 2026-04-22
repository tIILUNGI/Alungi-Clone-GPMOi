package com.example.portal.question.dto;

import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * DTO para resposta resumida de questão (sem opções)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionSummaryResponse {
    private String id;
    private String certificationId;
    private String certificationTitle;
    private String content;
    private QuestionType type;
    private String domain;
    private QuestionDifficulty difficulty;
    private Boolean active;
    private int optionCount;
    private Set<String> tags;
}
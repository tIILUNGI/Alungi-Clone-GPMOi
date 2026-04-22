package com.example.portal.question.dto;

import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * DTO para requisição de busca de questões
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionSearchRequest {
    private String certificationId;
    private String query;
    private QuestionDifficulty difficulty;
    private String domain;
    private QuestionType type;
    private Set<String> tags;
    private String sortBy;
    private String sortDirection;
    private int page;
    private int size;
}
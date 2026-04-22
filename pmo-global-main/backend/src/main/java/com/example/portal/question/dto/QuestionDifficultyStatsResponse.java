package com.example.portal.question.dto;

import com.example.portal.question.QuestionDifficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para consolidar estatísticas de questões por nível de dificuldade
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDifficultyStatsResponse {
    private long totalActiveQuestions;
    private Map<QuestionDifficulty, Long> breakdown;
}

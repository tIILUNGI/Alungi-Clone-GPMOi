package com.example.portal.elearning.dto;

import com.example.portal.elearning.ElearningLessonProgressStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonProgressResponse {

    private String id;
    private String lessonId;
    private ElearningLessonProgressStatus status;
    private Integer progressPercent;
    private Long timeSpentSeconds;
    private Instant firstViewedAt;
    private Instant lastViewedAt;
    private Instant completedAt;
}

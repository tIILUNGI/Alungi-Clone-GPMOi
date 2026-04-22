package com.example.portal.elearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourseProgressResponse {

    private String id;
    private String courseId;
    private Integer progressPercent;
    private Integer completedLessons;
    private Integer totalLessons;
    private boolean completed;
    private Instant lastAccessedAt;
    private Instant completedAt;
    private Long totalTimeSpentSeconds;
    private List<ElearningLessonProgressResponse> lessons;
}

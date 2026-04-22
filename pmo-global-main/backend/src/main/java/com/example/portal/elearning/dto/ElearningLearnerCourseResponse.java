package com.example.portal.elearning.dto;

import com.example.portal.elearning.ElearningCourseStatus;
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
public class ElearningLearnerCourseResponse {

    private String id;
    private String certificationId;
    private String certificationTitle;
    private String title;
    private ElearningCourseStatus status;
    private boolean sequential;
    private Integer estimatedMinutes;
    private Integer totalModules;
    private Integer totalLessons;
    private Instant publishedAt;
    private Instant lastAccessedAt;
    private Integer progressPercent;
    private Integer completedLessons;
    private boolean completed;
    private Long totalTimeSpentSeconds;
    private List<ElearningLearnerModuleResponse> modules;
}

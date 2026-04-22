package com.example.portal.elearning.dto;

import com.example.portal.elearning.ElearningCourseStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourseSummaryResponse {

    private String id;
    private String certificationId;
    private String certificationTitle;
    private String title;
    private ElearningCourseStatus status;
    private boolean sequential;
    private Integer estimatedMinutes;
    private Integer totalLessons;
    private Integer totalModules;
    private Instant publishedAt;
    private Instant createdAt;
    private Instant updatedAt;
}

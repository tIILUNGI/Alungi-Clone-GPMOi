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
public class ElearningLearnerModuleResponse {

    private String id;
    private String courseId;
    private String title;
    private String description;
    private Integer displayOrder;
    private Integer estimatedMinutes;
    private Instant createdAt;
    private Instant updatedAt;
    private List<ElearningLearnerLessonResponse> lessons;
}

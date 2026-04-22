package com.example.portal.elearning.dto;

import com.example.portal.elearning.ElearningLessonType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonResponse {

    private String id;
    private String moduleId;
    private String title;
    private String description;
    private ElearningLessonType lessonType;
    private String contentUrl;
    private String thumbnailUrl;
    private Integer durationSeconds;
    private Integer displayOrder;
    private boolean required;
    private Integer estimatedMinutes;
    private Instant createdAt;
    private Instant updatedAt;
}

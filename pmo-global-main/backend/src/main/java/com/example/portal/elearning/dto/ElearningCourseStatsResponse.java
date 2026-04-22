package com.example.portal.elearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourseStatsResponse {

    private long totalCourses;
    private long publishedCourses;
    private long archivedCourses;
    private long totalModules;
    private long totalLessons;
    private long totalLearners;
    private long activeLearners;
}

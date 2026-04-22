package com.example.portal.insight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsightDetailResponse {
    private String id;
    private String slug;
    private String type;
    private String category;
    private String title;
    private String excerpt;
    private String content;
    private AuthorSummary author;
    private Instant publishedAt;
    private Integer readTimeMinutes;
    private String featuredImage;
    private List<String> tags;
    private boolean isFeatured;
    private String status;
    private String downloadUrl;
    private Map<String, String> metrics;
    private IntervieweeDto interviewee;
    private Instant createdAt;
    private Instant updatedAt;
}

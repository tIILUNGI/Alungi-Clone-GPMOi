package com.example.portal.insight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsightStatsResponse {
    private long totalInsights;
    private long publishedInsights;
    private long draftInsights;
    private long archivedInsights;
    private long totalAuthors;
    private long totalSubscribers;
    private long featuredInsights;
}

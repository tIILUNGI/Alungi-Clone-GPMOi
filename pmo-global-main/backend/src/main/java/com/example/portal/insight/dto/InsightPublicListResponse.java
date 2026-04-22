package com.example.portal.insight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsightPublicListResponse {
    private List<InsightSummaryResponse> data;
    private PaginationMeta meta;
    private FilterCounts filters;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaginationMeta {
        private int currentPage;
        private int totalPages;
        private long totalItems;
        private int itemsPerPage;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FilterCounts {
        private List<FilterOption> types;
        private List<FilterOption> categories;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FilterOption {
        private String value;
        private String label;
        private long count;
    }
}

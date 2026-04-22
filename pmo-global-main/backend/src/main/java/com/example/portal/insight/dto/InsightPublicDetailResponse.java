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
public class InsightPublicDetailResponse {
    private InsightDetailResponse data;
    private List<InsightSummaryResponse> related;
}

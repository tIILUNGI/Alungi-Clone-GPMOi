package com.example.portal.insight.api;

import com.example.portal.insight.dto.InsightPublicDetailResponse;
import com.example.portal.insight.dto.InsightPublicListResponse;
import com.example.portal.insight.service.InsightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/insights")
@RequiredArgsConstructor
@Tag(name = "Insights (Public)", description = "Public endpoints for accessing published insights")
public class InsightPublicController {

    private final InsightService insightService;

    @GetMapping
    @Operation(summary = "List published insights with pagination and filters")
    public ResponseEntity<InsightPublicListResponse> listInsights(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "12") int limit,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean featured,
            @RequestParam(defaultValue = "publishedAt:desc") String sort) {
        return ResponseEntity.ok(insightService.getPublishedInsights(page, limit, type, category, tag, search, featured, sort));
    }

    @GetMapping("/{slug}")
    @Operation(summary = "Get published insight by slug with related insights")
    public ResponseEntity<InsightPublicDetailResponse> getInsightBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(insightService.getPublishedInsightBySlug(slug));
    }

    @GetMapping("/tags")
    @Operation(summary = "Get all unique tags from published insights")
    public ResponseEntity<Map<String, List<String>>> getAllTags() {
        return ResponseEntity.ok(Map.of("data", insightService.getAllPublishedTags()));
    }
}

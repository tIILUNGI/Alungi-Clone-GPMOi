package com.example.portal.insight.api.admin;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.insight.dto.*;
import com.example.portal.insight.service.InsightService;
import com.example.portal.insight.service.NewsletterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/insights")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - Insights", description = "Administrative management of insights content")
public class InsightAdminController {

    private final InsightService insightService;
    private final NewsletterService newsletterService;

    @GetMapping("/stats")
    @Operation(summary = "Get insights module statistics")
    public InsightStatsResponse getStats() {
        InsightStatsResponse stats = insightService.getStats();
        stats.setTotalSubscribers(newsletterService.getActiveCount());
        return stats;
    }

    @GetMapping
    @Operation(summary = "List all insights with filters and pagination")
    public PageResponse<InsightSummaryResponse> listInsights(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sort) {
        Pageable pageable = resolvePageable(page, size, sort);
        return insightService.listAllInsights(search, type, category, status, pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get insight detail by ID")
    public InsightDetailResponse getInsight(@PathVariable String id) {
        return insightService.getInsightById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new insight")
    public InsightDetailResponse createInsight(@Valid @RequestBody InsightRequest request) {
        return insightService.createInsight(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing insight")
    public InsightDetailResponse updateInsight(@PathVariable String id,
                                               @Valid @RequestBody InsightRequest request) {
        return insightService.updateInsight(id, request);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Change insight status")
    public InsightDetailResponse updateStatus(@PathVariable String id,
                                               @Valid @RequestBody InsightStatusRequest request) {
        return insightService.updateStatus(id, request.getStatus());
    }

    @PatchMapping("/{id}/featured")
    @Operation(summary = "Toggle insight featured flag")
    public InsightDetailResponse updateFeatured(@PathVariable String id,
                                                 @RequestBody InsightFeaturedRequest request) {
        return insightService.updateFeatured(id, request.isFeatured());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an insight")
    public void deleteInsight(@PathVariable String id) {
        insightService.deleteInsight(id);
    }

    private Pageable resolvePageable(int page, int size, String sort) {
        Sort.Direction direction = Sort.Direction.DESC;
        String property = "createdAt";
        if (sort != null && !sort.isBlank()) {
            String[] parts = sort.split(",");
            if (parts.length > 0 && !parts[0].isBlank()) {
                property = parts[0].trim();
            }
            if (parts.length > 1) {
                direction = Sort.Direction.fromOptionalString(parts[1]).orElse(Sort.Direction.DESC);
            }
        }
        return PageRequest.of(page, size, Sort.by(direction, property));
    }
}

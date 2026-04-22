package com.example.portal.exam.telemetry.dto;

import java.util.List;

/**
 * Paginated response for historical attempt telemetry snapshots.
 */
public record AttemptTelemetryHistoryResponse(
        List<AttemptLiveAttemptView> attempts,
        long total,
        int page,
        int size
) {}

package com.example.portal.exam.telemetry.dto;

import java.util.Map;

/**
 * Aggregated analytics for an attempt, combining telemetry signals and answer timings.
 */
public record AttemptTelemetryAnalytics(
        Double averageTimeSeconds,
        Double medianTimeSeconds,
        Double percentile90TimeSeconds,
        Integer fastestTimeSeconds,
        Integer slowestTimeSeconds,
        Long totalEvents,
        Long suspiciousEvents,
        Map<String, Long> severityBreakdown
) {}

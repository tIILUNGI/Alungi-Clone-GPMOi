package com.example.portal.exam.telemetry.dto;

import com.example.portal.exam.dto.AttemptResultResponse;

/**
 * Detailed view that merges the latest snapshot, scoring outcome and telemetry analytics.
 */
public record AttemptTelemetryResultDetail(
        AttemptLiveAttemptView snapshot,
        AttemptResultResponse result,
        AttemptTelemetryAnalytics analytics
) {}

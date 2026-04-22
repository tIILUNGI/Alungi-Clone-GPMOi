package com.example.portal.exam.telemetry.dto;

import com.example.portal.exam.telemetry.AttemptTelemetrySeverity;

import java.time.Instant;

public record AttemptTelemetryStreamEvent(
        String attemptId,
        String eventType,
        AttemptTelemetrySeverity severity,
        String message,
        Instant createdAt,
        AttemptLiveAttemptView snapshot
) {}

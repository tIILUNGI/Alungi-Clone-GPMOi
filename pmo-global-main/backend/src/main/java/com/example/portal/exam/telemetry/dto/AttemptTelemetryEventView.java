package com.example.portal.exam.telemetry.dto;

import com.example.portal.exam.telemetry.AttemptTelemetrySeverity;

import java.time.Instant;

public record AttemptTelemetryEventView(
        String id,
        AttemptTelemetrySeverity severity,
        String eventType,
        String stage,
        String message,
        String payload,
        boolean suspicious,
        Instant createdAt
) {}

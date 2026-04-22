package com.example.portal.exam.telemetry.dto;

import java.util.List;

public record AttemptTelemetryTimelineResponse(
        List<AttemptTelemetryEventView> events,
        long total,
        int page,
        int size
) {}

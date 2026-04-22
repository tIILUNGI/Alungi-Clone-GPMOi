package com.example.portal.exam.telemetry.dto;

import com.example.portal.exam.telemetry.AttemptTelemetrySeverity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.Map;

/**
 * Incoming telemetry payload sent by the exam player while a candidate is taking an exam.
 */
@Builder
public record AttemptTelemetryEventRequest(
        @NotBlank String eventType,
        @NotNull AttemptTelemetrySeverity severity,
        String stage,
        String message,
        Map<String, Object> metadata,
        Integer answeredCount,
        Integer flaggedCount,
        Integer questionIndex,
        String questionId,
        Integer remainingSeconds,
        Boolean hasFocus,
        Boolean multipleTabsDetected,
        String networkQuality,
        Boolean suspicious
) {
    public boolean isSuspicious() {
        return Boolean.TRUE.equals(suspicious) || Boolean.TRUE.equals(multipleTabsDetected);
    }
}

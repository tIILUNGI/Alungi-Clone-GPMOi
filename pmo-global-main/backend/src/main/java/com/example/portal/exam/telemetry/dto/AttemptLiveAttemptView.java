package com.example.portal.exam.telemetry.dto;

import java.time.Instant;

public record AttemptLiveAttemptView(
        String attemptId,
        String userName,
        String userEmail,
        String certificationCode,
        String certificationTitle,
        String status,
        Integer questionCount,
        Integer answeredCount,
        Integer flaggedCount,
        Double progressPercent,
        Integer remainingSeconds,
        String activeQuestionRef,
        String networkQuality,
        Integer focusLostCount,
        Integer multipleTabCount,
        Integer suspiciousCount,
        String suspiciousNotes,
        String lastEventType,
        String lastEventSeverity,
        String lastEventMessage,
        Instant lastEventAt,
        Instant startedAt,
        Instant expiresAt,
        Double score,
        Double passingScore,
        Boolean passed,
        String attemptType,
        Instant submittedAt,
        Instant completedAt,
        Integer durationSeconds
) {}

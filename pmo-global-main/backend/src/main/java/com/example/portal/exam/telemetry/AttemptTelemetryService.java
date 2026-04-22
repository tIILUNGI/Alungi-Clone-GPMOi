package com.example.portal.exam.telemetry;

import com.example.portal.exam.Attempt;
import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.telemetry.dto.*;
import com.example.portal.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AttemptTelemetryService {

    AttemptTelemetryEvent recordCandidateEvent(Attempt attempt,
                                               User candidate,
                                               AttemptTelemetryEventRequest request,
                                               String clientIp);

    AttemptTelemetryEvent recordSystemEvent(String attemptId,
                                            String message,
                                            AttemptTelemetrySeverity severity,
                                            String type);

    AttemptTelemetryTimelineResponse loadTimeline(String attemptId, Pageable pageable);

    List<AttemptLiveAttemptView> loadActiveAttempts();

    AttemptLiveAttemptView loadSnapshot(String attemptId);

    Page<AttemptLiveAttemptView> loadHistoricalAttempts(List<AttemptStatus> statuses,
                                                        String search,
                                                        Pageable pageable);

    AttemptTelemetryResultDetail loadAttemptResultDetail(String attemptId);

    void registerStreamListener(AttemptTelemetryStreamListener listener);

    void unregisterStreamListener(AttemptTelemetryStreamListener listener);

    interface AttemptTelemetryStreamListener {
        void onTelemetryEvent(AttemptTelemetryStreamEvent event);
    }
}

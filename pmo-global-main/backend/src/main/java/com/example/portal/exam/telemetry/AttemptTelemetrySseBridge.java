package com.example.portal.exam.telemetry;

import com.example.portal.exam.telemetry.dto.AttemptTelemetryStreamEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Bridges telemetry events to Server-Sent Event subscribers.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class AttemptTelemetrySseBridge implements AttemptTelemetryService.AttemptTelemetryStreamListener {

    private static final long DEFAULT_TIMEOUT = Duration.ofMinutes(15).toMillis();

    private final ObjectMapper objectMapper;
    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SseEmitter createEmitter() {
        SseEmitter emitter = new SseEmitter(DEFAULT_TIMEOUT);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitters.add(emitter);
        try {
            emitter.send(SseEmitter.event()
                    .name("telemetry-heartbeat")
                    .data("connected"));
        } catch (IOException ex) {
            log.debug("attempt.telemetry.sse.heartbeat.failure emitterHash={} message={}", emitter.hashCode(), ex.getMessage());
            emitter.completeWithError(ex);
        }
        return emitter;
    }

    @Override
    public void onTelemetryEvent(AttemptTelemetryStreamEvent event) {
        emitters.forEach(emitter -> {
            try {
                emitter.send(SseEmitter.event()
                        .name("attempt-telemetry")
                        .id(event.attemptId() + "-" + event.createdAt())
                        .data(objectMapper.writeValueAsString(event)));
            } catch (IOException ex) {
                log.debug("attempt.telemetry.sse.dispatch.failure emitterHash={} message={}", emitter.hashCode(), ex.getMessage());
                emitter.completeWithError(ex);
            }
        });
    }
}

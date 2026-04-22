package com.example.portal.exam.telemetry;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class AttemptTelemetryConfiguration {

    private final AttemptTelemetryService telemetryService;
    private final AttemptTelemetrySseBridge sseBridge;

    @PostConstruct
    void registerBridge() {
        telemetryService.registerStreamListener(sseBridge);
    }
}

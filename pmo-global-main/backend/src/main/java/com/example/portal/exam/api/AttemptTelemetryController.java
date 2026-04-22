package com.example.portal.exam.api;

import com.example.portal.exam.Attempt;
import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import com.example.portal.exam.repository.AttemptRepository;
import com.example.portal.exam.telemetry.AttemptTelemetryService;
import com.example.portal.exam.telemetry.AttemptTelemetrySseBridge;
import com.example.portal.exam.telemetry.dto.AttemptLiveAttemptView;
import com.example.portal.exam.telemetry.dto.AttemptTelemetryEventRequest;
import com.example.portal.exam.telemetry.dto.AttemptTelemetryHistoryResponse;
import com.example.portal.exam.telemetry.dto.AttemptTelemetryResultDetail;
import com.example.portal.exam.telemetry.dto.AttemptTelemetryTimelineResponse;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.ForbiddenException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.security.CurrentUser;
import com.example.portal.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.List;

/**
 * API endpoints for exam attempt telemetry used by the real-time monitoring console.
 */
@RestController
@RequestMapping("/api/attempts/telemetry")
@RequiredArgsConstructor
@Tag(name = "Attempt Telemetry", description = "Endpoints for live attempt monitoring")
public class AttemptTelemetryController {

    private final AttemptTelemetryService attemptTelemetryService;
    private final AttemptTelemetrySseBridge telemetrySseBridge;
    private final AttemptRepository attemptRepository;

    @PostMapping("/{attemptId}/events")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Record candidate telemetry event")
    public ResponseEntity<Void> recordCandidateEvent(@PathVariable String attemptId,
                                                     @Valid @RequestBody AttemptTelemetryEventRequest payload,
                                                     @CurrentUser UserPrincipal currentUser,
                                                     HttpServletRequest request) {
        Attempt attempt = attemptRepository.findByIdWithRelations(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        if (!attempt.getUser().getId().equals(currentUser.getId())) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        if (attempt.getAttemptType() != AttemptType.OFFICIAL) {
            throw new BadRequestException("Telemetria em tempo real é exclusiva para exames oficiais");
        }

        if (attempt.getStatus() == AttemptStatus.ABANDONED || attempt.getStatus() == AttemptStatus.GRADED) {
            throw new BadRequestException("Esta tentativa não está ativa para telemetria");
        }

        attemptTelemetryService.recordCandidateEvent(attempt, attempt.getUser(), payload, resolveClientIp(request));
        return ResponseEntity.accepted().build();
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Subscribe to live telemetry stream")
    public SseEmitter streamTelemetry() {
        return telemetrySseBridge.createEmitter();
    }

    @GetMapping("/active")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "List active attempts with latest telemetry snapshot")
    public ResponseEntity<List<AttemptLiveAttemptView>> listActiveAttempts() {
        return ResponseEntity.ok(attemptTelemetryService.loadActiveAttempts());
    }

    @GetMapping("/{attemptId}/snapshot")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get the latest telemetry snapshot for an attempt")
    public ResponseEntity<AttemptLiveAttemptView> getSnapshot(@PathVariable String attemptId) {
        return ResponseEntity.ok(attemptTelemetryService.loadSnapshot(attemptId));
    }

    @GetMapping("/{attemptId}/timeline")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get a paginated telemetry timeline for an attempt")
    public ResponseEntity<AttemptTelemetryTimelineResponse> getTimeline(@PathVariable String attemptId,
                                                                        @RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "50") int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 200);
        return ResponseEntity.ok(
                attemptTelemetryService.loadTimeline(attemptId, PageRequest.of(safePage, safeSize))
        );
    }

    @GetMapping("/history")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "List historical attempts with telemetry snapshot")
    public ResponseEntity<AttemptTelemetryHistoryResponse> listHistoricalAttempts(
            @RequestParam(required = false) List<String> status,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 200);

        List<AttemptStatus> statuses = resolveStatuses(status);
        PageRequest pageable = PageRequest.of(safePage, safeSize);
        var pageResult = attemptTelemetryService.loadHistoricalAttempts(statuses, search, pageable);

        AttemptTelemetryHistoryResponse payload = new AttemptTelemetryHistoryResponse(
                pageResult.getContent(),
                pageResult.getTotalElements(),
                pageResult.getNumber(),
                pageResult.getSize()
        );

        return ResponseEntity.ok(payload);
    }

    @GetMapping("/{attemptId}/detail")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get detailed result view for a completed attempt")
    public ResponseEntity<AttemptTelemetryResultDetail> getAttemptResultDetail(@PathVariable String attemptId) {
        return ResponseEntity.ok(attemptTelemetryService.loadAttemptResultDetail(attemptId));
    }

    private List<AttemptStatus> resolveStatuses(List<String> statusParams) {
        if (statusParams == null || statusParams.isEmpty()) {
            return List.of();
        }

        List<AttemptStatus> statuses = new ArrayList<>();
        for (String raw : statusParams) {
            if (raw == null || raw.isBlank()) {
                continue;
            }
            String[] tokens = raw.split(",");
            for (String token : tokens) {
                if (token == null || token.isBlank()) {
                    continue;
                }
                try {
                    statuses.add(AttemptStatus.valueOf(token.trim().toUpperCase()));
                } catch (IllegalArgumentException ex) {
                    throw new BadRequestException("Invalid attempt status filter: " + token);
                }
            }
        }
        return statuses;
    }

    private String resolveClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            String[] parts = forwarded.split(",");
            if (parts.length > 0) {
                return parts[0].trim();
            }
        }
        String realIp = request.getHeader("X-Real-IP");
        if (realIp != null && !realIp.isBlank()) {
            return realIp;
        }
        return request.getRemoteAddr();
    }
}

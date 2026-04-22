package com.example.portal.exam.telemetry;

import com.example.portal.exam.Attempt;
import com.example.portal.exam.AttemptQuestion;
import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import com.example.portal.exam.repository.AttemptRepository;
import com.example.portal.exam.telemetry.dto.*;
import com.example.portal.exam.dto.AttemptResultResponse;
import com.example.portal.exam.dto.DomainScoreDto;
import com.example.portal.user.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttemptTelemetryServiceImpl implements AttemptTelemetryService {

    private final AttemptTelemetryEventRepository eventRepository;
    private final AttemptTelemetrySnapshotRepository snapshotRepository;
    private final AttemptRepository attemptRepository;
    private final ObjectMapper objectMapper;

    private final List<AttemptTelemetryStreamListener> listeners = new CopyOnWriteArrayList<>();

    private static final List<String> DEFAULT_HISTORICAL_STATUS_NAMES = List.of(
            AttemptStatus.SUBMITTED.name(),
            AttemptStatus.EXPIRED.name(),
            AttemptStatus.GRADED.name(),
            AttemptStatus.ABANDONED.name(),
            AttemptStatus.CANCELLED.name());

    @Override
    @Transactional
    @SuppressWarnings("null")
    public AttemptTelemetryEvent recordCandidateEvent(Attempt attempt,
            User candidate,
            AttemptTelemetryEventRequest request,
            String clientIp) {
        if (attempt == null || attempt.getAttemptType() != AttemptType.OFFICIAL) {
            throw new IllegalStateException("Telemetry is restricted to official attempts");
        }
        AttemptTelemetryEvent event = AttemptTelemetryEvent.builder()
                .attempt(attempt)
                .eventType(request.eventType())
                .severity(request.severity())
                .stage(request.stage())
                .message(request.message())
                .payload(toJson(request.metadata()))
                .suspicious(request.isSuspicious())
                .createdBy(candidate != null ? candidate.getId() : null)
                .build();

        AttemptTelemetryEvent persisted = eventRepository.save(event);
        AttemptTelemetrySnapshot snapshot = upsertSnapshot(attempt, candidate, request, clientIp, persisted);
        updateSnapshotOutcomeFields(snapshot, attempt);
        notifyListeners(persisted, snapshot);
        return persisted;
    }

    @Override
    @Transactional
    @SuppressWarnings("null")
    public AttemptTelemetryEvent recordSystemEvent(String attemptId,
            String message,
            AttemptTelemetrySeverity severity,
            String type) {
        String normalizedAttemptId = Objects.requireNonNull(attemptId, "attemptId must not be null");
        Attempt attempt = attemptRepository.findById(normalizedAttemptId)
            .orElseThrow(() -> new EntityNotFoundException("Attempt not found: " + attemptId));
        if (attempt.getAttemptType() != AttemptType.OFFICIAL) {
            log.debug("attempt.telemetry.skip.non_official attempt={}", attemptId);
            return null;
        }
        AttemptTelemetryEvent event = AttemptTelemetryEvent.builder()
                .attempt(attempt)
                .eventType(type)
                .severity(severity)
                .message(message)
                .suspicious(severity == AttemptTelemetrySeverity.ALERT || severity == AttemptTelemetrySeverity.CRITICAL)
                .build();
        AttemptTelemetryEvent persisted = eventRepository.save(event);
        AttemptTelemetrySnapshot snapshot = snapshotRepository.findById(normalizedAttemptId)
                .orElseGet(() -> seedSnapshot(attempt, attempt.getUser()));
        snapshot.setStatus(attempt.getStatus().name());
        snapshot.setLastEventType(type);
        snapshot.setLastEventSeverity(severity.name());
        snapshot.setLastEventMessage(message);
        snapshot.setLastEventAt(persisted.getCreatedAt());
        if (attempt.getExpiryTime() != null) {
            snapshot.setExpiresAt(attempt.getExpiryTime().toInstant(ZoneOffset.UTC));
        }
        if (attempt.getStartTime() != null) {
            snapshot.setStartedAt(attempt.getStartTime().toInstant(ZoneOffset.UTC));
        }
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS) {
            snapshot.setRemainingSeconds(0);
        }
        updateSnapshotOutcomeFields(snapshot, attempt);
        snapshot.touch(persisted.getCreatedAt());
        snapshotRepository.save(snapshot);
        notifyListeners(persisted, snapshot);
        return persisted;
    }

    @Override
    @Transactional(readOnly = true)
    public AttemptTelemetryTimelineResponse loadTimeline(String attemptId, Pageable pageable) {
        String requiredAttemptId = Objects.requireNonNull(attemptId, "attemptId must not be null");
        Page<AttemptTelemetryEvent> page = eventRepository.findByAttemptIdOrderByCreatedAtDesc(requiredAttemptId, pageable);
        List<AttemptTelemetryEventView> events = page.stream()
                .map(this::toView)
                .toList();
        return new AttemptTelemetryTimelineResponse(events, page.getTotalElements(), page.getNumber(), page.getSize());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttemptLiveAttemptView> loadActiveAttempts() {
        List<String> statuses = List.of(AttemptStatus.IN_PROGRESS.name(), AttemptStatus.SUBMITTED.name());
        return snapshotRepository
            .findByStatusInAndAttemptTypeOrderByUpdatedAtDesc(statuses, AttemptType.OFFICIAL.name())
                .stream()
                .map(this::toLiveView)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AttemptLiveAttemptView loadSnapshot(String attemptId) {
        String requiredAttemptId = Objects.requireNonNull(attemptId, "attemptId must not be null");
        AttemptTelemetrySnapshot snapshot = snapshotRepository.findById(requiredAttemptId)
                .orElseThrow(() -> new EntityNotFoundException("Snapshot not found for attempt " + attemptId));
        if (!AttemptType.OFFICIAL.name().equalsIgnoreCase(snapshot.getAttemptType())) {
            throw new EntityNotFoundException("Snapshot not found for attempt " + attemptId);
        }
        return toLiveView(snapshot);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AttemptLiveAttemptView> loadHistoricalAttempts(List<AttemptStatus> statuses,
            String search,
            Pageable pageable) {
        List<String> statusNames = resolveStatuses(statuses);
        String normalizedSearch = normalizeSearch(search);
        Page<AttemptTelemetrySnapshot> page = snapshotRepository.searchByStatuses(statusNames, normalizedSearch,
            AttemptType.OFFICIAL.name(), pageable);
        return page.map(this::toLiveView);
    }

    @Override
    @Transactional(readOnly = true)
    public AttemptTelemetryResultDetail loadAttemptResultDetail(String attemptId) {
        String requiredAttemptId = Objects.requireNonNull(attemptId, "attemptId must not be null");
        Attempt attempt = attemptRepository.findByIdWithQuestions(requiredAttemptId)
                .orElseThrow(() -> new EntityNotFoundException("Attempt not found: " + attemptId));
        // Garantir que as opções das questões estejam carregadas para domínio e tempo
        attemptRepository.findAttemptQuestionOptions(requiredAttemptId);

        AttemptTelemetrySnapshot snapshot = snapshotRepository.findById(requiredAttemptId).orElse(null);
        AttemptLiveAttemptView snapshotView = snapshot != null
                ? toLiveView(snapshot)
                : buildFallbackView(attempt);

        AttemptResultResponse resultResponse = buildResultResponse(attempt);
        AttemptTelemetryAnalytics analytics = buildAnalytics(attemptId, attempt);

        return new AttemptTelemetryResultDetail(snapshotView, resultResponse, analytics);
    }

    @Override
    public void registerStreamListener(AttemptTelemetryStreamListener listener) {
        listeners.add(listener);
    }

    @Override
    public void unregisterStreamListener(AttemptTelemetryStreamListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners(AttemptTelemetryEvent event, AttemptTelemetrySnapshot snapshot) {
        AttemptTelemetryStreamEvent streamEvent = new AttemptTelemetryStreamEvent(
                event.getAttempt().getId(),
                event.getEventType(),
                event.getSeverity(),
                event.getMessage(),
                event.getCreatedAt(),
                snapshot != null ? toLiveView(snapshot) : null);
        listeners.forEach(listener -> {
            try {
                listener.onTelemetryEvent(streamEvent);
            } catch (Exception ex) {
                log.warn("attempt.telemetry.listener.failure attempt={} listener={} message={}",
                        event.getAttempt().getId(), listener.getClass().getSimpleName(), ex.getMessage());
            }
        });
    }

    private AttemptTelemetryEventView toView(AttemptTelemetryEvent entity) {
        return new AttemptTelemetryEventView(
                entity.getId(),
                entity.getSeverity(),
                entity.getEventType(),
                entity.getStage(),
                entity.getMessage(),
                entity.getPayload(),
                entity.isSuspicious(),
                entity.getCreatedAt());
    }

    private AttemptLiveAttemptView toLiveView(AttemptTelemetrySnapshot snapshot) {
        return new AttemptLiveAttemptView(
                snapshot.getAttemptId(),
                snapshot.getUserName(),
                snapshot.getUserEmail(),
                snapshot.getCertificationCode(),
                snapshot.getCertificationTitle(),
                snapshot.getStatus(),
                snapshot.getQuestionCount(),
                snapshot.getAnsweredCount(),
                snapshot.getFlaggedCount(),
                snapshot.getProgressPercent(),
                snapshot.getRemainingSeconds(),
                snapshot.getActiveQuestionRef(),
                snapshot.getNetworkQuality(),
                snapshot.getFocusLostCount(),
                snapshot.getMultipleTabCount(),
                snapshot.getSuspiciousCount(),
                snapshot.getSuspiciousNotes(),
                snapshot.getLastEventType(),
                snapshot.getLastEventSeverity(),
                snapshot.getLastEventMessage(),
                snapshot.getLastEventAt(),
                snapshot.getStartedAt(),
                snapshot.getExpiresAt(),
                snapshot.getScore(),
                snapshot.getPassingScore(),
                snapshot.getPassed(),
                snapshot.getAttemptType(),
                snapshot.getSubmittedAt(),
                snapshot.getCompletedAt(),
                snapshot.getDurationSeconds());
    }

    private AttemptTelemetrySnapshot upsertSnapshot(Attempt attempt,
            User candidate,
            AttemptTelemetryEventRequest request,
            String clientIp,
            AttemptTelemetryEvent persistedEvent) {
        String attemptId = Objects.requireNonNull(attempt.getId(), "Attempt id must not be null");
        AttemptTelemetrySnapshot snapshot = snapshotRepository.findById(attemptId)
            .orElseGet(() -> seedSnapshot(attempt, candidate));

        snapshot.setStatus(attempt.getStatus().name());
        snapshot.setAnsweredCount(firstNonNull(request.answeredCount(), snapshot.getAnsweredCount()));
        snapshot.setFlaggedCount(firstNonNull(request.flaggedCount(), snapshot.getFlaggedCount()));
        snapshot.setQuestionCount(firstNonNull(attempt.getQuestionCount(), snapshot.getQuestionCount()));
        snapshot.setProgressPercent(computeProgress(snapshot.getAnsweredCount(), snapshot.getQuestionCount()));
        snapshot.setRemainingSeconds(
                request.remainingSeconds() != null ? request.remainingSeconds() : snapshot.getRemainingSeconds());
        snapshot.setActiveQuestionRef(resolveQuestionRef(request));
        snapshot.setNetworkQuality(
                request.networkQuality() != null ? request.networkQuality() : snapshot.getNetworkQuality());
        snapshot.setClientFingerprint(resolveFingerprint(snapshot.getClientFingerprint(), request.metadata()));
        snapshot.setLastIp(clientIp != null ? clientIp : snapshot.getLastIp());

        if (Boolean.FALSE.equals(request.hasFocus())) {
            snapshot.incrementFocusLost();
        }
        if (Boolean.TRUE.equals(request.multipleTabsDetected())) {
            snapshot.incrementMultipleTab();
        }
        if (request.isSuspicious()) {
            snapshot.incrementSuspicious(buildSuspicionNote(request));
        }

        snapshot.setLastEventType(request.eventType());
        snapshot.setLastEventSeverity(request.severity().name());
        snapshot.setLastEventMessage(request.message());
        snapshot.setLastEventAt(persistedEvent.getCreatedAt());
        updateSnapshotOutcomeFields(snapshot, attempt);
        snapshot.touch(persistedEvent.getCreatedAt());

        return Objects.requireNonNull(snapshotRepository.save(snapshot));
    }

    @SuppressWarnings("null")
    private AttemptTelemetrySnapshot seedSnapshot(Attempt attempt, User candidate) {
        AttemptTelemetrySnapshot snapshot = AttemptTelemetrySnapshot.builder()
                .attemptId(attempt.getId())
                .userId(candidate != null ? candidate.getId() : attempt.getUser().getId())
                .userEmail(candidate != null ? candidate.getEmail() : attempt.getUser().getEmail())
                .userName(candidate != null ? candidate.getName() : attempt.getUser().getName())
                .certificationId(attempt.getCertification().getId())
                .certificationCode(attempt.getCertification().getCode())
                .certificationTitle(attempt.getCertification().getTitle())
                .status(attempt.getStatus().name())
                .questionCount(attempt.getQuestionCount())
                .answeredCount(0)
                .flaggedCount(0)
                .progressPercent(0.0)
                .remainingSeconds(attempt.getDurationMinutes() != null ? attempt.getDurationMinutes() * 60 : null)
                .startedAt(attempt.getStartTime() != null ? attempt.getStartTime().toInstant(ZoneOffset.UTC)
                        : Instant.now())
                .expiresAt(attempt.getExpiryTime() != null ? attempt.getExpiryTime().toInstant(ZoneOffset.UTC) : null)
                .focusLostCount(0)
                .multipleTabCount(0)
                .suspiciousCount(0)
                .attemptType(attempt.getAttemptType() != null ? attempt.getAttemptType().name() : null)
                .durationSeconds(computeDurationSeconds(attempt))
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
        return snapshotRepository.save(snapshot);
    }

    private Double computeProgress(Integer answered, Integer total) {
        if (answered == null || total == null || total == 0) {
            return null;
        }
        double progress = (double) answered / total * 100d;
        return Math.min(100d, Math.max(0d, progress));
    }

    private String resolveQuestionRef(AttemptTelemetryEventRequest request) {
        if (request.questionId() != null) {
            return request.questionId();
        }
        if (request.questionIndex() != null) {
            return "#" + request.questionIndex();
        }
        return null;
    }

    private String resolveFingerprint(String existing, Map<String, Object> metadata) {
        if (metadata == null || metadata.isEmpty()) {
            return existing;
        }
        if (existing != null && !existing.isBlank()) {
            return existing;
        }
        try {
            return objectMapper.writeValueAsString(metadata);
        } catch (JsonProcessingException e) {
            log.debug("attempt.telemetry.fingerprint.serialization.failure message={} metadata={}", e.getMessage(),
                    metadata);
            return existing;
        }
    }

    private String buildSuspicionNote(AttemptTelemetryEventRequest request) {
        if (request.message() != null && !request.message().isBlank()) {
            return request.message();
        }
        return "suspicious event detected";
    }

    private String toJson(Map<String, Object> metadata) {
        if (metadata == null || metadata.isEmpty()) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(metadata);
        } catch (JsonProcessingException e) {
            log.warn("attempt.telemetry.payload.serialization.failure message={}", e.getMessage());
            return null;
        }
    }

    private Integer firstNonNull(Integer candidate, Integer fallback) {
        return candidate != null ? candidate : fallback;
    }

    private void updateSnapshotOutcomeFields(AttemptTelemetrySnapshot snapshot, Attempt attempt) {
        if (snapshot == null || attempt == null) {
            return;
        }

        if (attempt.getScore() != null) {
            snapshot.setScore(attempt.getScore());
        }
        if (attempt.getPassingScore() != null) {
            snapshot.setPassingScore(attempt.getPassingScore());
        }
        if (attempt.getPassed() != null) {
            snapshot.setPassed(attempt.getPassed());
        }
        if (attempt.getAttemptType() != null) {
            snapshot.setAttemptType(attempt.getAttemptType().name());
        }

        snapshot.setSubmittedAt(toInstant(attempt.getEndTime()));
        snapshot.setCompletedAt(toInstant(attempt.getCompletedAt()));
        Integer durationSeconds = computeDurationSeconds(attempt);
        if (durationSeconds != null) {
            snapshot.setDurationSeconds(durationSeconds);
        }
    }

    private AttemptLiveAttemptView buildFallbackView(Attempt attempt) {
        List<AttemptQuestion> questions = Optional.ofNullable(attempt.getQuestions()).orElseGet(Collections::emptyList);
        int answeredCount = (int) questions.stream().filter(q -> Boolean.TRUE.equals(q.getAnswered())).count();
        int flaggedCount = (int) questions.stream().filter(q -> Boolean.TRUE.equals(q.getFlagged())).count();
        Double progressPercent = attempt.getQuestionCount() != null && attempt.getQuestionCount() > 0
                ? (answeredCount * 100.0) / attempt.getQuestionCount()
                : null;

        return new AttemptLiveAttemptView(
                attempt.getId(),
                attempt.getUser() != null ? attempt.getUser().getName() : null,
                attempt.getUser() != null ? attempt.getUser().getEmail() : null,
                attempt.getCertification() != null ? attempt.getCertification().getCode() : null,
                attempt.getCertification() != null ? attempt.getCertification().getTitle() : null,
                attempt.getStatus() != null ? attempt.getStatus().name() : null,
                attempt.getQuestionCount(),
                answeredCount,
                flaggedCount,
                progressPercent,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                attempt.getStartTime() != null ? attempt.getStartTime().toInstant(ZoneOffset.UTC) : null,
                attempt.getExpiryTime() != null ? attempt.getExpiryTime().toInstant(ZoneOffset.UTC) : null,
                attempt.getScore(),
                attempt.getPassingScore(),
                attempt.getPassed(),
                attempt.getAttemptType() != null ? attempt.getAttemptType().name() : null,
                toInstant(attempt.getEndTime()),
                toInstant(attempt.getCompletedAt()),
                computeDurationSeconds(attempt));
    }

    private AttemptResultResponse buildResultResponse(Attempt attempt) {
        Map<String, DomainScoreDto> domainScores = parseDomainScores(attempt.getDomainScores());

        List<AttemptQuestion> questions = Optional.ofNullable(attempt.getQuestions())
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .collect(Collectors.collectingAndThen(Collectors.toMap(
                        AttemptQuestion::getId,
                        q -> q,
                        (existing, duplicate) -> existing,
                        LinkedHashMap::new), map -> new ArrayList<>(map.values())));

        int totalQuestions = questions.size();
        int answered = (int) questions.stream().filter(q -> Boolean.TRUE.equals(q.getAnswered())).count();
        int correct = (int) questions.stream().filter(q -> Boolean.TRUE.equals(q.getCorrect())).count();
        int incorrect = answered - correct;
        int unanswered = totalQuestions - answered;

        if (domainScores.isEmpty()) {
            domainScores = computeDomainScoresFromQuestions(questions);
        }

        AttemptResultResponse.AttemptResultResponseBuilder builder = AttemptResultResponse.builder()
                .attemptId(attempt.getId())
                .score(attempt.getScore())
                .passingScore(attempt.getPassingScore())
                .passed(attempt.getPassed())
                .totalQuestions(totalQuestions)
                .correctQuestions(correct)
                .incorrectQuestions(Math.max(incorrect, 0))
                .unansweredQuestions(Math.max(unanswered, 0))
                .domainScores(domainScores)
                .certificateIssued(Boolean.FALSE);

        return builder.build();
    }

    private Map<String, DomainScoreDto> computeDomainScoresFromQuestions(List<AttemptQuestion> questions) {
        if (questions == null || questions.isEmpty()) {
            return Collections.emptyMap();
        }

        Map<String, DomainScoreDto> result = new LinkedHashMap<>();
        for (AttemptQuestion question : questions) {
            if (question == null || question.getQuestion() == null) {
                continue;
            }
            String domain = question.getQuestion().getDomain();
            DomainScoreDto dto = result.computeIfAbsent(domain, key -> DomainScoreDto.builder()
                    .domainName(key)
                    .correctCount(0)
                    .totalCount(0)
                    .build());

            dto.setTotalCount(dto.getTotalCount() + 1);
            if (Boolean.TRUE.equals(question.getCorrect())) {
                dto.setCorrectCount(dto.getCorrectCount() + 1);
            }
        }

        result.values().forEach(dto -> {
            int total = dto.getTotalCount() != null ? dto.getTotalCount() : 0;
            int correct = dto.getCorrectCount() != null ? dto.getCorrectCount() : 0;
            dto.setScore((double) correct);
            dto.setMaxScore((double) total);
            dto.setPercentage(total > 0 ? (correct * 100.0 / total) : 0.0);
        });

        return result;
    }

    private Map<String, DomainScoreDto> parseDomainScores(String json) {
        if (json == null || json.isBlank()) {
            return new LinkedHashMap<>();
        }
        try {
            return objectMapper.readValue(json, new TypeReference<Map<String, DomainScoreDto>>() {
            });
        } catch (Exception ex) {
            log.warn("attempt.telemetry.domainScores.parse.failure message={}", ex.getMessage());
            return new LinkedHashMap<>();
        }
    }

    private AttemptTelemetryAnalytics buildAnalytics(String attemptId, Attempt attempt) {
        List<Integer> timeSpent = Optional.ofNullable(attempt.getQuestions())
                .orElseGet(Collections::emptyList)
                .stream()
                .map(AttemptQuestion::getTimeSpent)
                .filter(Objects::nonNull)
                .filter(value -> value >= 0)
                .sorted()
                .toList();

        Double average = timeSpent.isEmpty() ? null
                : timeSpent.stream().mapToInt(Integer::intValue).average().orElse(0d);
        Double median = timeSpent.isEmpty() ? null : percentile(timeSpent, 50);
        Double percentile90 = timeSpent.isEmpty() ? null : percentile(timeSpent, 90);
        Integer fastest = timeSpent.isEmpty() ? null : timeSpent.get(0);
        Integer slowest = timeSpent.isEmpty() ? null : timeSpent.get(timeSpent.size() - 1);

        long totalEvents = eventRepository.countByAttemptId(attemptId);
        long suspiciousEvents = eventRepository.countByAttemptIdAndSuspiciousIsTrue(attemptId);

        Map<String, Long> severityBreakdown = eventRepository.countBySeverity(attemptId).stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        row -> row[0] != null ? row[0].toString() : "UNKNOWN",
                        row -> row[1] instanceof Number number ? number.longValue() : 0L,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new));

        return new AttemptTelemetryAnalytics(
                average,
                median,
                percentile90,
                fastest,
                slowest,
                totalEvents,
                suspiciousEvents,
                severityBreakdown);
    }

    private Double percentile(List<Integer> sortedValues, double percentile) {
        if (sortedValues == null || sortedValues.isEmpty()) {
            return null;
        }
        if (sortedValues.size() == 1) {
            return sortedValues.get(0).doubleValue();
        }

        double index = (percentile / 100d) * (sortedValues.size() - 1);
        int lowerIndex = (int) Math.floor(index);
        int upperIndex = (int) Math.ceil(index);

        if (lowerIndex == upperIndex) {
            return sortedValues.get(lowerIndex).doubleValue();
        }

        double lowerValue = sortedValues.get(lowerIndex);
        double upperValue = sortedValues.get(upperIndex);
        double weight = index - lowerIndex;
        return lowerValue + ((upperValue - lowerValue) * weight);
    }

    private List<String> resolveStatuses(List<AttemptStatus> statuses) {
        if (statuses == null || statuses.isEmpty()) {
            return DEFAULT_HISTORICAL_STATUS_NAMES;
        }
        return statuses.stream()
                .filter(Objects::nonNull)
                .map(Enum::name)
                .distinct()
                .toList();
    }

    private String normalizeSearch(String search) {
        if (search == null) {
            return null;
        }
        String trimmed = search.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private Integer computeDurationSeconds(Attempt attempt) {
        if (attempt == null) {
            return null;
        }
        LocalDateTime started = attempt.getStartTime();
        LocalDateTime completed = attempt.getCompletedAt();
        if (started != null && completed != null) {
            long seconds = Duration.between(started, completed).getSeconds();
            return seconds < 0 ? null : Math.toIntExact(Math.min(seconds, Integer.MAX_VALUE));
        }
        if (attempt.getDurationMinutes() != null) {
            long seconds = (long) attempt.getDurationMinutes() * 60L;
            return Math.toIntExact(Math.min(seconds, Integer.MAX_VALUE));
        }
        return null;
    }

    private Instant toInstant(LocalDateTime value) {
        return value != null ? value.toInstant(ZoneOffset.UTC) : null;
    }
}

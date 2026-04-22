package com.example.portal.user.service.impl;

import com.example.portal.certification.service.CertificationService;
import com.example.portal.certificate.CertificateStatus;
import com.example.portal.certificate.dto.CertificateSummaryResponse;
import com.example.portal.certificate.service.CertificateService;
import com.example.portal.exam.AttemptType;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.dto.AttemptSummaryResponse;
import com.example.portal.exam.service.AttemptService;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.notification.NotificationService;
import com.example.portal.user.dto.*;
import com.example.portal.user.service.UserDashboardService;
import com.example.portal.user.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Implementação do serviço de dashboard do usuário candidato
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UserDashboardServiceImpl implements UserDashboardService {

    private final UserProfileService userProfileService;
    private final NotificationService notificationService;
    private final CertificationService certificationService;
    private final CertificateService certificateService;
    private final AttemptService attemptService;
    private final ExamAssignmentRepository examAssignmentRepository;

    @Override
    @Transactional(readOnly = true)
    public DashboardOverviewResponse getDashboardOverview(String userId) {
        log.debug("Obtendo visão geral do dashboard para usuário: {}", userId);
        
        try {
            // Buscar dados básicos do usuário
            var userProfile = userProfileService.getUserProfile(userId);
            
            // Contar notificações não lidas (dados reais)
            long unreadNotifications = notificationService.countUnreadNotifications(userId);
            
            // Buscar certificados do usuário para métricas agregadas
            var certificatesPage = certificateService.getUserCertificates(userId,
                PageRequest.of(0, 50), null);
            List<CertificateSummaryResponse> certificateList = certificatesPage.getContent();

            int earnedCertificates = (int) certificatesPage.getTotalElements();

            LocalDate today = LocalDate.now();
            int activeCertifications = (int) certificateList.stream()
                .filter(cert -> cert.getStatus() == CertificateStatus.ACTIVE
                    && cert.getExpireDate() != null
                    && cert.getExpireDate().isAfter(today))
                .map(CertificateSummaryResponse::getCertificationId)
                .filter(Objects::nonNull)
                .distinct()
                .count();
            
            // Buscar próximo evento real
            NextEventInfo nextEvent = getNextEvent(userId);
            
            return DashboardOverviewResponse.builder()
                .displayName(userProfile.name())
                .avatarUrl(userProfile.avatarUrl())
                .unreadNotifications(unreadNotifications)
                .activeCertifications(activeCertifications)
                .earnedCertificates(earnedCertificates)
                .nextEvent(nextEvent)
                .build();
                
        } catch (Exception e) {
            log.error("Erro ao obter visão geral do dashboard para usuário {}: {}", userId, e.getMessage());
            throw new RuntimeException("Erro ao carregar visão geral do dashboard", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardStatsResponse getUserStats(String userId) {
        log.debug("Obtendo estatísticas para usuário: {}", userId);
        
        try {
            var attemptsResponse = attemptService.getUserAttempts(userId, 0, 200);
            List<AttemptSummaryResponse> attempts = attemptsResponse.getContent();

            int totalAttempts = attempts.size();
            long officialAttempts = attempts.stream()
                .filter(attempt -> attempt.getAttemptType() == AttemptType.OFFICIAL)
                .count();
            long simulationAttempts = attempts.stream()
                .filter(attempt -> attempt.getAttemptType() == AttemptType.SIMULATION)
                .count();

            long approvedAttempts = attempts.stream()
                .filter(attempt -> Boolean.TRUE.equals(attempt.getPassed()))
                .count();
            double passRate = totalAttempts > 0 ? (approvedAttempts * 100.0) / totalAttempts : 0.0;

            DoubleSummaryStatistics scoreStats = attempts.stream()
                .map(AttemptSummaryResponse::getScore)
                .filter(Objects::nonNull)
                .mapToDouble(Double::doubleValue)
                .summaryStatistics();

            Double averageScore = scoreStats.getCount() > 0 ? round(scoreStats.getAverage(), 1) : null;
            Double bestScore = scoreStats.getCount() > 0 ? round(scoreStats.getMax(), 1) : null;

            String bestScoreCertification = null;
            if (scoreStats.getCount() > 0) {
                double rawBestScore = scoreStats.getMax();
                bestScoreCertification = attempts.stream()
                    .filter(attempt -> attempt.getScore() != null && Double.compare(attempt.getScore(), rawBestScore) == 0)
                    .map(AttemptSummaryResponse::getCertificationTitle)
                    .findFirst()
                    .orElse(null);
            }

            LastAttemptSummary lastAttempt = attempts.stream()
                .filter(attempt -> attempt.getEndTime() != null)
                .max(Comparator.comparing(AttemptSummaryResponse::getEndTime))
                .map(attempt -> LastAttemptSummary.builder()
                    .attemptId(attempt.getId())
                    .certificationName(attempt.getCertificationTitle())
                    .attemptType(attempt.getAttemptType())
                    .score(attempt.getScore())
                    .passed(attempt.getPassed())
                    .completedAt(toLocalDateTime(attempt.getEndTime()))
                    .build())
                .orElse(null);

            return DashboardStatsResponse.builder()
                .totalAttempts(totalAttempts)
                .officialAttempts((int) officialAttempts)
                .simulationAttempts((int) simulationAttempts)
                .passRate(round(passRate, 1))
                .averageScore(averageScore)
                .bestScore(bestScore)
                .bestScoreCertification(bestScoreCertification)
                .lastAttempt(lastAttempt)
                .build();
                
        } catch (Exception e) {
            log.error("Erro ao obter estatísticas para usuário {}: {}", userId, e.getMessage());
            throw new RuntimeException("Erro ao carregar estatísticas do usuário", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardCertificationProgressResponse getCertificationsProgress(String userId, int limit) {
        log.debug("Obtendo progresso em certificações para usuário: {}", userId);
        
        try {
            List<CertificationProgressItem> certifications = new ArrayList<>();
            
            // Buscar tentativas recentes para identificar certificações ativas (limitando consulta)
            var recentAttempts = attemptService.getUserAttempts(userId, 0, Math.min(limit * 6, 120));

            var certificationGroups = recentAttempts.getContent().stream()
                .collect(Collectors.groupingBy(AttemptSummaryResponse::getCertificationId));

            certificationGroups.entrySet().stream()
                .sorted((left, right) -> {
                    OffsetDateTime leftMostRecent = left.getValue().stream()
                        .map(AttemptSummaryResponse::getEndTime)
                        .filter(Objects::nonNull)
                        .max(OffsetDateTime::compareTo)
                        .orElse(OffsetDateTime.MIN);
                    OffsetDateTime rightMostRecent = right.getValue().stream()
                        .map(AttemptSummaryResponse::getEndTime)
                        .filter(Objects::nonNull)
                        .max(OffsetDateTime::compareTo)
                        .orElse(OffsetDateTime.MIN);
                    return rightMostRecent.compareTo(leftMostRecent);
                })
                .limit(limit)
                .forEach(entry -> {
                    String certificationId = entry.getKey();
                    if (certificationId == null) {
                        log.warn("Tentativa sem certificação associada encontrada ao calcular progresso para usuário {}", userId);
                        return;
                    }
                    var attempts = entry.getValue();

                    try {
                        var certification = certificationService.getCertificationById(certificationId);

                        LocalDateTime lastActivity = attempts.stream()
                            .map(AttemptSummaryResponse::getEndTime)
                            .filter(Objects::nonNull)
                            .max(OffsetDateTime::compareTo)
                            .map(UserDashboardServiceImpl::toLocalDateTime)
                            .orElse(null);

                        var bestScoreOpt = attempts.stream()
                            .map(AttemptSummaryResponse::getScore)
                            .filter(Objects::nonNull)
                            .mapToDouble(Double::doubleValue)
                            .max();

                        Double bestScore = bestScoreOpt.isPresent()
                            ? round(bestScoreOpt.getAsDouble(), 1)
                            : null;

                        Double lastScore = attempts.stream()
                            .filter(attempt -> attempt.getEndTime() != null)
                            .max(Comparator.comparing(AttemptSummaryResponse::getEndTime))
                            .map(AttemptSummaryResponse::getScore)
                            .filter(Objects::nonNull)
                            .map(score -> round(score, 1))
                            .orElse(null);

                        boolean passed = attempts.stream()
                            .anyMatch(attempt -> Boolean.TRUE.equals(attempt.getPassed()));

                        CertificationProgressItem item = CertificationProgressItem.builder()
                            .certificationId(certificationId)
                            .name(certification.getTitle())
                            .code(certification.getCode())
                            .attemptsCount(attempts.size())
                            .bestScore(bestScore)
                            .lastScore(lastScore)
                            .passed(passed)
                            .lastActivity(lastActivity)
                            .build();

                        certifications.add(item);

                    } catch (Exception e) {
                        log.warn("Erro ao buscar dados da certificação {}: {}", certificationId, e.getMessage());
                    }
                });

            certifications.sort(Comparator.comparing(CertificationProgressItem::getLastActivity,
                Comparator.nullsLast(Comparator.naturalOrder())).reversed());

            var latestCertificatesPage = certificateService.getUserCertificates(userId, PageRequest.of(0, Math.max(limit, 5)), null);
            List<CertificateSummaryResponse> latestCertificates = latestCertificatesPage.getContent().stream()
                .sorted(Comparator.comparing(
                    (CertificateSummaryResponse cert) -> cert.getIssueDate() != null
                        ? cert.getIssueDate().atStartOfDay()
                        : LocalDateTime.MIN
                ).reversed())
                .limit(limit)
                .collect(Collectors.toList());

            return DashboardCertificationProgressResponse.builder()
                .certifications(certifications)
                .recommendations(new ArrayList<>())
                .latestCertificates(latestCertificates)
                .build();
                
        } catch (Exception e) {
            log.error("Erro ao obter progresso em certificações para usuário {}: {}", userId, e.getMessage());
            throw new RuntimeException("Erro ao carregar progresso em certificações", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardRecentActivityResponse getRecentActivities(String userId, int limit) {
        log.debug("Obtendo atividades recentes para usuário: {}", userId);
        
        try {
            List<RecentActivityItem> activities = new ArrayList<>();
            LocalDateTime weekAgo = LocalDateTime.now().minusDays(7);
            
            var recentAttempts = attemptService.getUserAttempts(userId, 0, Math.min(limit * 2, 20));
            for (var attempt : recentAttempts.getContent()) {
                if (attempt.getEndTime() == null) {
                    continue;
                }

                String attemptLabel = attempt.getAttemptType() == AttemptType.OFFICIAL
                    ? "Official exam"
                    : "Simulation";

                String description = String.format("%s • %s", attemptLabel,
                    attempt.getScore() != null ? "Score: " + round(attempt.getScore(), 1) : "No score recorded");

                if (Boolean.TRUE.equals(attempt.getPassed())) {
                    description += " • Passed";
                } else if (Boolean.FALSE.equals(attempt.getPassed())) {
                    description += " • Under review";
                }

                String attemptActionUrl = null;
                if (attempt.getId() != null) {
                    attemptActionUrl = attempt.getAttemptType() == AttemptType.SIMULATION
                        ? "/app/simulator/" + attempt.getId() + "/result"
                        : "/app/exams/" + attempt.getId() + "/result";
                }

                activities.add(RecentActivityItem.builder()
                    .type("EXAM_ATTEMPT")
                    .title(attempt.getCertificationTitle())
                    .description(description)
                    .timestamp(toLocalDateTime(attempt.getEndTime()))
                    .icon(attempt.getAttemptType() == AttemptType.OFFICIAL ? "shield-check" : "document-text")
                    .statusColor(Boolean.TRUE.equals(attempt.getPassed()) ? "success" : "info")
                    .actionUrl(attemptActionUrl)
                    .build());
            }

            var certificatePage = certificateService.getUserCertificates(userId, PageRequest.of(0, Math.min(limit * 2, 10)), null);
            certificatePage.getContent().forEach(cert -> {
                LocalDateTime eventTime = cert.getRevokedAt() != null
                    ? LocalDateTime.ofInstant(cert.getRevokedAt(), ZoneId.systemDefault())
                    : cert.getIssueDate() != null ? cert.getIssueDate().atStartOfDay() : null;

                if (eventTime == null) {
                    return;
                }

                boolean revoked = cert.getStatus() == CertificateStatus.REVOKED;
                String type = revoked ? "CERTIFICATE_REVOKED" : "CERTIFICATE_ISSUED";
                String title = revoked ? "Certificate revoked" : "New certificate issued";
                String description = cert.getCertificationName();

                activities.add(RecentActivityItem.builder()
                    .type(type)
                    .title(title)
                    .description(description)
                    .timestamp(eventTime)
                    .icon("certificate")
                    .statusColor(revoked ? "danger" : "success")
                    .actionUrl("/app/certificates")
                    .build());
            });

            List<RecentActivityItem> orderedActivities = activities.stream()
                .sorted(Comparator.comparing(RecentActivityItem::getTimestamp, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .limit(limit)
                .collect(Collectors.toList());

            int activeDays = (int) orderedActivities.stream()
                .filter(activity -> activity.getTimestamp() != null && activity.getTimestamp().isAfter(weekAgo))
                .map(activity -> activity.getTimestamp().toLocalDate())
                .distinct()
                .count();

            long attemptsThisWeek = orderedActivities.stream()
                .filter(activity -> "EXAM_ATTEMPT".equals(activity.getType())
                    && activity.getTimestamp() != null
                    && activity.getTimestamp().isAfter(weekAgo))
                .count();

            long certificatesIssuedThisWeek = orderedActivities.stream()
                .filter(activity -> "CERTIFICATE_ISSUED".equals(activity.getType())
                    && activity.getTimestamp() != null
                    && activity.getTimestamp().isAfter(weekAgo))
                .count();

            long certificatesRevokedThisWeek = orderedActivities.stream()
                .filter(activity -> "CERTIFICATE_REVOKED".equals(activity.getType())
                    && activity.getTimestamp() != null
                    && activity.getTimestamp().isAfter(weekAgo))
                .count();

            WeeklyActivitySummary weeklySummary = WeeklyActivitySummary.builder()
                .activeDays(activeDays)
                .attemptsCount((int) attemptsThisWeek)
                .certificatesIssued((int) certificatesIssuedThisWeek)
                .certificatesRevoked((int) certificatesRevokedThisWeek)
                .build();

            return DashboardRecentActivityResponse.builder()
                .activities(orderedActivities)
                .weeklySummary(weeklySummary)
                .build();
                
        } catch (Exception e) {
            log.error("Erro ao obter atividades recentes para usuário {}: {}", userId, e.getMessage());
            throw new RuntimeException("Erro ao carregar atividades recentes", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardUpcomingResponse getUpcomingEvents(String userId, int limit) {
        log.debug("Obtendo próximos eventos para usuário: {}", userId);
        
        try {
            if (limit <= 0) {
                return DashboardUpcomingResponse.builder()
                    .examSessions(new ArrayList<>())
                    .certificationDeadlines(new ArrayList<>())
                    .reminders(new ArrayList<>())
                    .build();
            }

            var consideredStatuses = EnumSet.of(ExamAssignmentStatus.ASSIGNED, ExamAssignmentStatus.IN_PROGRESS);
            OffsetDateTime referenceTime = OffsetDateTime.now(ZoneOffset.UTC);

            List<UpcomingExamSession> examSessions = examAssignmentRepository
                .findUpcomingAssignmentsForUser(userId, consideredStatuses, ExamSessionStatus.SCHEDULED, referenceTime)
                .stream()
                .filter(assignment -> assignment.getSession() != null)
                .sorted(Comparator.comparing(assignment -> {
                    var scheduled = assignment.getSession().getScheduledDate();
                    return scheduled != null ? scheduled : referenceTime;
                }))
                .limit(limit)
                .map(assignment -> {
                    var session = assignment.getSession();
                    var certification = session.getCertification();
                    OffsetDateTime scheduled = session.getScheduledDate();

                    LocalDateTime sessionDate = toLocalDateTime(scheduled);
                    int daysUntil = 0;
                    if (scheduled != null) {
                        daysUntil = (int) Math.max(0, ChronoUnit.DAYS.between(LocalDate.now(),
                            scheduled.toLocalDate()));
                    }

                    return UpcomingExamSession.builder()
                        .sessionId(session.getId())
                        .certificationName(certification != null ? certification.getTitle() : session.getName())
                        .sessionName(session.getName())
                        .sessionDate(sessionDate)
                        .sessionType(Boolean.TRUE.equals(session.getOnDemand()) ? "ON_DEMAND" : "SCHEDULED")
                        .durationMinutes(session.getDurationMinutes())
                        .onDemand(session.getOnDemand())
                        .enrollmentStatus(assignment.getStatus().name())
                        .daysUntil(daysUntil)
                        .build();
                })
                .collect(Collectors.toList());

            return DashboardUpcomingResponse.builder()
                .examSessions(examSessions)
                .certificationDeadlines(new ArrayList<>()) // Removido - seria necessário implementar sistema de prazos
                .reminders(new ArrayList<>()) // Removido - seria necessário implementar sistema de lembretes
                .build();
                
        } catch (Exception e) {
            log.error("Erro ao obter próximos eventos para usuário {}: {}", userId, e.getMessage());
            throw new RuntimeException("Erro ao carregar próximos eventos", e);
        }
    }

    // ===== MÉTODOS AUXILIARES =====

    private static Double round(Double value, int decimals) {
        if (value == null) {
            return null;
        }
        double scale = Math.pow(10, decimals);
        return Math.round(value * scale) / scale;
    }

    /**
     * Busca o próximo evento real do usuário (próxima sessão de exame)
     */
    private NextEventInfo getNextEvent(String userId) {
        try {
            var consideredStatuses = EnumSet.of(ExamAssignmentStatus.ASSIGNED, ExamAssignmentStatus.IN_PROGRESS);
            OffsetDateTime referenceTime = OffsetDateTime.now(ZoneOffset.UTC);

            return examAssignmentRepository
                .findUpcomingAssignmentsForUser(userId, consideredStatuses, ExamSessionStatus.SCHEDULED, referenceTime)
                .stream()
                .filter(assignment -> assignment.getSession() != null)
                .sorted(Comparator.comparing(assignment -> {
                    var scheduled = assignment.getSession().getScheduledDate();
                    return scheduled != null ? scheduled : referenceTime;
                }))
                .findFirst()
                .map(assignment -> {
                    var session = assignment.getSession();
                    var certification = session.getCertification();
                    OffsetDateTime scheduled = session.getScheduledDate();

                    int daysRemaining = 0;
                    LocalDateTime sessionDate = null;
                    if (scheduled != null) {
                        daysRemaining = (int) Math.max(0, ChronoUnit.DAYS.between(LocalDate.now(),
                            scheduled.toLocalDate()));
                        sessionDate = toLocalDateTime(scheduled);
                    }

                    return NextEventInfo.builder()
                        .type(Boolean.TRUE.equals(session.getOnDemand()) ? "ON_DEMAND_SESSION" : "EXAM_SESSION")
                        .title(certification != null ? certification.getTitle() : session.getName())
                        .dateTime(sessionDate)
                        .daysRemaining(daysRemaining)
                        .build();
                })
                .orElse(null);
        } catch (Exception e) {
            log.warn("Erro ao buscar próximo evento para usuário {}: {}", userId, e.getMessage());
        }
        return null;
    }

    private static LocalDateTime toLocalDateTime(OffsetDateTime value) {
        if (value == null) {
            return null;
        }
        return value.atZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
    }
}
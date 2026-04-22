package com.example.portal.exam.service.impl;

import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.exam.*;
import com.example.portal.exam.dto.ExamSessionRequest;
import com.example.portal.exam.dto.ExamSessionResponse;
import com.example.portal.exam.dto.ExamSessionSummaryResponse;
import com.example.portal.exam.dto.SessionAssignmentRequest;
import com.example.portal.exam.dto.SessionAssignmentResponse;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.exam.repository.ExamSessionRepository;
import com.example.portal.exam.repository.ExamTemplateRepository;
import com.example.portal.exam.service.ExamSessionService;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Implementação do serviço de gestão de sessões de exame
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ExamSessionServiceImpl implements ExamSessionService {

    private final ExamSessionRepository examSessionRepository;
    private final ExamTemplateRepository examTemplateRepository;
    private final ExamAssignmentRepository examAssignmentRepository;
    private final CertificationRepository certificationRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public ExamSessionResponse createSession(ExamSessionRequest request) {
        log.info("Criando nova sessão de exame para certificação: {}", request.getCertificationId());
        
        // Validações
        Certification certification = certificationRepository.findById(request.getCertificationId())
            .orElseThrow(() -> new NotFoundException("Certificação não encontrada: " + request.getCertificationId()));
        
        ExamTemplate template = examTemplateRepository.findById(request.getTemplateId())
            .orElseThrow(() -> new NotFoundException("Template de exame não encontrado: " + request.getTemplateId()));
        
        // Verificar se o template pertence à certificação
        if (!template.getCertification().getId().equals(certification.getId())) {
            throw new BadRequestException("O template não pertence à certificação especificada");
        }
        
        // Validar tipo de sessão
        boolean isOnDemand = Boolean.TRUE.equals(request.getOnDemand());
        
        if (isOnDemand && request.getScheduledDate() != null) {
            throw new BadRequestException("Sessões on-demand não podem ter data agendada");
        }
        
        if (!isOnDemand && request.getScheduledDate() == null) {
            throw new BadRequestException("Sessões agendadas devem ter uma data específica");
        }
        
        // Se tem data agendada, verificar se é no futuro
        if (request.getScheduledDate() != null && request.getScheduledDate().isBefore(OffsetDateTime.now(ZoneOffset.UTC))) {
            throw new BadRequestException("A data agendada deve ser no futuro");
        }
        
        OffsetDateTime scheduledDate = request.getScheduledDate() != null
                ? request.getScheduledDate().withOffsetSameInstant(ZoneOffset.UTC)
                : null;

        // Criar entidade
        ExamSession session = ExamSession.builder()
            .certification(certification)
            .template(template)
            .name(request.getName())
            .description(request.getDescription())
            .scheduledDate(scheduledDate)
            .durationMinutes(request.getDurationMinutes() != null ? request.getDurationMinutes() : template.getDurationMinutes())
            .startWindowMinutes(request.getStartWindowMinutes())
            .onDemand(isOnDemand)
            .status(request.getStatus() != null ? request.getStatus() : ExamSessionStatus.SCHEDULED)
            .maxCapacity(request.getMaxCapacity())
            .build();
        
        ExamSession savedSession = examSessionRepository.save(session);
        log.info("Sessão de exame criada com sucesso: {}", savedSession.getId());
        
        return mapToResponse(savedSession);
    }

    @Override
    @Transactional
    public ExamSessionResponse updateSession(String id, ExamSessionRequest request) {
        log.info("Atualizando sessão de exame: {}", id);
        
        ExamSession session = examSessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Sessão de exame não encontrada: " + id));
        
        // Verificar se a sessão já está em andamento ou concluída
        if (session.getStatus() == ExamSessionStatus.IN_PROGRESS || 
            session.getStatus() == ExamSessionStatus.COMPLETED || 
            session.getStatus() == ExamSessionStatus.CANCELLED) {
            throw new BadRequestException("Não é possível atualizar uma sessão que já está em andamento, concluída ou cancelada");
        }
        
        // Validações
        Certification certification = certificationRepository.findById(request.getCertificationId())
            .orElseThrow(() -> new NotFoundException("Certificação não encontrada: " + request.getCertificationId()));
        
        ExamTemplate template = examTemplateRepository.findById(request.getTemplateId())
            .orElseThrow(() -> new NotFoundException("Template de exame não encontrado: " + request.getTemplateId()));
        
        // Atualizar entidade
        session.setCertification(certification);
        session.setTemplate(template);
        session.setName(request.getName());
        session.setDescription(request.getDescription());
        session.setScheduledDate(request.getScheduledDate() != null
            ? request.getScheduledDate().withOffsetSameInstant(ZoneOffset.UTC)
            : null);
        session.setDurationMinutes(request.getDurationMinutes() != null ? 
                request.getDurationMinutes() : template.getDurationMinutes());
        session.setStartWindowMinutes(request.getStartWindowMinutes());
        
        if (request.getOnDemand() != null) {
            session.setOnDemand(request.getOnDemand());
        }
        
        if (request.getStatus() != null) {
            session.setStatus(request.getStatus());
        }
        
        if (request.getMaxCapacity() != null) {
            session.setMaxCapacity(request.getMaxCapacity());
        }
        
        ExamSession updatedSession = examSessionRepository.save(session);
        log.info("Sessão de exame atualizada com sucesso: {}", updatedSession.getId());
        
        return mapToResponse(updatedSession);
    }

    @Override
    @Transactional(readOnly = true)
    public ExamSessionResponse getSessionById(String id) {
        log.info("Buscando sessão de exame: {}", id);
        
        ExamSession session = examSessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Sessão de exame não encontrada: " + id));
        
        return mapToResponse(session);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ExamSessionSummaryResponse> getSessionsByCertification(String certificationId, int page, int size) {
        log.info("Listando sessões por certificação: {}", certificationId);
        
        Certification certification = certificationRepository.findById(certificationId)
            .orElseThrow(() -> new NotFoundException("Certificação não encontrada: " + certificationId));
        
    Pageable pageable = PageRequest.of(page, size, Sort.by("scheduledDate").descending());
    Page<ExamSession> sessionsPage = examSessionRepository.findByCertificationWithRelations(certification, pageable);
        
        List<ExamSessionSummaryResponse> content = sessionsPage.getContent()
            .stream()
            .map(this::mapToSummaryResponse)
            .collect(Collectors.toList());
        
        return PageResponse.<ExamSessionSummaryResponse>builder()
            .content(content)
            .number(sessionsPage.getNumber())
            .size(sessionsPage.getSize())
            .totalElements(sessionsPage.getTotalElements())
            .totalPages(sessionsPage.getTotalPages())
            .isFirst(sessionsPage.isFirst())
            .isLast(sessionsPage.isLast())
            .build();
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ExamSessionSummaryResponse> getSessionsByStatus(ExamSessionStatus status, int page, int size) {
        log.info("Listando sessões por status: {}", status);
        
    Pageable pageable = PageRequest.of(page, size, Sort.by("scheduledDate").descending());
    Page<ExamSession> sessionsPage = examSessionRepository.findByStatusWithRelations(status, pageable);
        
        List<ExamSessionSummaryResponse> content = sessionsPage.getContent()
            .stream()
            .map(this::mapToSummaryResponse)
            .collect(Collectors.toList());
        
        return PageResponse.<ExamSessionSummaryResponse>builder()
            .content(content)
            .number(sessionsPage.getNumber())
            .size(sessionsPage.getSize())
            .totalElements(sessionsPage.getTotalElements())
            .totalPages(sessionsPage.getTotalPages())
            .isFirst(sessionsPage.isFirst())
            .isLast(sessionsPage.isLast())
            .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamSessionSummaryResponse> getActiveOnDemandSessions() {
        log.info("Listando sessões on-demand ativas");
        
    List<ExamSession> sessions = examSessionRepository.findByOnDemandTrueAndStatusWithRelations(ExamSessionStatus.SCHEDULED);
        
        return sessions.stream()
            .map(this::mapToSummaryResponse)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamSessionSummaryResponse> getActiveOnDemandSessionsByCertification(String certificationId) {
        log.info("Listando sessões on-demand ativas por certificação: {}", certificationId);
        
        Certification certification = certificationRepository.findById(certificationId)
            .orElseThrow(() -> new NotFoundException("Certificação não encontrada: " + certificationId));
        
        List<ExamSession> sessions = examSessionRepository
            .findByCertificationAndOnDemandTrueAndStatusWithRelations(certification, ExamSessionStatus.SCHEDULED);
        
        return sessions.stream()
            .map(this::mapToSummaryResponse)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamSessionSummaryResponse> getFutureSessions() {
        log.info("Listando sessões futuras");
        
        // Usa método com fetch join para carregar Certification de forma eager
        List<ExamSession> sessions = examSessionRepository
            .findFutureSessionsWithRelations(OffsetDateTime.now(ZoneOffset.UTC), ExamSessionStatus.SCHEDULED);
        
        return sessions.stream()
            .map(this::mapToSummaryResponse)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void cancelSession(String id, String reason) {
        log.info("Cancelando sessão de exame: {}", id);
        
        ExamSession session = examSessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Sessão de exame não encontrada: " + id));
        
        // Verificar se a sessão pode ser cancelada (apenas SCHEDULED)
        if (session.getStatus() != ExamSessionStatus.SCHEDULED) {
            throw new BadRequestException("Apenas sessões agendadas podem ser canceladas. Status atual: " + session.getStatus());
        }
        
        // Atualizar status da sessão
        session.setStatus(ExamSessionStatus.CANCELLED);
        final String cancellationReason = (reason != null && !reason.isBlank())
                ? reason
                : "Cancelado pelo administrador";
        session.setCancellationReason(cancellationReason);

        examSessionRepository.save(session);

        // Reverte atribuições vinculadas para permitir novo agendamento
        List<ExamAssignment> assignments = examAssignmentRepository.findBySession(session);
        List<ExamAssignment> assignmentsToUpdate = new ArrayList<>();

        for (ExamAssignment assignment : assignments) {
            if (assignment.getStatus() == ExamAssignmentStatus.ASSIGNED
                    || assignment.getStatus() == ExamAssignmentStatus.IN_PROGRESS) {
                assignment.setStatus(ExamAssignmentStatus.PAYMENT_CONFIRMED);
                assignment.setSession(null);

                String existingNotes = assignment.getNotes();
                StringBuilder notesBuilder = new StringBuilder();
                if (existingNotes != null && !existingNotes.isBlank()) {
                    notesBuilder.append(existingNotes.trim()).append("\n");
                }
                notesBuilder.append("SESSION_CANCELLED: ")
                    .append(OffsetDateTime.now(ZoneOffset.UTC))
                        .append(" - ")
                        .append(cancellationReason);
                assignment.setNotes(notesBuilder.toString());

                assignmentsToUpdate.add(assignment);
            }
        }

        if (!assignmentsToUpdate.isEmpty()) {
            examAssignmentRepository.saveAll(assignmentsToUpdate);
            log.info("Sessão {} cancelada. {} atribuições revertidas para PAYMENT_CONFIRMED.",
                    id, assignmentsToUpdate.size());
        } else {
            log.info("Sessão {} cancelada sem atribuições ativas vinculadas.", id);
        }

        // TODO: Implementar notificação ao candidato sobre o cancelamento
    }

    @Override
    @Transactional
    public void closeSession(String id) {
        log.info("Fechando sessão de exame: {}", id);
        
        ExamSession session = examSessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Sessão de exame não encontrada: " + id));
        
        // Verificar se a sessão já está concluída ou cancelada
        if (session.getStatus() == ExamSessionStatus.COMPLETED || session.getStatus() == ExamSessionStatus.CANCELLED) {
            throw new BadRequestException("Sessão já está " + 
                    (session.getStatus() == ExamSessionStatus.COMPLETED ? "concluída" : "cancelada"));
        }
        
        // Atualizar status
        session.setStatus(ExamSessionStatus.COMPLETED);
        
        examSessionRepository.save(session);
        log.info("Sessão de exame fechada com sucesso: {}", id);
    }

    @Override
    @Transactional
    public SessionAssignmentResponse assignUsersToSession(SessionAssignmentRequest request) {
        log.info("Atribuindo usuários à sessão: {}", request.getSessionId());
        
        ExamSession session = examSessionRepository.findById(request.getSessionId())
            .orElseThrow(() -> new NotFoundException("Sessão de exame não encontrada: " + request.getSessionId()));
        
        // Verificar se a sessão está ativa
        if (session.getStatus() != ExamSessionStatus.SCHEDULED) {
            throw new BadRequestException("Não é possível atribuir usuários a uma sessão que não está agendada");
        }
        
        // Verificar capacidade da sessão
        long currentAssignments = examAssignmentRepository.countBySession(session);
        int maxCapacity = session.getMaxCapacity() != null ? session.getMaxCapacity() : Integer.MAX_VALUE;
        
        if (currentAssignments + request.getUserIds().size() > maxCapacity) {
            throw new BadRequestException("A sessão não tem capacidade suficiente para todos os usuários");
        }
        
        // Processar atribuições
        List<String> errors = new ArrayList<>();
        int success = 0;
        
        for (String userId : request.getUserIds()) {
            try {
                User user = userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException("Usuário não encontrado: " + userId));
                
                // Verificar se o usuário já está atribuído a esta sessão
                boolean alreadyAssigned = examAssignmentRepository.existsByUserAndSession(user, session);
                
                if (alreadyAssigned) {
                    errors.add("Usuário já atribuído à sessão: " + userId);
                    continue;
                }
                
                // Criar atribuição
                ExamAssignment assignment = ExamAssignment.builder()
                    .user(user)
                    .examSession(session)
                    .status(ExamAssignmentStatus.ASSIGNED)
                    .notes(request.getNotes())
                    .build();
                
                examAssignmentRepository.save(assignment);
                success++;
                
            } catch (Exception e) {
                log.error("Erro ao atribuir usuário {} à sessão {}: {}", userId, request.getSessionId(), e.getMessage());
                errors.add("Erro ao atribuir usuário " + userId + ": " + e.getMessage());
            }
        }
        
        log.info("Concluída atribuição de usuários à sessão: {} - Sucesso: {}, Falhas: {}", 
                request.getSessionId(), success, errors.size());
        
        return SessionAssignmentResponse.builder()
            .totalUsers(request.getUserIds().size())
            .successfulAssignments(success)
            .failedAssignments(request.getUserIds().size() - success)
            .errors(errors)
            .build();
    }

    @Override
    @Transactional
    public void updateExpiredSessions() {
        log.info("Verificando sessões expiradas e em progresso");
        
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        
        // 1. Buscar sessões SCHEDULED cuja janela de início expirou (scheduledDate + startWindowMinutes < now)
        List<ExamSession> scheduledSessions = examSessionRepository
            .findSessionsToUpdate(now, ExamSessionStatus.SCHEDULED);
        
        int expired = 0;
        for (ExamSession session : scheduledSessions) {
            // Calcular o fim da janela de início
            OffsetDateTime windowEnd = session.getScheduledDate()
                .plusMinutes(session.getStartWindowMinutes() != null ? session.getStartWindowMinutes() : 30);
            
            if (now.isAfter(windowEnd)) {
                // Candidato não iniciou no prazo - marcar como EXPIRED
                session.setStatus(ExamSessionStatus.EXPIRED);
                session.setCancellationReason("Sessão expirada - candidato não iniciou o exame dentro do prazo");
                examSessionRepository.save(session);
                handleExpiredAssignments(session, false);
                expired++;
                log.info("Sessão {} marcada como EXPIRED - janela de início expirou", session.getId());
            }
        }
        
        // 2. Buscar sessões IN_PROGRESS que já passaram do tempo máximo (scheduledDate + durationMinutes + startWindowMinutes < now)
        List<ExamSession> inProgressSessions = examSessionRepository
            .findByStatus(ExamSessionStatus.IN_PROGRESS);
        
        int completed = 0;
        for (ExamSession session : inProgressSessions) {
            // Calcular o tempo máximo da sessão
            OffsetDateTime maxEndTime = session.getScheduledDate()
                .plusMinutes(session.getStartWindowMinutes() != null ? session.getStartWindowMinutes() : 30)
                .plusMinutes(session.getDurationMinutes() != null ? session.getDurationMinutes() : 120);
            
            if (now.isAfter(maxEndTime)) {
                // Sessão passou do tempo máximo - verificar se deve ser concluída
                // Nota: A sessão só será marcada como COMPLETED quando o attempt for submetido
                // Este código garante que sessões antigas não fiquem presas em IN_PROGRESS indefinidamente
                session.setStatus(ExamSessionStatus.EXPIRED);
                session.setCancellationReason("Sessão expirada - tempo máximo de duração ultrapassado");
                examSessionRepository.save(session);
                handleExpiredAssignments(session, true);
                completed++;
                log.info("Sessão {} marcada como EXPIRED - tempo máximo ultrapassado", session.getId());
            }
        }
        
        log.info("Processamento de expiração concluído: {} sessões SCHEDULED→EXPIRED, {} sessões IN_PROGRESS→EXPIRED", 
                 expired, completed);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<LocalDate, Long> getExamStatsByDateBetween(LocalDate startDate, LocalDate endDate) {
        log.info("Obtendo estatísticas de exames entre {} e {}", startDate, endDate);
        return examSessionRepository.countExamsByDateBetween(startDate, endDate);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> getExamStatsByCertification() {
        log.info("Obtendo estatísticas de exames por certificação");
        return examSessionRepository.countExamsByCertification();
    }
    
    /**
     * Mapeia entidade ExamSession para DTO ExamSessionResponse
     */
    private ExamSessionResponse mapToResponse(ExamSession session) {
        // Contar inscrições e exames concluídos
        long currentRegistrations = examAssignmentRepository.countBySession(session);
        long completedExams = examAssignmentRepository.countBySessionAndStatus(session, ExamAssignmentStatus.COMPLETED);
        
        return ExamSessionResponse.builder()
            .id(session.getId())
            .certificationId(session.getCertification().getId())
            .certificationCode(session.getCertification().getCode())
            .certificationTitle(session.getCertification().getTitle())
            .templateId(session.getTemplate().getId())
            .templateName(session.getTemplate().getName())
            .name(session.getName())
            .description(session.getDescription())
            .scheduledDate(session.getScheduledDate())
            .durationMinutes(session.getDurationMinutes())
            .startWindowMinutes(session.getStartWindowMinutes())
            .onDemand(session.getOnDemand())
            .status(session.getStatus())
            .maxCapacity(session.getMaxCapacity())
            .currentRegistrations(currentRegistrations)
            .completedExams(completedExams)
            .build();
    }
    
    /**
     * Mapeia entidade ExamSession para DTO ExamSessionSummaryResponse
     */
    private ExamSessionSummaryResponse mapToSummaryResponse(ExamSession session) {
        // Contar inscrições
        long currentRegistrations = examAssignmentRepository.countBySession(session);

        Certification certification = session.getCertification();
        String certificationTitle = certification != null ? certification.getTitle() : "";

        return ExamSessionSummaryResponse.builder()
            .id(session.getId())
            .certificationTitle(certificationTitle)
            .name(session.getName())
            .scheduledDate(session.getScheduledDate())
            .durationMinutes(session.getDurationMinutes())
            .onDemand(session.getOnDemand())
            .status(session.getStatus())
            .currentRegistrations(currentRegistrations)
            .maxCapacity(session.getMaxCapacity())
            .build();
    }

    private void handleExpiredAssignments(ExamSession session, boolean sessionStarted) {
        List<ExamAssignment> relatedAssignments = examAssignmentRepository.findBySession(session);
        if (relatedAssignments.isEmpty()) {
            return;
        }

        List<ExamAssignment> updates = new ArrayList<>();
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);

        for (ExamAssignment assignment : relatedAssignments) {
            if (!sessionStarted && assignment.getStatus() == ExamAssignmentStatus.ASSIGNED) {
                assignment.setStatus(ExamAssignmentStatus.PAYMENT_CONFIRMED);
                assignment.setSession(null);
                String notes = assignment.getNotes() != null ? assignment.getNotes() + "\n" : "";
                assignment.setNotes(notes + "AUTO_EXPIRED: Sessão " + session.getId() + " expirou em " + now + ".");
                updates.add(assignment);
            } else if (sessionStarted && assignment.getStatus() == ExamAssignmentStatus.IN_PROGRESS) {
                assignment.setStatus(ExamAssignmentStatus.EXPIRED);
                String notes = assignment.getNotes() != null ? assignment.getNotes() + "\n" : "";
                assignment.setNotes(notes + "AUTO_EXPIRED: Sessão " + session.getId() + " ultrapassou o tempo máximo em " + now + ".");
                updates.add(assignment);
            }
        }

        if (!updates.isEmpty()) {
            examAssignmentRepository.saveAll(updates);
        }
    }

    @Override
    public Map<String, Object> getSessionsOverview() {
        log.info("Obtendo overview das sessões");
        
        Map<String, Object> overview = new HashMap<>();
        
        // Contadores básicos usando count
        List<ExamSession> allSessions = examSessionRepository.findAll();
        overview.put("totalSessions", allSessions.size());
        
        long inProgressSessions = allSessions.stream()
            .filter(s -> s.getStatus() == ExamSessionStatus.IN_PROGRESS)
            .count();
        overview.put("inProgressSessions", inProgressSessions);
        
        long scheduledSessions = allSessions.stream()
            .filter(s -> s.getStatus() == ExamSessionStatus.SCHEDULED)
            .count();
        overview.put("scheduledSessions", scheduledSessions);
        
        long completedSessions = allSessions.stream()
            .filter(s -> s.getStatus() == ExamSessionStatus.COMPLETED)
            .count();
        overview.put("completedSessions", completedSessions);
        
        long cancelledSessions = allSessions.stream()
            .filter(s -> s.getStatus() == ExamSessionStatus.CANCELLED)
            .count();
        overview.put("cancelledSessions", cancelledSessions);
        
        long expiredSessions = allSessions.stream()
            .filter(s -> s.getStatus() == ExamSessionStatus.EXPIRED)
            .count();
        overview.put("expiredSessions", expiredSessions);
        
        // Sessões on-demand ativas (removido - não há mais sessões públicas on-demand)
        overview.put("onDemandSessions", 0L);
        
        // Próximas sessões (próximos 7 dias)
        OffsetDateTime startWeek = OffsetDateTime.now(ZoneOffset.UTC);
        OffsetDateTime endWeek = startWeek.plusDays(7);
        long upcomingSessions = allSessions.stream()
            .filter(s -> s.getScheduledDate() != null && 
                        s.getScheduledDate().isAfter(startWeek) && 
                        s.getScheduledDate().isBefore(endWeek))
            .count();
        overview.put("upcomingSessions", upcomingSessions);
        
        return overview;
    }

    @Override
    public Map<String, Long> getExamStatsByStatus() {
        log.info("Obtendo estatísticas de exames por status");
        
        List<ExamSession> allSessions = examSessionRepository.findAll();
        EnumMap<ExamSessionStatus, Long> aggregate = new EnumMap<>(ExamSessionStatus.class);

        for (ExamSessionStatus status : ExamSessionStatus.values()) {
            aggregate.put(status, 0L);
        }

        for (ExamSession session : allSessions) {
            ExamSessionStatus status = session.getStatus();
            aggregate.computeIfPresent(status, (key, value) -> value + 1);
        }

        Map<String, Long> result = new LinkedHashMap<>();
        for (ExamSessionStatus status : ExamSessionStatus.values()) {
            result.put(status.name(), aggregate.getOrDefault(status, 0L));
        }

        return result;
    }

    @Override
    @Transactional
    public void bulkCancelSessions(List<String> sessionIds, String reason) {
        log.info("Cancelando {} sessões em lote. Motivo: {}", sessionIds.size(), reason);
        
        List<ExamSession> sessions = examSessionRepository.findAllById(sessionIds);
        
        if (sessions.size() != sessionIds.size()) {
            throw new NotFoundException("Uma ou mais sessões não foram encontradas");
        }
        
        for (ExamSession session : sessions) {
            if (session.getStatus() == ExamSessionStatus.COMPLETED || 
                session.getStatus() == ExamSessionStatus.CANCELLED) {
                throw new BadRequestException("Não é possível cancelar sessão com status: " + session.getStatus());
            }
            
            session.setStatus(ExamSessionStatus.CANCELLED);
            session.setCancellationReason(reason);
            // Removido setCancelledAt pois campo não existe na entidade
        }
        
        examSessionRepository.saveAll(sessions);
        log.info("Cancelamento em lote concluído para {} sessões", sessions.size());
    }

    @Override
    @Transactional
    public ExamSessionResponse duplicateSession(String id) {
        log.info("Duplicando sessão: {}", id);
        
        ExamSession originalSession = examSessionRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Sessão não encontrada: " + id));
        
        // Criar nova sessão baseada na original
        ExamSession duplicatedSession = ExamSession.builder()
            .certification(originalSession.getCertification())
            .template(originalSession.getTemplate())
            .name(originalSession.getName() + " (Cópia)")
            .description(originalSession.getDescription())
            .scheduledDate(null) // Nova sessão sem data agendada
            .durationMinutes(originalSession.getDurationMinutes())
            .startWindowMinutes(originalSession.getStartWindowMinutes())
            .onDemand(originalSession.getOnDemand())
            .status(ExamSessionStatus.SCHEDULED)
            .maxCapacity(originalSession.getMaxCapacity())
            .build();
        
        ExamSession savedSession = examSessionRepository.save(duplicatedSession);
        log.info("Sessão duplicada com sucesso: {} -> {}", id, savedSession.getId());
        
        return mapToResponse(savedSession);
    }

    @Override
    public PageResponse<ExamSessionSummaryResponse> getAllSessions(ExamSessionStatus status,
                                                                   String certificationId,
                                                                   String search,
                                                                   int page,
                                                                   int size,
                                                                   String sortBy,
                                                                   String sortDirection) {
        log.info("Buscando sessões com filtros - Status: {}, Certificação: {}, Busca: {}", status, certificationId, search);

        Sort sort = resolveSort(sortBy, sortDirection);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ExamSession> sessionsPage = examSessionRepository.searchSessions(status, certificationId, search, pageable);
        Page<ExamSessionSummaryResponse> summaries = sessionsPage.map(this::mapToSummaryResponse);

        return new PageResponse<>(summaries);
    }

    private Sort resolveSort(String sortBy, String sortDirection) {
        String property = mapSortProperty(sortBy);
        if (property == null || property.isBlank()) {
            property = "scheduledDate";
        }

        Sort.Direction direction = Sort.Direction.fromOptionalString(sortDirection)
            .orElse(Sort.Direction.DESC);

        return Sort.by(direction, property);
    }

    private String mapSortProperty(String sortBy) {
        if (sortBy == null || sortBy.isBlank()) {
            return "scheduledDate";
        }

        return switch (sortBy) {
            case "name", "status", "scheduledDate", "createdAt" -> sortBy;
            case "certification" -> "certification.title";
            default -> null;
        };
    }
}
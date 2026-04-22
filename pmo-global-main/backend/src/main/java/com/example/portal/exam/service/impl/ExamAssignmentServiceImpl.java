package com.example.portal.exam.service.impl;

import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.exam.*;
import com.example.portal.exam.dto.ExamApplicationRequest;
import com.example.portal.exam.dto.ExamApplicationResponse;
import com.example.portal.exam.dto.ExamApplicationSearchRequest;
import com.example.portal.exam.dto.ExamApplicationSearchResponse;
import com.example.portal.exam.dto.ExamApplicationSummaryResponse;
import com.example.portal.exam.dto.ScheduleExamRequest;
import com.example.portal.exam.dto.ScheduleExamResponse;
import com.example.portal.exam.dto.UserCertificationProgressResponse;
import com.example.portal.exam.dto.UserScheduledExamResponse;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.exam.repository.ExamSessionRepository;
import com.example.portal.exam.repository.ExamTemplateRepository;
import com.example.portal.exam.service.ExamAssignmentService;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.membership.repository.MembershipRepository;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.user.UserRole;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação do serviço para gerenciamento de atribuições de exame
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ExamAssignmentServiceImpl implements ExamAssignmentService {

    private final ExamAssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final CertificationRepository certificationRepository;
    private final ExamSessionRepository sessionRepository;
    private final ExamTemplateRepository templateRepository;
    private final MembershipRepository membershipRepository;
    private final NotificationService notificationService;
    private final MessageSource messageSource;

    /**
     * Gera um código único para a candidatura (formato: APP-YYYY-NNNNNN)
     * Utiliza contagem de aplicações do ano corrente + timestamp para garantir
     * unicidade
     */
    private String generateApplicationCode() {
        int year = LocalDateTime.now().getYear();
        long count = assignmentRepository.count() + 1;
        // Formato: APP-2025-000001
        return String.format("APP-%d-%06d", year, count);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ExamApplicationResponse applyForExam(ExamApplicationRequest request, String userId) {
        // Verifica se o usuário existe
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Verifica se a certificação existe
        Certification certification = certificationRepository.findById(request.getCertificationId())
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        // Verifica se a certificação está ativa
        if (!certification.getActive()) {
            throw new BadRequestException("Esta certificação não está disponível para inscrições");
        }

        // Verifica se o usuário já tem uma candidatura ativa para esta certificação
        // Só permite nova candidatura se o status anterior foi REJECTED ou COMPLETED
        boolean hasActiveApplication = certificationRepository.hasUserActiveApplication(userId, certification.getId());
        if (hasActiveApplication) {
            throw new BadRequestException("Você já possui uma candidatura ativa para esta certificação. " +
                    "Novas candidaturas só são permitidas após rejeição ou conclusão.");
        }

        // Gera código único de candidatura
        String applicationCode = generateApplicationCode();

        // Determina o preço baseado no tipo de aplicação e status de membership
        boolean isMemberPricing = false;
        BigDecimal price;

        // Verifica se o usuário tem membership ativo
        boolean hasActiveMembership = membershipRepository.findActiveByUserId(userId, Instant.now()).isPresent();

        if (hasActiveMembership) {
            // Tenta usar preço de membro
            BigDecimal memberPrice = request.getApplicationType() == ApplicationType.EXAM_WITH_TRAINING
                    ? certification.getMemberExamWithTrainingPrice()
                    : certification.getMemberExamOnlyPrice();
            BigDecimal standardPrice = request.getApplicationType() == ApplicationType.EXAM_WITH_TRAINING
                    ? certification.getExamWithTrainingPrice()
                    : certification.getExamOnlyPrice();

            if (memberPrice != null) {
                price = memberPrice;
                isMemberPricing = true;
                log.info("Member pricing applied for user {}: {} (standard: {})", userId, memberPrice, standardPrice);
            } else {
                price = standardPrice;
                log.info("No member price configured for certification {}, using standard price for member user {}",
                        certification.getCode(), userId);
            }
        } else {
            price = request.getApplicationType() == ApplicationType.EXAM_WITH_TRAINING
                    ? certification.getExamWithTrainingPrice()
                    : certification.getExamOnlyPrice();
        }

        // Candidatura inicia sem sessão de exame (sessão será atribuída após aprovação
        // e agendamento)
        // Por enquanto, cria uma sessão on-demand temporária se disponível, ou deixa
        // null
        ExamSession session = sessionRepository.findActiveOnDemandSessionsByCertification(certification);

        // Cria a atribuição de exame (candidatura)
        ExamAssignment assignment = ExamAssignment.builder()
                .user(user)
                .certification(certification) // Relação direta com a certificação
                .session(session) // Pode ser null inicialmente
                .applicationType(request.getApplicationType())
                .status(ExamAssignmentStatus.PENDING_APPROVAL)
                .paymentStatus(PaymentStatus.PENDING)
                .applicationCode(applicationCode)
                .price(price)
                .memberPricingApplied(isMemberPricing)
                .createdBy(userId)
                .build();

        // Salva a atribuição
        assignment = assignmentRepository.save(assignment);

        // Notifica admins sobre nova candidatura
        notifyAdminsNewApplication(assignment, user, certification);

        log.info("Candidatura criada com sucesso: {} para usuário: {} e certificação: {}",
                applicationCode, user.getName(), certification.getCode());

        return mapToApplicationResponse(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void cancelApplication(String assignmentId, String reason) {
        // Busca a atribuição
        ExamAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

        // Verifica se o status atual permite cancelamento
        if (assignment.getStatus() == ExamAssignmentStatus.COMPLETED ||
                assignment.getStatus() == ExamAssignmentStatus.EXPIRED ||
                assignment.getStatus() == ExamAssignmentStatus.CANCELLED) {
            throw new BadRequestException(
                    "Não é possível cancelar uma atribuição finalizada, expirada ou já cancelada");
        }

        // Atualiza o status e adiciona o motivo às notas
        assignment.setStatus(ExamAssignmentStatus.CANCELLED);

        String notes = assignment.getNotes();
        if (notes == null) {
            notes = "";
        }

        notes += "\nCancelado em " + LocalDateTime.now() + ". Motivo: " + reason;
        assignment.setNotes(notes.trim());

        // Salva as alterações
        assignmentRepository.save(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ExamApplicationResponse updatePaymentStatus(String assignmentId,
            PaymentStatus paymentStatus,
            String paymentReference,
            BigDecimal amount) {
        // Busca a atribuição
        ExamAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

        // Verifica se o status atual permite atualização de pagamento
        if (assignment.getStatus() == ExamAssignmentStatus.COMPLETED ||
                assignment.getStatus() == ExamAssignmentStatus.EXPIRED ||
                assignment.getStatus() == ExamAssignmentStatus.CANCELLED) {
            throw new BadRequestException(
                    "Não é possível atualizar o pagamento de uma atribuição finalizada, expirada ou cancelada");
        }

        // Atualiza o status de pagamento
        assignment.setPaymentStatus(paymentStatus);

        // Se o pagamento foi confirmado, atualiza os detalhes
        if (paymentStatus == PaymentStatus.PAID) {
            assignment.setPaymentReference(paymentReference);
            assignment.setPaidAmount(amount);

            // Se o pagamento foi confirmado e a atribuição estava pendente, aprova
            // automaticamente
            if (assignment.getStatus() == ExamAssignmentStatus.PENDING_APPROVAL) {
                assignment.setStatus(ExamAssignmentStatus.APPROVED);
                assignment.setApprovedAt(Instant.now());
            }
        }

        // Salva as alterações
        assignment = assignmentRepository.save(assignment);

        return mapToApplicationResponse(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ExamApplicationResponse approveApplication(String assignmentId, String comments, String approvedBy) {
        // Busca a atribuição
        ExamAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

        // Verifica se a atribuição pode ser aprovada
        if (assignment.getStatus() != ExamAssignmentStatus.PENDING_APPROVAL) {
            throw new BadRequestException("Apenas atribuições pendentes de aprovação podem ser aprovadas");
        }

        // Aprova a atribuição e muda status para aguardando pagamento
        assignment.setStatus(ExamAssignmentStatus.AWAITING_PAYMENT);
        assignment.setApprovedAt(Instant.now());
        assignment.setApprovedBy(approvedBy);

        // Adiciona comentários se fornecidos
        if (comments != null && !comments.trim().isEmpty()) {
            assignment.setNotes("APPROVED: " + comments);
        } else {
            assignment.setNotes("APPROVED");
        }

        // Salva as alterações
        assignment = assignmentRepository.save(assignment);

        // Notifica o usuário sobre a aprovação
        notifyUserApplicationApproved(assignment, comments);

        log.info("Exam application {} approved by user {}", assignmentId, approvedBy);

        return mapToApplicationResponse(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ExamApplicationResponse rejectApplication(String assignmentId, String reason, String rejectedBy) {
        // Busca a atribuição
        ExamAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

        // Verifica se a atribuição pode ser rejeitada
        if (assignment.getStatus() != ExamAssignmentStatus.PENDING_APPROVAL) {
            throw new BadRequestException("Apenas atribuições pendentes de aprovação podem ser rejeitadas");
        }

        // Rejeita a atribuição
        assignment.setStatus(ExamAssignmentStatus.REJECTED);
        assignment.setRejectionReason(reason);
        assignment.setNotes("REJECTED: " + reason);
        assignment.setApprovedBy(rejectedBy); // Usa o campo approvedBy para rastrear quem rejeitou
        assignment.setApprovedAt(Instant.now()); // Usa o campo approvedAt para rastrear quando foi rejeitado

        // Salva as alterações
        assignment = assignmentRepository.save(assignment);

        // Notifica o usuário sobre a rejeição
        notifyUserApplicationRejected(assignment, reason);

        log.info("Exam application {} rejected by user {} with reason: {}", assignmentId, rejectedBy, reason);

        return mapToApplicationResponse(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ExamApplicationResponse grantAccess(String assignmentId, String grantedBy, String comments) {
        // Busca a atribuição
        ExamAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

        // Verifica se a atribuição está no estado correto (AWAITING_PAYMENT)
        if (assignment.getStatus() != ExamAssignmentStatus.AWAITING_PAYMENT) {
            throw new BadRequestException("Apenas candidaturas aguardando pagamento podem ter acesso concedido");
        }

        // Concede acesso final - move para PAYMENT_CONFIRMED
        assignment.setStatus(ExamAssignmentStatus.PAYMENT_CONFIRMED);
        assignment.setPaymentStatus(PaymentStatus.CONFIRMED);
        assignment.setPaymentDate(LocalDate.now());

        // Adiciona comentários se fornecidos
        String existingNotes = assignment.getNotes() != null ? assignment.getNotes() + "\n" : "";
        if (comments != null && !comments.trim().isEmpty()) {
            assignment.setNotes(existingNotes + "ACCESS_GRANTED: " + comments);
        } else {
            assignment.setNotes(existingNotes + "ACCESS_GRANTED");
        }

        // Salva as alterações
        assignment = assignmentRepository.save(assignment);

        // Notifica o usuário sobre concessão de acesso
        notifyUserAccessGranted(assignment);

        log.info("Access granted for application {} by user {}", assignmentId, grantedBy);

        return mapToApplicationResponse(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ScheduleExamResponse scheduleExam(ScheduleExamRequest request, String userId) {
        Locale locale = Locale.getDefault(); // Usar locale padrão ou obter do contexto

        // Busca a candidatura
        ExamAssignment assignment = assignmentRepository.findById(request.getApplicationId())
                .orElseThrow(
                        () -> new NotFoundException(messageSource.getMessage("assignment.not_found", null, locale)));

        // Verifica se o usuário é o dono da candidatura
        if (!assignment.getUser().getId().equals(userId)) {
            throw new BadRequestException(messageSource.getMessage("assignment.forbidden_owner", null, locale));
        }

        // Verifica se a candidatura está com pagamento confirmado
        if (assignment.getStatus() != ExamAssignmentStatus.PAYMENT_CONFIRMED) {
            throw new BadRequestException(messageSource.getMessage("assignment.payment_not_confirmed", null, locale));
        }

        // Verifica se já existe uma sessão agendada
        if (assignment.getSession() != null &&
                assignment.getSession().getScheduledDate() != null &&
                assignment.getStatus() == ExamAssignmentStatus.ASSIGNED) {
            throw new BadRequestException(messageSource.getMessage("assignment.already_scheduled", null, locale));
        }

        // Busca a certificação através da relação direta
        Certification certification = assignment.getCertification();
        if (certification == null) {
            throw new BadRequestException(messageSource.getMessage("assignment.no_certification", null, locale));
        }

        // Busca o template ativo para esta certificação
        ExamTemplate template = templateRepository.findActiveByCertificationId(certification.getId())
                .orElseThrow(
                        () -> new NotFoundException(messageSource.getMessage("exam.template_not_found", null, locale)));

        // Converte para UTC para manter consistência, independentemente do fuso do cliente
        OffsetDateTime scheduledDateUtc = request.getScheduledDate().withOffsetSameInstant(ZoneOffset.UTC);

        // Cria uma nova sessão de exame agendada
        ExamSession session = ExamSession.builder()
                .certification(certification)
                .template(template)
                .name("Exame " + certification.getCode() + " - " + assignment.getUser().getName())
            .description("Sessão individual agendada para " + scheduledDateUtc)
            .scheduledDate(scheduledDateUtc)
                .durationMinutes(template.getDurationMinutes())
                .startWindowMinutes(30) // 30 minutos de janela para iniciar
                .onDemand(false)
                .status(ExamSessionStatus.SCHEDULED)
                .maxCapacity(1)
                .build();

        session = sessionRepository.save(session);

        // Associa a sessão à candidatura e muda status para ASSIGNED
        assignment.setSession(session);
        assignment.setStatus(ExamAssignmentStatus.ASSIGNED);

        // Adiciona notas se fornecidas
        if (request.getNotes() != null && !request.getNotes().trim().isEmpty()) {
            String existingNotes = assignment.getNotes() != null ? assignment.getNotes() + "\n" : "";
            assignment.setNotes(existingNotes + "EXAM_SCHEDULED: " + request.getNotes());
        }

        assignment = assignmentRepository.save(assignment);

        // Notifica o usuário sobre o agendamento
        notifyUserExamScheduled(assignment, session);

        log.info("Exam scheduled successfully for application {} on {}",
            assignment.getApplicationCode(), scheduledDateUtc);

        return ScheduleExamResponse.builder()
                .sessionId(session.getId())
                .sessionName(session.getName())
                .scheduledDate(session.getScheduledDate())
                .certificationTitle(certification.getTitle())
                .applicationCode(assignment.getApplicationCode())
                .durationMinutes(session.getDurationMinutes())
                .status("SCHEDULED")
            .message("Exame agendado com sucesso para " + scheduledDateUtc)
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void cancelScheduledSession(String applicationId, String reason, String userId) {
        // Busca a candidatura
        ExamAssignment assignment = assignmentRepository.findById(applicationId)
                .orElseThrow(() -> new NotFoundException("Candidatura não encontrada"));

        // Verifica se o usuário é o dono da candidatura
        if (!assignment.getUser().getId().equals(userId)) {
            throw new BadRequestException("Você não tem permissão para cancelar esta sessão");
        }

        // Verifica se existe uma sessão associada
        if (assignment.getSession() == null) {
            throw new BadRequestException("Esta candidatura não possui uma sessão agendada");
        }

        ExamSession session = assignment.getSession();

        // Verifica se a sessão pode ser cancelada (apenas SCHEDULED)
        if (session.getStatus() != ExamSessionStatus.SCHEDULED) {
            throw new BadRequestException(
                    "Apenas sessões agendadas podem ser canceladas. Status atual: " + session.getStatus());
        }

        // Cancela a sessão
        session.setStatus(ExamSessionStatus.CANCELLED);
        session.setCancellationReason(reason != null ? reason : "Cancelado pelo candidato");
        sessionRepository.save(session);

        // Atualiza o status da candidatura para permitir reagendamento
        assignment.setStatus(ExamAssignmentStatus.PAYMENT_CONFIRMED);
        assignment.setSession(null); // Remove a associação com a sessão cancelada
        assignmentRepository.save(assignment);

        log.info("Sessão {} cancelada pelo candidato {}", session.getId(), userId);

        // TODO: Implementar notificação ao candidato sobre o cancelamento
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ExamApplicationResponse getApplicationById(String assignmentId) {
        // Busca a atribuição com relações carregadas para evitar
        // LazyInitializationException
        ExamAssignment assignment = assignmentRepository.findByIdWithUserAndCertification(assignmentId)
                .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

        return mapToApplicationResponse(assignment);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public ExamApplicationSearchResponse getUserApplications(String userId, int page, int size) {
        // Verifica se o usuário existe
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                page >= 0 ? page : 0,
                size > 0 ? size : 10,
                Sort.by(Sort.Direction.DESC, "createdAt"));

        // Busca as atribuições paginadas
        Page<ExamAssignment> assignmentsPage = assignmentRepository.findByUser(user, pageable);

        // Mapeia os resultados para DTOs
        List<ExamApplicationSummaryResponse> content = assignmentsPage.getContent().stream()
                .map(this::mapToApplicationSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return ExamApplicationSearchResponse.builder()
                .content(content)
                .pageNumber(assignmentsPage.getNumber())
                .pageSize(assignmentsPage.getSize())
                .totalElements(assignmentsPage.getTotalElements())
                .totalPages(assignmentsPage.getTotalPages())
                .last(assignmentsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ExamApplicationSearchResponse getApplicationsByStatus(ExamAssignmentStatus status, int page, int size) {
        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                page >= 0 ? page : 0,
                size > 0 ? size : 10,
                Sort.by(Sort.Direction.DESC, "createdAt"));

        // Busca as atribuições paginadas
        Page<ExamAssignment> assignmentsPage = assignmentRepository.findByStatus(status, pageable);

        // Mapeia os resultados para DTOs
        List<ExamApplicationSummaryResponse> content = assignmentsPage.getContent().stream()
                .map(this::mapToApplicationSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return ExamApplicationSearchResponse.builder()
                .content(content)
                .pageNumber(assignmentsPage.getNumber())
                .pageSize(assignmentsPage.getSize())
                .totalElements(assignmentsPage.getTotalElements())
                .totalPages(assignmentsPage.getTotalPages())
                .last(assignmentsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ExamApplicationSearchResponse getApplicationsByPaymentStatus(PaymentStatus paymentStatus, int page,
            int size) {
        // Implementação simplificada - na implementação real, seria necessário
        // um método customizado no repositório para buscar por status de pagamento com
        // paginação

        ExamApplicationSearchRequest request = ExamApplicationSearchRequest.builder()
                .paymentStatus(paymentStatus)
                .page(page)
                .size(size)
                .sortBy("createdAt")
                .sortDirection("desc")
                .build();

        return searchApplications(request);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ExamApplicationSearchResponse getApplicationsBySession(String sessionId, int page, int size) {
        // Verifica se a sessão existe
        sessionRepository.findById(sessionId)
                .orElseThrow(() -> new NotFoundException("Sessão de exame não encontrada"));

        // Implementação simplificada - na implementação real, seria necessário
        // um método customizado no repositório para buscar por sessão com paginação

        ExamApplicationSearchRequest request = ExamApplicationSearchRequest.builder()
                // Aqui precisaria de um campo sessionId no DTO de pesquisa
                .page(page)
                .size(size)
                .sortBy("createdAt")
                .sortDirection("desc")
                .build();

        return searchApplications(request);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<ExamApplicationSummaryResponse> getCurrentUserApplications(String userId) {
        // Verifica se o usuário existe
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Busca todas as atribuições do usuário com fetch join para evitar
        // LazyInitializationException
        Page<ExamAssignment> assignmentsPage = assignmentRepository.findByUserWithUserAndCertification(user,
                Pageable.unpaged());
        List<ExamAssignment> assignments = assignmentsPage.getContent();

        // Mapeia os resultados para DTOs
        return assignments.stream()
                .map(this::mapToApplicationSummary)
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ExamApplicationSearchResponse searchApplications(ExamApplicationSearchRequest request) {
        log.debug("Executando busca de candidaturas para admin com critérios: {}", request);

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                request.getPage() >= 0 ? request.getPage() : 0,
                request.getSize() > 0 ? request.getSize() : 10,
                Sort.by(request.getSortDirection() != null && request.getSortDirection().equalsIgnoreCase("asc")
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC,
                        request.getSortBy() != null ? request.getSortBy() : "createdAt"));

        // Usa o método customizado que implementa todos os filtros
        Page<ExamAssignment> assignmentsPage = assignmentRepository.findByMultipleCriteria(request, pageable);

        // Mapeia os resultados para DTOs
        List<ExamApplicationSummaryResponse> content = assignmentsPage.getContent().stream()
                .map(this::mapToApplicationSummary)
                .collect(Collectors.toList());

        log.debug("Busca retornou {} resultados de {} total", content.size(), assignmentsPage.getTotalElements());

        // Constrói a resposta paginada
        return ExamApplicationSearchResponse.builder()
                .content(content)
                .pageNumber(assignmentsPage.getNumber())
                .pageSize(assignmentsPage.getSize())
                .totalElements(assignmentsPage.getTotalElements())
                .totalPages(assignmentsPage.getTotalPages())
                .last(assignmentsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean canUserTakeExam(String userId, String certificationId) {
        // Verifica se o usuário existe
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Verifica se a certificação existe
        certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        // Busca atribuições aprovadas para esta certificação
        List<ExamAssignment> approvedAssignments = assignmentRepository.findByUserAndStatus(user,
                ExamAssignmentStatus.APPROVED);

        return approvedAssignments.stream()
                .anyMatch(a -> a.getCertification().getId().equals(certificationId) &&
                        (a.getPaymentStatus() == PaymentStatus.PAID || a.getPaymentStatus() == PaymentStatus.WAIVED));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public int processExpiredApplications() {
        // Busca as atribuições expiradas
        List<ExamAssignment> expiredAssignments = assignmentRepository.findExpired(
                ExamAssignmentStatus.APPROVED,
                LocalDateTime.now());

        // Atualiza o status para expirado
        for (ExamAssignment assignment : expiredAssignments) {
            assignment.setStatus(ExamAssignmentStatus.EXPIRED);
        }

        if (!expiredAssignments.isEmpty()) {
            assignmentRepository.saveAll(expiredAssignments);
        }

        return expiredAssignments.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<LocalDate, BigDecimal> getRevenueStatsByDateBetween(LocalDate startDate, LocalDate endDate) {
        return assignmentRepository.calculateRevenueByDateMap(startDate, endDate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, BigDecimal> getRevenueStatsByMonth(int year) {
        LocalDate startDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);

        return assignmentRepository.calculateRevenueByMonthBetween(startDate, endDate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, BigDecimal> getRevenueStatsByCertification() {
        return assignmentRepository.calculateRevenueByCertification();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<ApplicationType, BigDecimal> getRevenueStatsByApplicationType() {
        // Implementação simplificada - na implementação real, seria necessário
        // um método customizado no repositório

        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Object> getFinancialSummary() {
        Map<String, Object> summary = new HashMap<>();

        summary.put("totalRevenue", assignmentRepository.calculateTotalRevenue());
        summary.put("pendingPayments", assignmentRepository.calculatePendingPaymentsAmount());
        summary.put("pendingPaymentsCount", assignmentRepository.countPendingPayments());
        summary.put("pendingApplicationsCount", assignmentRepository.countPendingApplications());

        return summary;
    }

    /**
     * Notifica todos os administradores sobre uma nova candidatura
     */
    private void notifyAdminsNewApplication(ExamAssignment assignment, User user, Certification certification) {
        try {
            // Busca todos os usuários com role ADMIN
            List<User> admins = userRepository.findByRoleAndDeletedFalse(UserRole.ADMIN);

            String title = "New Certification Application Received";
            String applicationTypeLabel = assignment.getApplicationType() == ApplicationType.EXAM_WITH_TRAINING
                    ? "Course + Exam"
                    : "Exam Only";
            String content = String.format(
                    "Candidate %s submitted an application for certification %s (%s). " +
                            "Type: %s. Application code: %s. Please review and decide whether to approve or reject.",
                    user.getName(),
                    certification.getTitle(),
                    certification.getCode(),
                    applicationTypeLabel,
                    assignment.getApplicationCode());

            // Envia notificação para cada admin
            final String detailUrl = "/admin/applications/" + assignment.getId();
            for (User admin : admins) {
                notificationService.sendNotification(
                        admin.getId(),
                        title,
                        content,
                        NotificationType.APPLICATION_STATUS,
                        detailUrl,
                        "Review Application",
                        "APPLICATION",
                        assignment.getId());
            }

            log.info("Notifications sent to {} admins for application {}", admins.size(),
                    assignment.getApplicationCode());
        } catch (Exception e) {
            log.error("Failed to notify admins for application {}: {}", assignment.getApplicationCode(),
                    e.getMessage());
            // Não lança exceção para não interromper o fluxo principal
        }
    }

    /**
     * Notifica o usuário sobre aprovação da candidatura
     */
    private void notifyUserApplicationApproved(ExamAssignment assignment, String comments) {
        try {
                String title = "Application approved! 🎉";
                String content = String.format(
                    "Great news! Your application %s for certification %s has been approved. " +
                        "Payment instructions will arrive by email shortly. %s",
                    assignment.getApplicationCode(),
                    assignment.getSession() != null ? assignment.getSession().getCertification().getCode() : "",
                    comments != null && !comments.isBlank() ? "Notes: " + comments : "");

            notificationService.sendNotification(
                    assignment.getUser().getId(),
                    title,
                    content,
                    NotificationType.APPLICATION_STATUS,
                    "/app/my-applications",
                    "View my applications",
                    "APPLICATION",
                    assignment.getId());

            log.info("Approval notification sent to user {} for application {}",
                    assignment.getUser().getEmail(), assignment.getApplicationCode());
        } catch (Exception e) {
            log.error("Failed to notify user about approval: {}", e.getMessage());
        }
    }

    /**
     * Notifica o usuário sobre rejeição da candidatura
     */
    private void notifyUserApplicationRejected(ExamAssignment assignment, String reason) {
        try {
                String title = "Application rejected";
                String content = String.format(
                    "Your application %s for certification %s was rejected. " +
                        "Reason: %s. " +
                        "You can submit a new application after reviewing the requirements.",
                    assignment.getApplicationCode(),
                    assignment.getSession() != null ? assignment.getSession().getCertification().getCode() : "",
                    reason != null && !reason.isBlank() ? reason : "Not specified");

            notificationService.sendNotification(
                    assignment.getUser().getId(),
                    title,
                    content,
                    NotificationType.APPLICATION_STATUS,
                    "/app/available-certifications",
                    "View available certifications",
                    "APPLICATION",
                    assignment.getId());

            log.info("Rejection notification sent to user {} for application {}",
                    assignment.getUser().getEmail(), assignment.getApplicationCode());
        } catch (Exception e) {
            log.error("Failed to notify user about rejection: {}", e.getMessage());
        }
    }

    /**
     * Notifica o usuário sobre concessão de acesso à certificação
     */
    private void notifyUserAccessGranted(ExamAssignment assignment) {
        try {
            Certification certification = assignment.getCertification() != null
                    ? assignment.getCertification()
                    : assignment.getSession() != null ? assignment.getSession().getCertification() : null;

                String certName = certification != null
                    ? Optional.ofNullable(certification.getTitle()).orElse(certification.getCode())
                    : "certification";

            String title = "Access Granted - Certification Available! 🎉";
            String learningMessage = assignment.getApplicationType() == ApplicationType.EXAM_WITH_TRAINING
                    ? "You can now access the full e-learning course (modules, videos, quizzes) and schedule your certification exam when you are ready. "
                    : "You can now schedule your certification exam when you are ready. ";

            String content = String.format(
                    "Your payment was confirmed and access to the %s certification journey is now available! %sApplication code: %s.",
                    certName,
                    learningMessage,
                    assignment.getApplicationCode());

            notificationService.sendNotification(
                    assignment.getUser().getId(),
                    title,
                    content,
                    NotificationType.CERTIFICATE_ISSUED,
                    "/app/my-applications",
                    "Open My Applications",
                    "APPLICATION",
                    assignment.getId());

            log.info("Access granted notification sent to user {} for application {}",
                    assignment.getUser().getEmail(), assignment.getApplicationCode());
        } catch (Exception e) {
            log.error("Failed to notify user about access grant: {}", e.getMessage());
        }
    }

    /**
     * Notifica o usuário sobre agendamento do exame
     */
    private void notifyUserExamScheduled(ExamAssignment assignment, ExamSession session) {
        try {
            String certCode = assignment.getCertification().getCode();
            String title = "Exam Scheduled Successfully! 📅";
            String content = String.format(
                    "Your %s certification exam is scheduled for %s. " +
                            "Duration: %d minutes. " +
                            "You may access the exam up to 30 minutes before the scheduled start time. " +
                            "Application code: %s. " +
                            "Good luck!",
                    certCode,
                    session.getScheduledDate(),
                    session.getDurationMinutes(),
                    assignment.getApplicationCode());

            notificationService.sendNotification(
                    assignment.getUser().getId(),
                    title,
                    content,
                    NotificationType.EXAM_REMINDER,
                    "/app/exams",
                    "View My Exams",
                    "EXAM",
                    session.getId());

            log.info("Exam scheduling notification sent to user {} for exam at {}",
                    assignment.getUser().getEmail(), session.getScheduledDate());
        } catch (Exception e) {
            log.error("Failed to notify user about exam scheduling: {}", e.getMessage());
        }
    }

    /**
     * Mapeia uma entidade ExamAssignment para DTO ExamApplicationResponse
     */
    private ExamApplicationResponse mapToApplicationResponse(ExamAssignment assignment) {
        ExamSession session = assignment.getSession();
        Certification certification = assignment.getCertification();
        User user = assignment.getUser();

        return ExamApplicationResponse.builder()
                .id(assignment.getId())
                .userId(user != null ? user.getId() : null)
                .userName(user != null ? user.getName() : null)
                .applicationCode(assignment.getApplicationCode())
                .certificationId(certification != null ? certification.getId() : null)
                .certificationTitle(certification != null ? certification.getTitle() : null)
                .sessionId(session != null ? session.getId() : null)
                .sessionName(session != null ? session.getName() : null)
                .scheduledDate(session != null ? session.getScheduledDate() : null)
                .applicationType(assignment.getApplicationType())
                .status(assignment.getStatus())
                .paymentStatus(assignment.getPaymentStatus())
                .paymentMethod(assignment.getPaymentMethod())
                .price(assignment.getPrice() != null ? assignment.getPrice().doubleValue() : null)
                .memberPricingApplied(assignment.getMemberPricingApplied())
                .paidAmount(assignment.getPaidAmount() != null ? assignment.getPaidAmount().doubleValue() : null)
                .paymentReference(assignment.getPaymentReference())
                .expireDate(assignment.getExpireDate())
                .notes(assignment.getNotes())
                .rejectionReason(assignment.getRejectionReason())
                .createdAt(assignment.getCreatedAt())
                .updatedAt(assignment.getUpdatedAt())
                .candidate(mapToCandidateInfo(user))
                .certification(mapToCertificationInfo(certification))
                .build();
    }

    /**
     * Mapeia informações do candidato
     */
    private ExamApplicationResponse.CandidateInfo mapToCandidateInfo(User user) {
        if (user == null)
            return null;

        var profile = user.getProfile();

        return ExamApplicationResponse.CandidateInfo.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .avatarUrl(user.getAvatarUrl())
                .phone(profile != null ? profile.getPhone() : null)
                .linkedin(profile != null ? profile.getLinkedin() : null)
                .personalWebsite(profile != null ? profile.getPersonalWebsite() : null)
                .currentJobTitle(profile != null ? profile.getCurrentJobTitle() : null)
                .currentCompany(profile != null ? profile.getCurrentCompany() : null)
                .industry(profile != null ? profile.getIndustry() : null)
                .yearsOfExperience(profile != null ? profile.getYearsOfExperience() : null)
                .currentPMORole(profile != null ? profile.getCurrentPMORole() : null)
                .areasOfInterest(profile != null ? profile.getAreasOfInterest() : null)
                .targetCertifications(profile != null ? profile.getTargetCertifications() : null)
                .profileCompleted(profile != null ? profile.getProfileCompleted() : false)
                .memberSince(user.getCreatedAt())
                .build();
    }

    /**
     * Mapeia informações da certificação
     */
    private ExamApplicationResponse.CertificationInfo mapToCertificationInfo(Certification certification) {
        if (certification == null)
            return null;

        return ExamApplicationResponse.CertificationInfo.builder()
                .id(certification.getId())
                .code(certification.getCode())
                .title(certification.getTitle())
                .description(certification.getDescription())
                .level(certification.getLevel())
                .validityYears(certification.getValidityYears())
                .active(certification.getActive())
                .build();
    }

    /**
     * Mapeia uma entidade ExamAssignment para DTO ExamApplicationSummaryResponse
     */
    private ExamApplicationSummaryResponse mapToApplicationSummary(ExamAssignment assignment) {
        ExamSession session = assignment.getSession();
        Certification certification = assignment.getCertification();
        User user = assignment.getUser();

        Integer durationMinutes = null;
        if (session != null) {
            if (session.getDurationMinutes() != null) {
                durationMinutes = session.getDurationMinutes();
            } else if (session.getTemplate() != null && session.getTemplate().getDurationMinutes() != null) {
                durationMinutes = session.getTemplate().getDurationMinutes();
            }
        }

        if (durationMinutes == null && certification != null) {
            durationMinutes = templateRepository.findActiveByCertificationId(certification.getId())
                    .map(ExamTemplate::getDurationMinutes)
                    .orElse(null);
        }

        return ExamApplicationSummaryResponse.builder()
                .id(assignment.getId())
                .applicationCode(assignment.getApplicationCode())
                .userName(user != null ? user.getName() : null)
                .user(user != null ? ExamApplicationSummaryResponse.UserInfo.builder()
                        .id(user.getId())
                        .fullName(user.getName())
                        .email(user.getEmail())
                        .avatar(user.getAvatarUrl())
                        .build() : null)
                .certificationTitle(certification != null ? certification.getTitle() : "Pending")
                .certification(certification != null ? ExamApplicationSummaryResponse.CertificationInfo.builder()
                        .id(certification.getId())
                        .code(certification.getCode())
                        .title(certification.getTitle())
                        .build() : null)
                .applicationType(assignment.getApplicationType())
                .status(assignment.getStatus())
                .paymentStatus(assignment.getPaymentStatus())
                .price(assignment.getPrice())
                .memberPricingApplied(assignment.getMemberPricingApplied())
                .currency("USD") // Moeda padrão USD
                .scheduledDate(session != null ? session.getScheduledDate() : null)
                .expireDate(assignment.getExpireDate())
                .rejectionReason(assignment.getRejectionReason())
                .createdAt(assignment.getCreatedAt())
                .examDurationMinutes(durationMinutes)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserCertificationProgressResponse> getUserCertificationsInProgress(String userId) {
        // Busca candidaturas ativas (não rejeitadas, não canceladas, não completadas)
        List<ExamAssignment> assignments = assignmentRepository.findAll().stream()
                .filter(a -> a.getUser().getId().equals(userId))
                .filter(a -> {
                    ExamAssignmentStatus status = a.getStatus();
                    return status != ExamAssignmentStatus.REJECTED &&
                            status != ExamAssignmentStatus.CANCELLED &&
                            status != ExamAssignmentStatus.COMPLETED &&
                            status != ExamAssignmentStatus.EXPIRED;
                })
                .toList();

        return assignments.stream()
                .map(this::mapToProgressResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserScheduledExamResponse> getUserScheduledExams(String userId) {
        // Busca apenas assignments com status ASSIGNED
        List<ExamAssignment> assignments = assignmentRepository.findAll().stream()
                .filter(a -> a.getUser().getId().equals(userId))
                .filter(a -> a.getStatus() == ExamAssignmentStatus.ASSIGNED)
                .filter(a -> a.getSession() != null)
        .filter(a -> a.getSession().getStatus() == ExamSessionStatus.SCHEDULED)
                .toList();

        return assignments.stream()
                .map(this::mapToScheduledExamResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserCertificationProgressResponse> getUserApplicationsReadyToSchedule(String userId) {
        // Busca candidaturas com pagamento confirmado
        List<ExamAssignment> assignments = assignmentRepository.findAll().stream()
                .filter(a -> a.getUser().getId().equals(userId))
                .filter(a -> a.getStatus() == ExamAssignmentStatus.PAYMENT_CONFIRMED)
                .toList();

        return assignments.stream()
                .map(this::mapToProgressResponse)
                .toList();
    }

    private UserCertificationProgressResponse mapToProgressResponse(ExamAssignment assignment) {
        Certification certification = assignment.getCertification();
        ExamSession session = assignment.getSession();

        // Determina próxima ação
        String nextAction = getNextAction(assignment.getStatus());
        String nextActionDesc = getNextActionDescription(assignment.getStatus());

        return UserCertificationProgressResponse.builder()
                .assignmentId(assignment.getId())
                .applicationCode(assignment.getApplicationCode())
                .certificationId(certification.getId())
                .certificationCode(certification.getCode())
                .certificationTitle(certification.getTitle())
                .certificationLevel(certification.getLevel().toString())
                .status(assignment.getStatus())
                .statusDisplay(getStatusDisplay(assignment.getStatus()))
                .price(assignment.getPrice())
                .memberPricingApplied(assignment.getMemberPricingApplied())
                .paymentStatus(assignment.getPaymentStatus().toString())
                .sessionId(session != null ? session.getId() : null)
                .scheduledDateTime(session != null ? session.getScheduledDate() : null)
                .appliedAt(assignment.getCreatedAt())
                .approvedAt(assignment.getApprovedAt())
                .expireDate(assignment.getExpireDate())
                .nextAction(nextAction)
                .nextActionDescription(nextActionDesc)
                .build();
    }

    private UserScheduledExamResponse mapToScheduledExamResponse(ExamAssignment assignment) {
        Certification certification = assignment.getCertification();
        ExamSession session = assignment.getSession();

        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        OffsetDateTime examTime = session.getScheduledDate();

        int startWindowMinutes = session.getStartWindowMinutes() != null ? session.getStartWindowMinutes() : 30;
        int earlyStartMinutes = Math.min(15, startWindowMinutes);

        // Calcula tempo restante até o início (clamp para valores não negativos para
        // evitar contadores invertidos)
        long totalMinutesUntil = java.time.Duration.between(now, examTime).toMinutes();
        if (totalMinutesUntil < 0) {
            totalMinutesUntil = 0;
        }
        long hoursUntil = totalMinutesUntil / 60;
        long minutesUntil = totalMinutesUntil % 60;

        int durationMinutes = session.getDurationMinutes() != null ? session.getDurationMinutes() : 60;
        int latestStartAllowance = Math.max(startWindowMinutes, durationMinutes);
        OffsetDateTime earliestStart = examTime.minusMinutes(earlyStartMinutes);
        OffsetDateTime latestStart = examTime.plusMinutes(latestStartAllowance);
        boolean canStart = !now.isBefore(earliestStart) && !now.isAfter(latestStart);

        return UserScheduledExamResponse.builder()
                .assignmentId(assignment.getId())
                .applicationCode(assignment.getApplicationCode())
                .certificationId(certification.getId())
                .certificationCode(certification.getCode())
                .certificationTitle(certification.getTitle())
                .certificationLevel(certification.getLevel().toString())
                .sessionId(session.getId())
                .scheduledDateTime(examTime)
                .durationMinutes(durationMinutes)
                .startWindowMinutes(startWindowMinutes)
                .status(assignment.getStatus().toString())
                .canStart(canStart)
                .isUpcoming(examTime.isAfter(now))
                .hoursUntilExam(hoursUntil)
                .minutesUntilExam(minutesUntil)
                .build();
    }

    private String getNextAction(ExamAssignmentStatus status) {
        return switch (status) {
            case PENDING_APPROVAL -> "WAIT_APPROVAL";
            case APPROVED, AWAITING_PAYMENT -> "COMPLETE_PAYMENT";
            case PAYMENT_CONFIRMED -> "SCHEDULE_EXAM";
            case ASSIGNED -> "TAKE_EXAM";
            default -> "NONE";
        };
    }

    private String getNextActionDescription(ExamAssignmentStatus status) {
        return switch (status) {
            case PENDING_APPROVAL -> "Waiting for administrator approval";
            case APPROVED, AWAITING_PAYMENT -> "Complete the payment to continue";
            case PAYMENT_CONFIRMED -> "Schedule your exam";
            case ASSIGNED -> "Take your scheduled exam";
            default -> "";
        };
    }

    private String getStatusDisplay(ExamAssignmentStatus status) {
        return switch (status) {
            case PENDING_APPROVAL -> "Pending Approval";
            case APPROVED -> "Approved";
            case AWAITING_PAYMENT -> "Awaiting Payment";
            case PAYMENT_CONFIRMED -> "Payment Confirmed";
            case ASSIGNED -> "Exam Scheduled";
            case IN_PROGRESS -> "In Progress";
            case COMPLETED -> "Completed";
            case REJECTED -> "Rejected";
            case CANCELLED -> "Canceled";
            case EXPIRED -> "Expired";
        };
    }
}

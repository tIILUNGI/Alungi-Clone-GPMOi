package com.example.portal.exam.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.portal.certificate.dto.CertificateDetailResponse;
import com.example.portal.certificate.service.CertificateService;
import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.exam.Attempt;
import com.example.portal.exam.AttemptQuestion;
import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import com.example.portal.exam.ExamAssignment;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.ExamSession;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.ExamTemplate;
import com.example.portal.exam.PaymentStatus;
import com.example.portal.exam.dto.AttemptDetailResponse;
import com.example.portal.exam.dto.AttemptOptionDto;
import com.example.portal.exam.dto.AttemptQuestionDto;
import com.example.portal.exam.dto.AttemptResultResponse;
import com.example.portal.exam.dto.AttemptSearchRequest;
import com.example.portal.exam.dto.AttemptSearchResponse;
import com.example.portal.exam.dto.AttemptSummaryResponse;
import com.example.portal.exam.dto.DomainScoreDto;
import com.example.portal.exam.dto.QuestionAnswerRequest;
import com.example.portal.exam.dto.SimulationStatsResponse;
import com.example.portal.exam.dto.StartAttemptRequest;
import com.example.portal.exam.dto.StartAttemptResponse;
import com.example.portal.exam.dto.SubmitAttemptRequest;
import com.example.portal.exam.repository.AttemptRepository;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.exam.repository.ExamSessionRepository;
import com.example.portal.exam.service.AttemptService;
import com.example.portal.exam.service.ExamTemplateService;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.ForbiddenException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.question.Question;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionOption;
import com.example.portal.question.repository.QuestionRepository;
import com.example.portal.security.TokenService;
import com.example.portal.exam.telemetry.AttemptTelemetryService;
import com.example.portal.exam.telemetry.AttemptTelemetrySeverity;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementação do serviço para gestão de tentativas de exame
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AttemptServiceImpl implements AttemptService {

    private final AttemptRepository attemptRepository;
    private final UserRepository userRepository;
    private final CertificationRepository certificationRepository;
    private final QuestionRepository questionRepository;
    private final ExamAssignmentRepository assignmentRepository;
    private final ExamSessionRepository sessionRepository;
    private final ExamTemplateService examTemplateService;
    private final CertificateService certificateService;
    private final NotificationService notificationService;
    private final TokenService tokenService;
    private final ObjectMapper objectMapper;
    private final AttemptTelemetryService attemptTelemetryService;

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public StartAttemptResponse startAttempt(StartAttemptRequest request, String userId) {
    Objects.requireNonNull(request, "StartAttemptRequest must not be null");
    Objects.requireNonNull(userId, "userId must not be null");

    String certificationId = Objects.requireNonNull(request.getCertificationId(),
        "Certification ID must not be null");
    String assignmentId = request.getAssignmentId();

    User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

    Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        // Busca o template ativo para essa certificação (usado adiante em todas as
        // verificações)
        ExamTemplate template = examTemplateService.getActiveTemplateForCertification(certification.getId());

        // Determina o tipo de tentativa (oficial ou simulação)
        AttemptType attemptType;
    ExamAssignment assignment = null;
    ExamSession activeSession = null;

        if (assignmentId != null) {
            // Se tem assignment, é um exame oficial
            assignment = assignmentRepository.findById(assignmentId)
                    .orElseThrow(() -> new NotFoundException("Atribuição de exame não encontrada"));

            // Verifica se a atribuição pertence ao usuário
            if (!assignment.getUser().getId().equals(userId)) {
                throw new ForbiddenException("Esta atribuição de exame não pertence ao usuário");
            }

            // Verifica se a atribuição está no status adequado
            if (assignment.getStatus() != ExamAssignmentStatus.ASSIGNED) {
                throw new BadRequestException("A atribuição de exame não possui sessão agendada ativa");
            }

            // Verifica se a atribuição está dentro da validade
            if (assignment.getExpireDate() != null && assignment.getExpireDate().isBefore(LocalDateTime.now())) {
                throw new BadRequestException("A atribuição de exame expirou");
            }

            // Verifica se o pagamento foi aprovado (se aplicável)
            if (assignment.getPaymentStatus() != PaymentStatus.CONFIRMED
                    && assignment.getPaymentStatus() != PaymentStatus.NOT_REQUIRED) {
                throw new BadRequestException("O pagamento não foi confirmado");
            }

            // Verifica se existe sessão agendada e se está no horário permitido
            activeSession = assignment.getSession();
            if (activeSession == null) {
                throw new BadRequestException("Não há sessão de exame agendada para esta atribuição");
            }

            if (activeSession.getTemplate() != null) {
                template = activeSession.getTemplate();
            }

                OffsetDateTime nowTime = OffsetDateTime.now(ZoneOffset.UTC);
                OffsetDateTime sessionStart = activeSession.getScheduledDate();
            int sessionDuration = activeSession.getDurationMinutes() != null ? activeSession.getDurationMinutes()
                    : template.getDurationMinutes();
            int startWindowMinutes = activeSession.getStartWindowMinutes() != null ? activeSession.getStartWindowMinutes() : 30;
            int earlyStartMinutes = Math.min(15, startWindowMinutes);
            int latestStartAllowance = Math.max(startWindowMinutes, sessionDuration);
                OffsetDateTime earliestStart = sessionStart.minusMinutes(earlyStartMinutes);
                OffsetDateTime latestStart = sessionStart.plusMinutes(latestStartAllowance);

            // Permite iniciar dentro da janela configurada
            if (nowTime.isBefore(earliestStart) || nowTime.isAfter(latestStart)) {
                throw new BadRequestException("O exame não está disponível para início neste momento");
            }

            attemptType = AttemptType.OFFICIAL;
        } else {
            // Se não tem assignment, é uma simulação
            attemptType = AttemptType.SIMULATION;
        }

        // Configura duração e número de questões
        int durationMinutes = request.getDurationMinutes() != null ? request.getDurationMinutes()
                : template.getDurationMinutes();

        int questionCount = request.getCount() != null ? request.getCount() : template.getTotalQuestions();

        // Se for simulação, limita o número de questões ao máximo do template
        if (attemptType == AttemptType.SIMULATION && questionCount > template.getTotalQuestions()) {
            questionCount = template.getTotalQuestions();
        }

        // Verifica disponibilidade de questões para simulação
        if (attemptType == AttemptType.SIMULATION) {
            long availableQuestions = questionRepository.countByCertificationAndActiveTrue(certification);

            if (availableQuestions < questionCount) {
                throw new BadRequestException(
                        String.format("Número insuficiente de questões disponíveis. " +
                                "Solicitado: %d, Disponível: %d. " +
                                "Por favor, escolha um número menor de questões ou contacte o administrador.",
                                questionCount, availableQuestions));
            }

            // Verifica se há pelo menos 80% das questões solicitadas
            if (availableQuestions < questionCount * 0.8) {
                log.warn("Número de questões próximo ao limite. Disponível: {}, Solicitado: {}",
                        availableQuestions, questionCount);
            }
        }

        // Verifica se o usuário tem alguma tentativa em andamento para essa
        // certificação
        List<Attempt> existingAttempts = attemptRepository.findByUserAndCertificationAndStatus(
                user, certification, AttemptStatus.IN_PROGRESS);

        if (!existingAttempts.isEmpty()) {
            Attempt inProgressAttempt = existingAttempts.get(0);
            String message = String.format(
                    "Você já possui uma tentativa em andamento para esta certificação. " +
                            "ID da tentativa: %s. Use o endpoint de cancelamento se desejar iniciar uma nova tentativa.",
                    inProgressAttempt.getId());
            throw new BadRequestException(message);
        }

        // Se for oficial, verifica o número máximo de tentativas
    if (attemptType == AttemptType.OFFICIAL) {
        long attemptCount;
        if (assignment != null) {
        attemptCount = attemptRepository.countByAssignmentAndAttemptType(assignment, AttemptType.OFFICIAL);
        } else {
        attemptCount = attemptRepository.countByUserAndCertificationAndAttemptType(
            user, certification, AttemptType.OFFICIAL);
        }

        Integer maxAttempts = template.getMaxAttempts();
        if (maxAttempts != null && attemptCount >= maxAttempts) {
        String certificationLabel = certification.getName() != null
            ? certification.getName()
            : certification.getId();
        throw new BadRequestException(String.format(
            "Você esgotou as %d tentativas disponíveis para o exame da certificação %s. "
                + "Inicie um novo processo de candidatura para tentar novamente.",
            maxAttempts,
            certificationLabel));
        }
        }

        // Seleciona as questões para a tentativa
        List<Question> selectedQuestions = selectQuestionsForAttempt(certification, template, questionCount);

        if (selectedQuestions.isEmpty()) {
            throw new BadRequestException("Não foi possível selecionar questões suficientes para a tentativa");
        }

        if (selectedQuestions.size() < questionCount) {
            log.warn("Número insuficiente de questões disponíveis. Solicitado: {}, Disponível: {}",
                    questionCount, selectedQuestions.size());
        }

        // Cria a tentativa
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiryTime = now.plusMinutes(durationMinutes);

        Attempt attempt = Attempt.builder()
                .user(user)
                .certification(certification)
                .assignment(assignment)
                .examSession(activeSession)
                .attemptType(attemptType)
                .status(AttemptStatus.IN_PROGRESS)
                .startTime(now)
                .durationMinutes(durationMinutes)
                .expiryTime(expiryTime)
                .questionCount(questionCount)
                .timeLimit(durationMinutes)
                .randomizeQuestions(template.getRandomizeQuestions())
                .randomizeOptions(template.getRandomizeOptions())
                .allowReview(template.getAllowReview())
                .allowFlagging(template.getAllowFlagging())
                .questions(new ArrayList<>())
                .build();

    Objects.requireNonNull(attempt, "Attempt must not be null before persistence");
    attempt = attemptRepository.save(attempt);

        // Cria as questões da tentativa
        List<AttemptQuestion> attemptQuestions = createAttemptQuestions(attempt, selectedQuestions, template);
        attempt.setQuestions(attemptQuestions);

        // Salva a tentativa com as questões
    attempt = attemptRepository.save(attempt);

        // Se for exame oficial, atualiza o status e vincula tentativa
        if (attemptType == AttemptType.OFFICIAL && assignment != null && assignment.getSession() != null) {
            activeSession = assignment.getSession();
            if (activeSession.getStatus() == ExamSessionStatus.SCHEDULED
                    || activeSession.getStatus() == ExamSessionStatus.IN_PROGRESS) {
                activeSession.setStatus(ExamSessionStatus.IN_PROGRESS);
                sessionRepository.save(activeSession);
                assignment.setStatus(ExamAssignmentStatus.IN_PROGRESS);
                assignmentRepository.save(assignment);
                log.info("Sessão {} mudou para IN_PROGRESS - candidato iniciou o exame", activeSession.getId());
            }
        }

        // Gera token para o timer
        String timerToken = tokenService.generateTimerToken(attempt.getId(), expiryTime);

        // Retorna DTO com dados da tentativa iniciada
        publishTelemetry(
            attempt,
            AttemptTelemetrySeverity.INFO,
            "attempt.started",
            String.format("Candidate %s started the attempt", user.getEmail()));
        return buildStartAttemptResponse(attempt, timerToken);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void saveQuestionAnswer(String attemptId, QuestionAnswerRequest request, String userId) {
        // Busca o Attempt com as questões já carregadas (fetch join)
        Attempt attempt = attemptRepository.findByIdWithQuestions(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        // Verifica se a tentativa está em andamento ou expirada (permite submissão de
        // tentativas expiradas)
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS && attempt.getStatus() != AttemptStatus.EXPIRED) {
            throw new BadRequestException("Esta tentativa não pode receber respostas. Status: " + attempt.getStatus());
        }

        // Busca a questão da tentativa
        AttemptQuestion attemptQuestion = attempt.getQuestions().stream()
                .filter(q -> q.getId().equals(request.getAttemptQuestionId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Questão não encontrada nesta tentativa"));

        // Atualiza as opções selecionadas
        if (request.getSelectedOptionIds() != null) {
            // Limpa as opções selecionadas anteriormente
            attemptQuestion.getSelectedOptions().clear();

            // Adiciona as novas opções selecionadas
            if (!request.getSelectedOptionIds().isEmpty()) {
                Set<QuestionOption> options = new HashSet<>();

                for (String optionId : request.getSelectedOptionIds()) {
                    QuestionOption option = attemptQuestion.getQuestion().getOptions().stream()
                            .filter(o -> o.getId().equals(optionId))
                            .findFirst()
                            .orElseThrow(() -> new BadRequestException("Opção inválida: " + optionId));

                    options.add(option);
                }

                attemptQuestion.getSelectedOptions().addAll(options);
                attemptQuestion.setAnswered(true);
            } else {
                attemptQuestion.setAnswered(false);
            }
        }

        // Atualiza a flag
        if (request.getFlagged() != null) {
            attemptQuestion.setFlagged(request.getFlagged());
        }

        // Atualiza o tempo gasto
        if (request.getTimeSpent() != null) {
            attemptQuestion.setTimeSpent(request.getTimeSpent());
        }

        // Salva as alterações
        attemptRepository.save(attempt);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public AttemptResultResponse submitAttempt(SubmitAttemptRequest request, String userId) {
        // Busca o Attempt com as questões já carregadas (fetch join)
        Attempt attempt = attemptRepository.findByIdWithQuestions(request.getAttemptId())
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Segunda query: carrega as opções das questões (evita
        // MultipleBagFetchException)
        attemptRepository.findAttemptQuestionOptions(request.getAttemptId());

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        // Verifica se a tentativa pode ser submetida (em andamento ou expirada)
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS && attempt.getStatus() != AttemptStatus.EXPIRED) {
            throw new BadRequestException(
                    "Esta tentativa não pode ser submetida. Status atual: " + attempt.getStatus());
        }

        // Processa as respostas
        for (QuestionAnswerRequest answerRequest : request.getAnswers()) {
            saveQuestionAnswer(attempt.getId(), answerRequest, userId);
        }

        // Marca a tentativa como enviada
        attempt.setStatus(AttemptStatus.SUBMITTED);
        attempt.setEndTime(LocalDateTime.now());

        publishTelemetry(
            attempt,
            AttemptTelemetrySeverity.NOTICE,
            "attempt.submitted",
            String.format("Attempt submitted by candidate %s", attempt.getUser().getEmail()));

        // Avalia as respostas e calcula a pontuação
        return gradeAttempt(attempt);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void expireAttempt(String attemptId, String userId) {
        Objects.requireNonNull(attemptId, "attemptId must not be null");
        Objects.requireNonNull(userId, "userId must not be null");

        Attempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        // Verifica se a tentativa está em andamento
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS) {
            throw new BadRequestException("Esta tentativa não está em andamento e não pode ser expirada");
        }

        // Marca como expirada
        attempt.setStatus(AttemptStatus.EXPIRED);
        attempt.setEndTime(LocalDateTime.now());
        attemptRepository.save(attempt);

        log.info("Tentativa {} marcada como expirada pelo usuário no frontend", attemptId);

        publishTelemetry(
            attempt,
            AttemptTelemetrySeverity.WARNING,
            "attempt.expired.client",
            "Attempt marked as expired by candidate");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void cancelAttempt(String attemptId, String userId) {
        Objects.requireNonNull(attemptId, "attemptId must not be null");
        Objects.requireNonNull(userId, "userId must not be null");

        Attempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        // Verifica se a tentativa está em andamento
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS) {
            throw new BadRequestException("Esta tentativa não está em andamento");
        }

        // Cancela a tentativa
        attempt.setStatus(AttemptStatus.ABANDONED);
        attempt.setEndTime(LocalDateTime.now());
        attemptRepository.save(attempt);

        publishTelemetry(
            attempt,
            AttemptTelemetrySeverity.INFO,
            "attempt.cancelled",
            "Attempt cancelled by candidate");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AttemptSummaryResponse getAttempt(String attemptId, String userId) {
        Objects.requireNonNull(attemptId, "attemptId must not be null");
        Objects.requireNonNull(userId, "userId must not be null");

        // Buscar com relações carregadas para evitar LazyInitializationException
        Attempt attempt = attemptRepository.findByIdWithRelations(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        return mapToAttemptSummary(attempt);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public AttemptDetailResponse getAttemptDetail(String attemptId, String userId) {
        Objects.requireNonNull(attemptId, "attemptId must not be null");
        Objects.requireNonNull(userId, "userId must not be null");

        // Buscar tentativa com questões carregadas (primeira query)
        Attempt attempt = attemptRepository.findByIdWithQuestions(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Segunda query: carrega as opções das questões (evita
        // MultipleBagFetchException)
        attemptRepository.findAttemptQuestionOptions(attemptId);

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        // Não é necessário verificar status aqui - pode ser visualizado em qualquer
        // estado
        // (IN_PROGRESS para continuar, GRADED/EXPIRED para ver na página de resultado)

        // Mapeia as questões com opções
        // Hibernate irá carregar as opções de cada questão com queries separadas
        // (dentro da transação)
        List<AttemptDetailResponse.AttemptQuestionResponse> questionResponses = attempt.getQuestions().stream()
                .sorted(Comparator.comparing(AttemptQuestion::getDisplayOrder,
                        Comparator.nullsLast(Integer::compareTo)))
                .map(aq -> {
                    List<QuestionOption> optionEntities = resolveOrderedOptions(aq);
                    List<AttemptDetailResponse.QuestionOptionResponse> optionResponses = optionEntities.stream()
                            .map(opt -> AttemptDetailResponse.QuestionOptionResponse.builder()
                                    .id(opt.getId())
                                    .text(opt.getText())
                                    .build())
                            .collect(Collectors.toList());

                    List<String> selectedOptionIds = List.of();
                    if (aq.getSelectedOptions() != null && !aq.getSelectedOptions().isEmpty()) {
                        selectedOptionIds = aq.getSelectedOptions().stream()
                                .map(QuestionOption::getId)
                                .collect(Collectors.toList());
                    }

                    return AttemptDetailResponse.AttemptQuestionResponse.builder()
                            .id(aq.getId())
                            .questionId(aq.getQuestion().getId())
                            .content(aq.getQuestion().getContent())
                            .domain(aq.getQuestion().getDomain())
                            .type(aq.getQuestion().getType().name())
                            .options(optionResponses)
                            .selectedOptionIds(selectedOptionIds)
                            .flagged(aq.getFlagged() != null ? aq.getFlagged() : false)
                            .build();
                })
                .collect(Collectors.toList());

        return AttemptDetailResponse.builder()
                .attemptId(attempt.getId())
                .certificationId(attempt.getCertification().getId())
                .certificationTitle(attempt.getCertification().getTitle())
                .attemptType(attempt.getAttemptType())
                .status(attempt.getStatus())
                .startTime(toUtcOffset(attempt.getStartTime()))
                .endTime(toUtcOffset(attempt.getEndTime()))
                .expiryTime(toUtcOffset(attempt.getExpiryTime()))
                .questionCount(attempt.getQuestionCount())
                .timeLimit(attempt.getTimeLimit())
                .score(attempt.getScore())
                .passingScore(attempt.getPassingScore())
                .passed(attempt.isPassed())
                .allowReview(attempt.getAllowReview())
                .allowFlagging(attempt.getAllowFlagging())
                .randomizeQuestions(attempt.getRandomizeQuestions())
                .randomizeOptions(attempt.getRandomizeOptions())
                .questions(questionResponses)
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public AttemptResultResponse getAttemptResult(String attemptId, String userId) {
        // Busca o Attempt com as questões já carregadas (fetch join)
        Attempt attempt = attemptRepository.findByIdWithQuestions(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Verifica se a tentativa pertence ao usuário
        if (!attempt.getUser().getId().equals(userId)) {
            throw new ForbiddenException("Esta tentativa não pertence ao usuário");
        }

        // Verifica se a tentativa está finalizada
        if (attempt.getStatus() != AttemptStatus.GRADED) {
            throw new BadRequestException("Esta tentativa ainda não foi avaliada");
        }

        // Não retornar dados do certificado na resposta do resultado
        // O candidato encontrará o certificado na área de certificados
        return buildAttemptResultResponse(attempt, null);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public AttemptSearchResponse searchAttempts(AttemptSearchRequest request) {
        // Configuração de ordenação
        Sort sort = Sort.by(
                request.getSortDirection() != null && request.getSortDirection().equalsIgnoreCase("asc")
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "startTime");

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                request.getPage() >= 0 ? request.getPage() : 0,
                request.getSize() > 0 ? request.getSize() : 10,
                sort);

        // Executa a busca personalizada através do repositório
        Page<Attempt> attemptsPage = attemptRepository.searchAttempts(
                request.getUserId(),
                request.getCertificationId(),
                request.getStatus(),
                request.getAttemptType(),
                request.getPassed(),
                pageable);

        // Mapeia os resultados para DTOs
        List<AttemptSummaryResponse> content = attemptsPage.getContent().stream()
                .map(this::mapToAttemptSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return AttemptSearchResponse.builder()
                .content(content)
                .pageNumber(attemptsPage.getNumber())
                .pageSize(attemptsPage.getSize())
                .totalElements(attemptsPage.getTotalElements())
                .totalPages(attemptsPage.getTotalPages())
                .last(attemptsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AttemptSearchResponse getUserAttempts(String userId, int page, int size) {
        Objects.requireNonNull(userId, "userId must not be null");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                page >= 0 ? page : 0,
                size > 0 ? size : 10,
                Sort.by(Sort.Direction.DESC, "startTime"));

        // Busca as tentativas do usuário com relações carregadas para evitar
        // LazyInitializationException
        Page<Attempt> attemptsPage = attemptRepository.findByUserWithRelations(user, pageable);

        // Mapeia os resultados para DTOs
        List<AttemptSummaryResponse> content = attemptsPage.getContent().stream()
                .map(this::mapToAttemptSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return AttemptSearchResponse.builder()
                .content(content)
                .pageNumber(attemptsPage.getNumber())
                .pageSize(attemptsPage.getSize())
                .totalElements(attemptsPage.getTotalElements())
                .totalPages(attemptsPage.getTotalPages())
                .last(attemptsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AttemptSearchResponse getUserSimulations(String userId, int page, int size) {
        Objects.requireNonNull(userId, "userId must not be null");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                page >= 0 ? page : 0,
                size > 0 ? size : 10,
                Sort.by(Sort.Direction.DESC, "startTime"));

        // Busca apenas tentativas de simulação do usuário
        Page<Attempt> attemptsPage = attemptRepository.findByUserAndAttemptTypeWithRelations(
                user, AttemptType.SIMULATION, pageable);

        // Mapeia os resultados para DTOs
        List<AttemptSummaryResponse> content = attemptsPage.getContent().stream()
                .map(this::mapToAttemptSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return AttemptSearchResponse.builder()
                .content(content)
                .pageNumber(attemptsPage.getNumber())
                .pageSize(attemptsPage.getSize())
                .totalElements(attemptsPage.getTotalElements())
                .totalPages(attemptsPage.getTotalPages())
                .last(attemptsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SimulationStatsResponse getSimulationStats(String userId) {
        Objects.requireNonNull(userId, "userId must not be null");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Busca todas as tentativas de simulação AVALIADAS do usuário
        List<Attempt> completedSimulations = attemptRepository.findByUserAndAttemptType(user, AttemptType.SIMULATION)
                .stream()
                .filter(a -> a.getStatus() == AttemptStatus.GRADED && a.getScore() != null)
                .collect(Collectors.toList());

        if (completedSimulations.isEmpty()) {
            return SimulationStatsResponse.builder()
                    .totalAttempts(0)
                    .averageScore(0.0)
                    .totalPassed(0)
                    .totalFailed(0)
                    .build();
        }

        // Calcula estatísticas
        int totalAttempts = completedSimulations.size();
        double averageScore = completedSimulations.stream()
                .mapToDouble(Attempt::getScore)
                .average()
                .orElse(0.0);
        int totalPassed = (int) completedSimulations.stream()
                .filter(Attempt::isPassed)
                .count();
        int totalFailed = totalAttempts - totalPassed;

        return SimulationStatsResponse.builder()
                .totalAttempts(totalAttempts)
                .averageScore(Math.round(averageScore * 10.0) / 10.0) // Arredonda para 1 casa decimal
                .totalPassed(totalPassed)
                .totalFailed(totalFailed)
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AttemptSearchResponse getUserOfficialAttempts(String userId, int page, int size) {
        Objects.requireNonNull(userId, "userId must not be null");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                page >= 0 ? page : 0,
                size > 0 ? size : 10,
                Sort.by(Sort.Direction.DESC, "startTime"));

        // Busca apenas tentativas oficiais do usuário
        Page<Attempt> attemptsPage = attemptRepository.findByUserAndAttemptTypeWithRelations(
                user, AttemptType.OFFICIAL, pageable);

        // Mapeia os resultados para DTOs
        List<AttemptSummaryResponse> content = attemptsPage.getContent().stream()
                .map(this::mapToAttemptSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return AttemptSearchResponse.builder()
                .content(content)
                .pageNumber(attemptsPage.getNumber())
                .pageSize(attemptsPage.getSize())
                .totalElements(attemptsPage.getTotalElements())
                .totalPages(attemptsPage.getTotalPages())
                .last(attemptsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AttemptSearchResponse getUserAttemptsByCertification(String userId, String certificationId, int page,
            int size) {
    Objects.requireNonNull(userId, "userId must not be null");
    Objects.requireNonNull(certificationId, "certificationId must not be null");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

    Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        // Configuração de paginação
        Pageable pageable = PageRequest.of(
                page >= 0 ? page : 0,
                size > 0 ? size : 10,
                Sort.by(Sort.Direction.DESC, "startTime"));

        // Busca as tentativas do usuário para a certificação
        Page<Attempt> attemptsPage = attemptRepository.findByUserAndCertification(user, certification, pageable);

        // Mapeia os resultados para DTOs
        List<AttemptSummaryResponse> content = attemptsPage.getContent().stream()
                .map(this::mapToAttemptSummary)
                .collect(Collectors.toList());

        // Constrói a resposta paginada
        return AttemptSearchResponse.builder()
                .content(content)
                .pageNumber(attemptsPage.getNumber())
                .pageSize(attemptsPage.getSize())
                .totalElements(attemptsPage.getTotalElements())
                .totalPages(attemptsPage.getTotalPages())
                .last(attemptsPage.isLast())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hasUserPassedCertification(String userId, String certificationId) {
    Objects.requireNonNull(userId, "userId must not be null");
    Objects.requireNonNull(certificationId, "certificationId must not be null");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

    Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        // Busca tentativas aprovadas
        List<Attempt> passedAttempts = attemptRepository.findPassedAttempts(user, certification);

        return !passedAttempts.isEmpty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public int processExpiredAttempts() {
        // Busca tentativas IN_PROGRESS que já expiraram pelo tempo (com questões
        // carregadas) - Primeira query
        List<Attempt> expiredInProgress = attemptRepository.findExpiredAttemptsWithQuestions(
                AttemptStatus.IN_PROGRESS,
                LocalDateTime.now());

        // Carrega as opções das questões para tentativas expiradas IN_PROGRESS -
        // Segunda query
        if (!expiredInProgress.isEmpty()) {
            attemptRepository.findExpiredAttemptsQuestionOptions(
                    AttemptStatus.IN_PROGRESS,
                    LocalDateTime.now());
        }

        // Busca tentativas já marcadas como EXPIRED (marcadas pelo frontend) (com
        // questões carregadas) - Primeira query
        List<Attempt> expiredByFrontend = attemptRepository.findByStatusWithQuestions(AttemptStatus.EXPIRED);

        // Carrega as opções das questões para tentativas EXPIRED - Segunda query
        if (!expiredByFrontend.isEmpty()) {
            attemptRepository.findByStatusQuestionOptions(AttemptStatus.EXPIRED);
        }

        // Combina as duas listas
        List<Attempt> allExpiredAttempts = new java.util.ArrayList<>();
        allExpiredAttempts.addAll(expiredInProgress);
        allExpiredAttempts.addAll(expiredByFrontend);

        int count = 0;
        for (Attempt attempt : allExpiredAttempts) {
            try {
                // Marca como submetida
                attempt.setStatus(AttemptStatus.SUBMITTED);
                if (attempt.getEndTime() == null) {
                    attempt.setEndTime(LocalDateTime.now());
                }

                publishTelemetry(
                    attempt,
                        AttemptTelemetrySeverity.WARNING,
                        "attempt.expired.auto",
                        "Attempt automatically submitted after expiration");

                // Avalia automaticamente a tentativa
                gradeAttempt(attempt);
                count++;

                log.info("Tentativa {} automaticamente submetida e avaliada por expiração de tempo",
                        attempt.getId());
            } catch (Exception e) {
                // Se houver erro na avaliação, mantém como expirada
                attempt.setStatus(AttemptStatus.EXPIRED);
                if (attempt.getEndTime() == null) {
                    attempt.setEndTime(LocalDateTime.now());
                }
                publishTelemetry(
                    attempt,
                        AttemptTelemetrySeverity.ALERT,
                        "attempt.expired.ungraded",
                        "Attempt expired but grading failed");
                log.error("Erro ao avaliar tentativa expirada {}: {}", attempt.getId(), e.getMessage());
            }
        }

        if (!allExpiredAttempts.isEmpty()) {
            attemptRepository.saveAll(allExpiredAttempts);
        }

        return count;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<LocalDate, Map<String, Long>> getAttemptStatsByDateRange(LocalDate startDate, LocalDate endDate) {
        // Implementação detalhada dependeria de métodos específicos no repositório
        // Esta é uma implementação simplificada
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Map<String, Object>> getPassRatesByCertification() {
        // Implementação detalhada dependeria de métodos específicos no repositório
        // Esta é uma implementação simplificada
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Map<String, Object>> getPassRatesByDomain() {
        // Implementação detalhada dependeria de métodos específicos no repositório
        // Esta é uma implementação simplificada
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Double> calculateAverageTimePerDomain(String certificationId, int lastDays) {
        // Implementação detalhada dependeria de métodos específicos no repositório
        // Esta é uma implementação simplificada
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public AttemptResultResponse gradeAttemptManually(String attemptId) {
        // Busca o Attempt com as questões já carregadas (fetch join) - Primeira query
        Attempt attempt = attemptRepository.findByIdWithQuestions(attemptId)
                .orElseThrow(() -> new NotFoundException("Tentativa não encontrada"));

        // Segunda query: carrega as opções das questões (evita
        // MultipleBagFetchException)
        attemptRepository.findAttemptQuestionOptions(attemptId);

        // Verifica se a tentativa está enviada
        if (attempt.getStatus() != AttemptStatus.SUBMITTED && attempt.getStatus() != AttemptStatus.EXPIRED) {
            throw new BadRequestException("Esta tentativa não está pronta para avaliação");
        }

        return gradeAttempt(attempt);
    }

    /**
     * Seleciona questões para uma tentativa com base nas regras do template
     */
    private List<Question> selectQuestionsForAttempt(Certification certification,
            ExamTemplate template,
            int questionCount) {
        Map<String, Integer> domainCounts = calculateDomainDistribution(template, questionCount);
        Map<QuestionDifficulty, Integer> difficultyCounts = calculateDifficultyDistribution(template, questionCount);

        Map<String, Integer> remainingDomain = new HashMap<>(domainCounts);
        Map<QuestionDifficulty, Integer> remainingDifficulty = new EnumMap<>(QuestionDifficulty.class);
        if (difficultyCounts != null && !difficultyCounts.isEmpty()) {
            difficultyCounts
                    .forEach((difficulty, value) -> remainingDifficulty.put(difficulty, value != null ? value : 0));
        }

        List<Question> selectedQuestions = new ArrayList<>();
        Set<String> selectedIds = new HashSet<>();

        if (!domainCounts.isEmpty() && !remainingDifficulty.isEmpty()) {
            Map<DomainDifficultyKey, Integer> plan = distributeDomainAndDifficulty(domainCounts, difficultyCounts);
            for (Map.Entry<DomainDifficultyKey, Integer> entry : plan.entrySet()) {
                if (selectedQuestions.size() >= questionCount) {
                    break;
                }
                int slots = Math.min(entry.getValue(), questionCount - selectedQuestions.size());
                if (slots <= 0) {
                    continue;
                }
                DomainDifficultyKey key = entry.getKey();
                List<Question> pool = questionRepository.findRandomActiveQuestionsByCertificationAndDomainAndDifficulty(
                        certification.getId(), key.domain(), key.difficulty(), PageRequest.of(0, slots));
                addQuestions(pool, selectedQuestions, selectedIds, questionCount, remainingDomain, remainingDifficulty);
            }
        }

        if (!remainingDomain.isEmpty() && selectedQuestions.size() < questionCount) {
            for (Map.Entry<String, Integer> entry : new ArrayList<>(remainingDomain.entrySet())) {
                if (selectedQuestions.size() >= questionCount) {
                    break;
                }
                int remaining = entry.getValue() != null ? entry.getValue() : 0;
                if (remaining <= 0) {
                    continue;
                }
                int slots = Math.min(remaining, questionCount - selectedQuestions.size());
                if (slots <= 0) {
                    continue;
                }
                List<Question> pool = questionRepository.findRandomActiveQuestionsByCertificationAndDomain(
                        certification.getId(), entry.getKey(), PageRequest.of(0, slots));
                addQuestions(pool, selectedQuestions, selectedIds, questionCount, remainingDomain, remainingDifficulty);
            }
        }

        if (!remainingDifficulty.isEmpty() && selectedQuestions.size() < questionCount) {
            for (Map.Entry<QuestionDifficulty, Integer> entry : new ArrayList<>(remainingDifficulty.entrySet())) {
                if (selectedQuestions.size() >= questionCount) {
                    break;
                }
                int remaining = entry.getValue() != null ? entry.getValue() : 0;
                if (remaining <= 0) {
                    continue;
                }
                int slots = Math.min(remaining, questionCount - selectedQuestions.size());
                if (slots <= 0) {
                    continue;
                }
                List<Question> pool = questionRepository.findRandomActiveQuestionsByCertificationAndDifficulty(
                        certification.getId(), entry.getKey(), PageRequest.of(0, slots));
                addQuestions(pool, selectedQuestions, selectedIds, questionCount, remainingDomain, remainingDifficulty);
            }
        }

        if (selectedQuestions.size() < questionCount) {
            int slots = questionCount - selectedQuestions.size();
            if (slots > 0) {
                List<Question> pool = questionRepository.findRandomActiveQuestionsByCertification(
                        certification.getId(), PageRequest.of(0, slots));
                addQuestions(pool, selectedQuestions, selectedIds, questionCount, remainingDomain, remainingDifficulty);
            }
        }

        if (selectedQuestions.size() < questionCount * 0.8) {
            log.warn("Número de questões selecionadas ({}) está abaixo de 80% do solicitado ({}).",
                    selectedQuestions.size(), questionCount);
        }

        if (remainingDomain.values().stream().anyMatch(value -> value != null && value > 0)) {
            log.warn("Distribuição por domínio não pôde ser totalmente atendida: {}", remainingDomain);
        }
        if (remainingDifficulty.values().stream().anyMatch(value -> value != null && value > 0)) {
            log.warn("Distribuição por dificuldade não pôde ser totalmente atendida: {}", remainingDifficulty);
        }

        if (selectedQuestions.size() > questionCount) {
            return selectedQuestions.subList(0, questionCount);
        }

        return selectedQuestions;
    }

    /**
     * Calcula a distribuição de questões por domínio com base no template
     */
    private Map<String, Integer> calculateDomainDistribution(ExamTemplate template, int totalQuestions) {
        Map<String, Integer> result = new HashMap<>();

        // Se o template tem distribuição definida, usamos ela
        if (template.getDomainDistribution() != null && !template.getDomainDistribution().isEmpty()) {
            // Calcular soma total da distribuição original
            int originalTotal = template.getDomainDistribution().values().stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            // Evitar divisão por zero caso originalTotal seja 0
            if (originalTotal == 0) {
                // Se a distribuição existe mas soma 0, dividir igualmente entre os domínios
                List<String> domains = new ArrayList<>(template.getDomainDistribution().keySet());
                if (!domains.isEmpty()) {
                    int baseCount = totalQuestions / domains.size();
                    int remainder = totalQuestions % domains.size();

                    for (int i = 0; i < domains.size(); i++) {
                        result.put(domains.get(i), baseCount + (i < remainder ? 1 : 0));
                    }
                }
                return result;
            }

            // Ajustar proporcionalemente para o novo total
            for (Map.Entry<String, Integer> entry : template.getDomainDistribution().entrySet()) {
                double proportion = (double) entry.getValue() / originalTotal;
                int count = (int) Math.round(proportion * totalQuestions);
                result.put(entry.getKey(), count);
            }

            // Ajustar para garantir que a soma seja exatamente igual ao totalQuestions
            int currentSum = result.values().stream().mapToInt(Integer::intValue).sum();
            if (currentSum != totalQuestions) {
                // Encontrar o domínio com maior peso para ajustar a diferença
                String maxDomain = result.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse(result.keySet().iterator().next());

                result.put(maxDomain, result.get(maxDomain) + (totalQuestions - currentSum));
            }
        }
        // Se não há distribuição definida, retornar mapa vazio
        // (a lógica de seleção de questões lidará com isso)

        return result;
    }

    private Map<QuestionDifficulty, Integer> calculateDifficultyDistribution(ExamTemplate template,
            int totalQuestions) {
        Map<QuestionDifficulty, Integer> result = new EnumMap<>(QuestionDifficulty.class);

        if (template.getDifficultyDistribution() != null && !template.getDifficultyDistribution().isEmpty()) {
            int originalTotal = template.getDifficultyDistribution().values().stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            if (originalTotal == 0) {
                List<QuestionDifficulty> difficulties = new ArrayList<>(template.getDifficultyDistribution().keySet());
                if (!difficulties.isEmpty()) {
                    int baseCount = totalQuestions / difficulties.size();
                    int remainder = totalQuestions % difficulties.size();

                    for (int i = 0; i < difficulties.size(); i++) {
                        result.put(difficulties.get(i), baseCount + (i < remainder ? 1 : 0));
                    }
                }
                return result;
            }

            for (Map.Entry<QuestionDifficulty, Integer> entry : template.getDifficultyDistribution().entrySet()) {
                double proportion = (double) entry.getValue() / originalTotal;
                int count = (int) Math.round(proportion * totalQuestions);
                result.put(entry.getKey(), count);
            }

            int currentSum = result.values().stream().mapToInt(Integer::intValue).sum();
            if (currentSum != totalQuestions && !result.isEmpty()) {
                QuestionDifficulty maxDifficulty = result.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse(result.keySet().iterator().next());
                result.put(maxDifficulty, result.get(maxDifficulty) + (totalQuestions - currentSum));
            }
        }

        return result;
    }

    private Map<DomainDifficultyKey, Integer> distributeDomainAndDifficulty(Map<String, Integer> domainCounts,
            Map<QuestionDifficulty, Integer> difficultyCounts) {
        Map<DomainDifficultyKey, Integer> plan = new HashMap<>();
        if (domainCounts == null || domainCounts.isEmpty() || difficultyCounts == null || difficultyCounts.isEmpty()) {
            return plan;
        }

        Map<QuestionDifficulty, Integer> remainingDifficulty = new EnumMap<>(QuestionDifficulty.class);
        difficultyCounts.forEach((difficulty, count) -> remainingDifficulty.put(difficulty, count != null ? count : 0));

        for (Map.Entry<String, Integer> domainEntry : domainCounts.entrySet()) {
            String domain = domainEntry.getKey();
            int toAssign = domainEntry.getValue() != null ? domainEntry.getValue() : 0;

            while (toAssign > 0 && hasRemaining(remainingDifficulty)) {
                QuestionDifficulty selectedDifficulty = remainingDifficulty.entrySet().stream()
                        .filter(e -> e.getValue() != null && e.getValue() > 0)
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse(null);

                if (selectedDifficulty == null) {
                    break;
                }

        plan.merge(new DomainDifficultyKey(domain, selectedDifficulty), 1,
            (existing, increment) -> Integer.valueOf((existing != null ? existing : 0)
                + (increment != null ? increment : 0)));
                remainingDifficulty.computeIfPresent(selectedDifficulty,
                        (d, value) -> value != null && value > 0 ? value - 1 : 0);
                toAssign--;
            }
        }

        return plan;
    }

    private boolean hasRemaining(Map<?, Integer> map) {
        return map != null && map.values().stream().anyMatch(value -> value != null && value > 0);
    }

    private int addQuestions(List<Question> source,
            List<Question> target,
            Set<String> selectedIds,
            int limit,
            Map<String, Integer> remainingDomain,
            Map<QuestionDifficulty, Integer> remainingDifficulty) {
        if (source == null || source.isEmpty()) {
            return 0;
        }

        int added = 0;
        for (Question question : source) {
            if (question == null) {
                continue;
            }
            if (target.size() >= limit) {
                break;
            }
            if (!selectedIds.add(question.getId())) {
                continue;
            }

            target.add(question);
            added++;

            if (remainingDomain != null) {
                decrementDomainCount(remainingDomain, question.getDomain());
            }
            if (remainingDifficulty != null) {
                decrementDifficultyCount(remainingDifficulty, question.getDifficulty());
            }
        }

        return added;
    }

    private void decrementDomainCount(Map<String, Integer> domainCounts, String domain) {
        if (domain == null || domainCounts == null || !domainCounts.containsKey(domain)) {
            return;
        }
        domainCounts.computeIfPresent(domain, (key, value) -> {
            int newValue = (value != null ? value : 0) - 1;
            return newValue > 0 ? newValue : 0;
        });
    }

    private void decrementDifficultyCount(Map<QuestionDifficulty, Integer> difficultyCounts,
            QuestionDifficulty difficulty) {
        if (difficulty == null || difficultyCounts == null || !difficultyCounts.containsKey(difficulty)) {
            return;
        }
        difficultyCounts.computeIfPresent(difficulty, (key, value) -> {
            int newValue = (value != null ? value : 0) - 1;
            return newValue > 0 ? newValue : 0;
        });
    }

    /**
     * Cria questões para uma tentativa com base nas questões selecionadas
     */
    private List<AttemptQuestion> createAttemptQuestions(Attempt attempt,
            List<Question> questions,
            ExamTemplate template) {
        List<AttemptQuestion> result = new ArrayList<>();

        List<Question> orderedQuestions = new ArrayList<>(questions);
        if (Boolean.TRUE.equals(template.getRandomizeQuestions())) {
            deterministicShuffle(orderedQuestions, attempt.getId());
        }

        for (int i = 0; i < orderedQuestions.size(); i++) {
            Question question = orderedQuestions.get(i);

            AttemptQuestion attemptQuestion = AttemptQuestion.builder()
                    .attempt(attempt)
                    .question(question)
                    .displayOrder(i + 1)
                    .answered(false)
                    .flagged(false)
                    .build();

            result.add(attemptQuestion);
        }

        return result;
    }

    /**
     * Avalia uma tentativa e calcula pontuação baseado em: corretas / total × 100
     */
    private AttemptResultResponse gradeAttempt(Attempt attempt) {
        log.info("Iniciando avaliação da tentativa {}", attempt.getId());
        AttemptStatus previousStatus = attempt.getStatus();

        List<AttemptQuestion> rawQuestions = attempt.getQuestions() != null
                ? attempt.getQuestions()
                : Collections.emptyList();

        Map<String, AttemptQuestion> uniqueQuestionMap = new LinkedHashMap<>();
        for (AttemptQuestion attemptQuestion : rawQuestions) {
            if (attemptQuestion == null || attemptQuestion.getId() == null) {
                continue;
            }
            uniqueQuestionMap.putIfAbsent(attemptQuestion.getId(), attemptQuestion);
        }

        List<AttemptQuestion> questionsForGrading = new ArrayList<>(uniqueQuestionMap.values());

        int totalQuestions = questionsForGrading.size();
        int answeredCount = 0;
        int correctCount = 0;

        // Mapa para armazenar pontuação por domínio
        Map<String, DomainScoreDto> domainScores = new HashMap<>();

        // Avaliar cada questão
        for (AttemptQuestion attemptQuestion : questionsForGrading) {
            Question question = attemptQuestion.getQuestion();

            log.debug("Avaliando questão {} (AttemptQuestion ID: {})", question.getId(), attemptQuestion.getId());
            log.debug("Questão respondida: {}, Opções selecionadas: {}",
                    attemptQuestion.getAnswered(),
                    attemptQuestion.getSelectedOptions().stream()
                            .map(QuestionOption::getId)
                            .collect(Collectors.toList()));

            boolean answered = Boolean.TRUE.equals(attemptQuestion.getAnswered());
            attemptQuestion.setAnswered(answered);

            if (answered) {
                answeredCount++;
            }

            // Determinar se a resposta está correta
            boolean isCorrect = answered && isQuestionAnsweredCorrectly(attemptQuestion);

            if (isCorrect) {
                correctCount++;
            }

            // Atualizar estado da questão
            attemptQuestion.setCorrect(isCorrect);

            log.debug("Questão {}: {} (respondida: {})",
                    question.getId(), isCorrect ? "CORRETA" : "INCORRETA", attemptQuestion.getAnswered());

            // Atualizar estatísticas por domínio
        String domain = question.getDomain();
        DomainScoreDto domainScore = domainScores.getOrDefault(domain, DomainScoreDto.builder()
            .domainName(domain)
                    .score(0.0)
                    .maxScore(0.0)
                    .correctCount(0)
                    .totalCount(0)
                    .build());

            domainScore.setTotalCount(domainScore.getTotalCount() + 1);

            if (isCorrect) {
                domainScore.setCorrectCount(domainScore.getCorrectCount() + 1);
            }

            domainScores.put(domain, domainScore);
        }

    log.info("Tentativa {}: {} questões respondidas, {} corretas de {} totais",
        attempt.getId(), answeredCount, correctCount, totalQuestions);

        // Calcular percentagens por domínio
        for (DomainScoreDto dto : domainScores.values()) {
            double percentage = dto.getTotalCount() > 0 ? (dto.getCorrectCount() * 100.0 / dto.getTotalCount()) : 0.0;
            dto.setPercentage(percentage);
            dto.setScore((double) dto.getCorrectCount());
            dto.setMaxScore((double) dto.getTotalCount());
        }

        // Calcular pontuação final: (questões corretas / total de questões) × 100
        double finalScore = totalQuestions > 0 ? (correctCount * 100.0 / totalQuestions) : 0.0;

        log.info("Score final calculado: {}% ({} corretas / {} totais)",
                finalScore, correctCount, totalQuestions);

        // Determinar se passou
        double passingScore = attempt.getCertification() != null && attempt.getCertification().getPassingScore() != null
                ? attempt.getCertification().getPassingScore().doubleValue()
                : 70.0;

        boolean passed = finalScore >= passingScore;

        log.info("Passou? {} (finalScore={} >= passingScore={})", passed, finalScore, passingScore);

        // Atualizar a tentativa
        attempt.setScore(finalScore);
        attempt.setPassingScore(passingScore);
        attempt.setPassed(passed);
        attempt.setStatus(AttemptStatus.GRADED);

        if (attempt.getEndTime() == null) {
            attempt.setEndTime(LocalDateTime.now());
        }

        attempt.setCompletedAt(attempt.getEndTime());

        // Armazenar resultados por domínio como JSON
        try {
            attempt.setDomainScores(objectMapper.writeValueAsString(domainScores));
        } catch (JsonProcessingException e) {
            log.error("Erro ao serializar pontuações por domínio", e);
        }

        // Salvar a tentativa
        attempt = attemptRepository.save(attempt);

        // Atualiza sessão e candidatura após tentativa oficial
        if (attempt.getAttemptType() == AttemptType.OFFICIAL && attempt.getAssignment() != null) {
            ExamAssignment assignment = attempt.getAssignment();
            ExamSession session = assignment.getSession();
            ExamTemplate template = null;

            if (session != null) {
                template = session.getTemplate();
            }
            if (template == null && assignment.getCertification() != null) {
                try {
                    template = examTemplateService
                            .getActiveTemplateForCertification(assignment.getCertification().getId());
                } catch (Exception ex) {
                    log.warn(
                            "Não foi possível carregar template ativo para certificação {} durante fechamento da tentativa {}",
                            assignment.getCertification().getId(), attempt.getId(), ex);
                }
            }

            long totalAttemptsForCycle = assignment != null
                    ? attemptRepository.countByAssignmentAndAttemptType(assignment, AttemptType.OFFICIAL)
                    : attemptRepository.countByUserAndCertificationAndAttemptType(
                            attempt.getUser(),
                            attempt.getCertification(),
                            AttemptType.OFFICIAL);

            Integer maxAttempts = template != null ? template.getMaxAttempts() : null;
            boolean attemptsExhausted = maxAttempts != null && totalAttemptsForCycle >= maxAttempts;
            LocalDateTime closureTime = LocalDateTime.now();

            if (session != null) {
                session.setStatus(ExamSessionStatus.COMPLETED);
                if (!passed) {
                    session.setCancellationReason("Sessão encerrada após tentativa reprovada em " + closureTime + ".");
                }
                sessionRepository.save(session);
                log.info("Sessão {} encerrada após tentativa {}", session.getId(), attempt.getId());
            }

            ExamAssignmentStatus newStatus;
            boolean clearSession = false;
            String noteSuffix = null;

            if (passed) {
                newStatus = ExamAssignmentStatus.COMPLETED;
            } else if (attemptsExhausted) {
                newStatus = ExamAssignmentStatus.COMPLETED;
                noteSuffix = String.format("ATTEMPTS_EXHAUSTED: Tentativa %s reprovada em %s.", attempt.getId(),
                        closureTime);
            } else {
                newStatus = ExamAssignmentStatus.PAYMENT_CONFIRMED;
                clearSession = true;
                noteSuffix = String.format("RESCHEDULE_REQUIRED: Tentativa %s reprovada em %s.", attempt.getId(),
                        closureTime);
            }

            if (clearSession) {
                assignment.setSession(null);
            }

            if (noteSuffix != null) {
                String notes = assignment.getNotes();
                if (notes == null || notes.isBlank()) {
                    assignment.setNotes(noteSuffix);
                } else {
                    assignment.setNotes(notes.endsWith("\n") ? notes + noteSuffix : notes + "\n" + noteSuffix);
                }
            }

            assignment.setStatus(newStatus);
            if (newStatus == ExamAssignmentStatus.PAYMENT_CONFIRMED
                    && assignment.getPaymentStatus() != PaymentStatus.NOT_REQUIRED) {
                assignment.setPaymentStatus(PaymentStatus.CONFIRMED);
            }
            assignmentRepository.save(assignment);

            if (passed) {
                log.info("Atribuição {} marcada como COMPLETED após tentativa {} aprovada", assignment.getId(),
                        attempt.getId());
            } else if (attemptsExhausted) {
                Object maxAttemptsForLog = maxAttempts != null ? maxAttempts : "MAX_N/A";
                log.info("Atribuição {} encerrada por esgotar tentativas ({}/{})", assignment.getId(),
                        totalAttemptsForCycle,
                        maxAttemptsForLog);
            } else {
                long remainingAttempts = maxAttempts != null ? Math.max(0, maxAttempts - totalAttemptsForCycle) : -1;
                Object remainingForLog = remainingAttempts >= 0 ? remainingAttempts : "desconhecido";
                log.info(
                        "Atribuição {} movida para PAYMENT_CONFIRMED aguardando novo agendamento após tentativa {} reprovada (restam {} tentativa(s))",
                        assignment.getId(), attempt.getId(), remainingForLog);
            }

            if (!passed && attemptsExhausted) {
                notifyAttemptsExhausted(attempt, maxAttempts);
            }
        }

        if (passed && attempt.getAttemptType() == AttemptType.OFFICIAL) {
            try {
                certificateService.autoIssueCertificateForAttempt(attempt.getId());
                // Certificado foi emitido e notificação foi enviada automaticamente
                // Não incluir detalhes do certificado na resposta do exame
                log.info("Certificado emitido com sucesso para tentativa {}", attempt.getId());
            } catch (Exception e) {
                log.error("Erro ao emitir certificado automaticamente para tentativa {}", attempt.getId(), e);
            }
        }

        // Construir resposta sem incluir detalhes do certificado
        AttemptResultResponse response = buildAttemptResultResponse(attempt, null);

        AttemptTelemetrySeverity outcomeSeverity = passed
            ? AttemptTelemetrySeverity.INFO
            : AttemptTelemetrySeverity.WARNING;
        String outcomeType = passed ? "attempt.graded.passed" : "attempt.graded.failed";
        publishTelemetry(
            attempt,
            outcomeSeverity,
            outcomeType,
            String.format("Attempt graded with %.1f%% (required %.1f%%)", finalScore, passingScore));

        if (previousStatus != AttemptStatus.GRADED) {
            sendExamOutcomeNotification(attempt, response, null);
        }

        return response;
    }

    private void publishTelemetry(Attempt attempt,
            AttemptTelemetrySeverity severity,
            String eventType,
            String message) {
        if (attempt == null || attempt.getAttemptType() != AttemptType.OFFICIAL) {
            return;
        }

        if (severity == null || eventType == null) {
            return;
        }

        String attemptId = attempt.getId();
        if (attemptId == null) {
            return;
        }

        try {
            attemptTelemetryService.recordSystemEvent(attemptId, message, severity, eventType);
        } catch (Exception ex) {
            log.warn("attempt.telemetry.publish.failure attempt={} type={} message={}",
                    attemptId,
                    eventType,
                    ex.getMessage());
        }
    }

    private void notifyAttemptsExhausted(Attempt attempt, Integer maxAttempts) {
        if (attempt == null || attempt.getUser() == null) {
            return;
        }

        String certificationName = "your certification";
        String certificationId = null;
        if (attempt.getCertification() != null) {
            certificationId = attempt.getCertification().getId();
            String titleCandidate = attempt.getCertification().getTitle();
            if (titleCandidate != null && !titleCandidate.isBlank()) {
                certificationName = titleCandidate;
            } else if (attempt.getCertification().getName() != null
                    && !attempt.getCertification().getName().isBlank()) {
                certificationName = attempt.getCertification().getName();
            }
        }

        String title = "Attempts exhausted - " + certificationName;
        String attemptsInfo = maxAttempts != null ? String.valueOf(maxAttempts) : "all available";
        String content = String.format(
            "You have exhausted %s attempt(s) for the %s certification exam. "
                + "Submit a new application to restart the process.",
            attemptsInfo,
            certificationName);

        try {
            notificationService.sendNotification(
                    attempt.getUser().getId(),
                    title,
                    content,
                    NotificationType.APPLICATION_STATUS,
                    null,
                    null,
                    "CERTIFICATION",
                    certificationId);
        } catch (Exception ex) {
            log.error(
                    "Falha ao enviar notificação de tentativas esgotadas para usuário {} na certificação {}",
                    attempt.getUser().getId(),
                    certificationId,
                    ex);
        }
    }

    /**
     * Verifica se uma questão foi respondida corretamente
     */
    private boolean isQuestionAnsweredCorrectly(AttemptQuestion attemptQuestion) {
        if (!attemptQuestion.getAnswered()) {
            log.debug("Questão {} não foi respondida", attemptQuestion.getId());
            return false;
        }

        Question question = attemptQuestion.getQuestion();
        Set<String> selectedOptionIds = attemptQuestion.getSelectedOptions().stream()
                .map(QuestionOption::getId)
                .collect(Collectors.toSet());

        Set<String> correctOptionIds = question.getOptions().stream()
                .filter(QuestionOption::getCorrect)
                .map(QuestionOption::getId)
                .collect(Collectors.toSet());

        log.debug("Questão {}: Selecionadas = {}, Corretas = {}",
                question.getId(), selectedOptionIds, correctOptionIds);

        // A resposta está correta se e somente se todas as opções corretas
        // foram selecionadas e nenhuma incorreta foi selecionada
        boolean isCorrect = selectedOptionIds.equals(correctOptionIds);

        log.debug("Questão {} está {}", question.getId(), isCorrect ? "CORRETA" : "INCORRETA");

        return isCorrect;
    }

    private void sendExamOutcomeNotification(Attempt attempt, AttemptResultResponse response,
            CertificateDetailResponse certificateDetail) {
        if (attempt.getAttemptType() != AttemptType.OFFICIAL) {
            return;
        }

        boolean passed = Boolean.TRUE.equals(response.getPassed());
        String certificationName = attempt.getCertification().getTitle();
        String scoreText = response.getScore() != null ? String.format("%.1f", response.getScore()) : "0.0";

        String title = passed
            ? "Congratulations! You passed the " + certificationName + " exam"
            : "Exam result available: " + certificationName;

        StringBuilder content = new StringBuilder();
        if (passed) {
            content.append("You scored ").append(scoreText)
                .append("% and earned the ")
                .append(certificationName).append(" certification.");

            if (certificateDetail != null && certificateDetail.getSerialNumber() != null) {
            content.append(" Certificate no. ")
                        .append(certificateDetail.getSerialNumber())
                .append(" is available in your certificates area.");
            }
        } else {
            content.append("Your exam result is available. Keep preparing and try again!");
        }

        try {
            notificationService.sendNotification(
                    attempt.getUser().getId(),
                    title,
                    content.toString(),
                    NotificationType.EXAM_RESULT,
                    "/app/exams/" + attempt.getId() + "/result",
                    "View result",
                    "ATTEMPT",
                    attempt.getId());
        } catch (Exception e) {
            log.error("Falha ao enviar notificação de resultado para a tentativa {}", attempt.getId(), e);
        }
    }

    /**
     * Constrói o DTO de resposta para início de tentativa
     */
    private StartAttemptResponse buildStartAttemptResponse(Attempt attempt, String timerToken) {
        List<AttemptQuestionDto> questionDtos = attempt.getQuestions().stream()
                .sorted(Comparator.comparing(AttemptQuestion::getDisplayOrder,
                        Comparator.nullsLast(Integer::compareTo)))
                .map(this::mapToAttemptQuestionDto)
                .collect(Collectors.toList());

        return StartAttemptResponse.builder()
                .attemptId(attempt.getId())
                .certificationId(attempt.getCertification().getId())
                .certificationTitle(attempt.getCertification().getTitle())
                .attemptType(attempt.getAttemptType())
                .startTime(toUtcOffset(attempt.getStartTime()))
                .expiryTime(toUtcOffset(attempt.getExpiryTime()))
                .durationMinutes(attempt.getDurationMinutes())
                .questionCount(attempt.getQuestionCount())
                .questions(questionDtos)
                .timerToken(timerToken)
                .randomizeQuestions(attempt.getRandomizeQuestions())
                .randomizeOptions(attempt.getRandomizeOptions())
                .allowReview(attempt.getAllowReview())
                .allowFlagging(attempt.getAllowFlagging())
                .build();
    }

    /**
     * Mapeia uma questão de tentativa para DTO
     */
    private AttemptQuestionDto mapToAttemptQuestionDto(AttemptQuestion attemptQuestion) {
        Set<String> selectedIds = attemptQuestion.getSelectedOptions().stream()
                .map(QuestionOption::getId)
                .collect(Collectors.toSet());

        List<QuestionOption> optionEntities = resolveOrderedOptions(attemptQuestion);

        List<AttemptOptionDto> optionDtos = optionEntities.stream()
                .map(option -> AttemptOptionDto.builder()
                        .id(option.getId())
                        .text(option.getText())
                        .displayOrder(option.getDisplayOrder())
                        .build())
                .collect(Collectors.toList());

        return AttemptQuestionDto.builder()
                .id(attemptQuestion.getId())
                .questionId(attemptQuestion.getQuestion().getId())
                .content(attemptQuestion.getQuestion().getContent())
                .displayOrder(attemptQuestion.getDisplayOrder())
                .domain(attemptQuestion.getQuestion().getDomain())
                .type(attemptQuestion.getQuestion().getType().name())
                .options(optionDtos)
                .selectedOptionIds(selectedIds)
                .flagged(attemptQuestion.getFlagged())
                .build();
    }

    private <T> void deterministicShuffle(List<T> items, Object seedSource) {
        if (items == null || items.size() <= 1) {
            return;
        }
        long seed = Objects.hash(seedSource);
        Collections.shuffle(items, new Random(seed));
    }

    private List<QuestionOption> resolveOrderedOptions(AttemptQuestion attemptQuestion) {
        List<QuestionOption> optionEntities = new ArrayList<>(attemptQuestion.getQuestion().getOptions());
        optionEntities.sort((o1, o2) -> {
            Integer order1 = o1.getDisplayOrder();
            Integer order2 = o2.getDisplayOrder();
            if (order1 == null && order2 == null) {
                return 0;
            }
            if (order1 == null) {
                return 1;
            }
            if (order2 == null) {
                return -1;
            }
            return Integer.compare(order1, order2);
        });

        if (Boolean.TRUE.equals(attemptQuestion.getAttempt().getRandomizeOptions())) {
            deterministicShuffle(optionEntities, attemptQuestion.getId());
        }

        return optionEntities;
    }

    private static final class DomainDifficultyKey {
        private final String domain;
        private final QuestionDifficulty difficulty;

        private DomainDifficultyKey(String domain, QuestionDifficulty difficulty) {
            this.domain = domain;
            this.difficulty = difficulty;
        }

        public String domain() {
            return domain;
        }

        public QuestionDifficulty difficulty() {
            return difficulty;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (!(o instanceof DomainDifficultyKey other))
                return false;
            return Objects.equals(domain, other.domain) && difficulty == other.difficulty;
        }

        @Override
        public int hashCode() {
            return Objects.hash(domain, difficulty);
        }
    }

    /**
     * Constrói o DTO de resultado da tentativa
     */
    private AttemptResultResponse buildAttemptResultResponse(Attempt attempt, CertificateDetailResponse certificate) {
        // Recuperar pontuações por domínio
        Map<String, DomainScoreDto> domainScores = new HashMap<>();

        if (attempt.getDomainScores() != null) {
            try {
                // Desserializar o JSON para o mapa
                domainScores = objectMapper.readValue(
                        attempt.getDomainScores(),
                        objectMapper.getTypeFactory().constructMapType(
                                Map.class, String.class, DomainScoreDto.class));
            } catch (Exception e) {
                log.error("Erro ao desserializar pontuações por domínio", e);
            }
        }

        // Contar questões por status
        // Usar Set para garantir que não há duplicatas (pode acontecer com múltiplos
        // LEFT JOIN FETCH)
        Set<String> uniqueQuestionIds = new HashSet<>();
        int correctQuestions = 0;
        int incorrectQuestions = 0;
        int unansweredQuestions = 0;

        for (AttemptQuestion aq : attempt.getQuestions()) {
            // Verificar se já processamos esta questão
            if (!uniqueQuestionIds.add(aq.getId())) {
                continue; // Pular duplicata
            }

            if (!aq.getAnswered()) {
                unansweredQuestions++;
            } else if (Boolean.TRUE.equals(aq.getCorrect())) {
                correctQuestions++;
            } else {
                incorrectQuestions++;
            }
        }

        int totalQuestions = uniqueQuestionIds.size(); // Total ÚNICO de questões

        AttemptResultResponse.AttemptResultResponseBuilder builder = AttemptResultResponse.builder()
                .attemptId(attempt.getId())
                .score(attempt.getScore())
                .passingScore(attempt.getPassingScore())
                .passed(attempt.getPassed())
                .totalQuestions(totalQuestions)
                .correctQuestions(correctQuestions)
                .incorrectQuestions(incorrectQuestions)
                .unansweredQuestions(unansweredQuestions)
                .domainScores(domainScores)
                .feedbackMessage(null);

        if (certificate != null) {
            builder.certificateIssued(true)
                    .certificateId(certificate.getId())
                    .certificateSerialNumber(certificate.getSerialNumber())
                    .certificateVerificationCode(certificate.getVerificationCode())
                    .certificatePdfUrl(certificate.getPdfUrl())
                    .certificateImageUrl(certificate.getImageUrl())
                    .certificateIssueDate(certificate.getIssueDate())
                    .certificateExpireDate(certificate.getExpireDate());
        } else {
            builder.certificateIssued(false);
        }

        return builder.build();
    }

    /**
     * Gera mensagem de feedback personalizada com base no resultado
     */
    /**
     * Mapeia uma entidade Attempt para DTO AttemptSummaryResponse
     */
    private AttemptSummaryResponse mapToAttemptSummary(Attempt attempt) {
        return AttemptSummaryResponse.builder()
                .id(attempt.getId())
                .certificationId(attempt.getCertification().getId())
                .certificationTitle(attempt.getCertification().getTitle())
                .attemptType(attempt.getAttemptType())
                .status(attempt.getStatus())
                .startTime(toUtcOffset(attempt.getStartTime()))
                .endTime(toUtcOffset(attempt.getEndTime()))
                .questionCount(attempt.getQuestionCount())
                .timeLimit(attempt.getTimeLimit())
                .durationMinutes(attempt.getDurationMinutes())
                .score(attempt.getScore())
                .passed(attempt.getPassed())
                .build();
    }

    private OffsetDateTime toUtcOffset(LocalDateTime value) {
        if (value == null) {
            return null;
        }
        return value.atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneOffset.UTC)
                .toOffsetDateTime();
    }
}
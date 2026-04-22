package com.example.portal.question.service;

import com.example.portal.certification.Certification;
import com.example.portal.certification.CertificationDomain;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.question.Question;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionOption;
import com.example.portal.question.QuestionType;
import com.example.portal.question.dto.QuestionDetailResponse;
import com.example.portal.question.dto.QuestionDomainStatsResponse;
import com.example.portal.question.dto.QuestionDifficultyStatsResponse;
import com.example.portal.question.dto.QuestionOptionDto;
import com.example.portal.question.dto.QuestionOverviewStatsRequest;
import com.example.portal.question.dto.QuestionOverviewStatsResponse;
import com.example.portal.question.dto.QuestionRequest;
import com.example.portal.question.dto.QuestionSearchRequest;
import com.example.portal.question.dto.QuestionSummaryResponse;
import com.example.portal.question.repository.QuestionRepository;
import com.example.portal.question.repository.QuestionSpecifications;
import com.example.portal.exam.repository.AttemptRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Serviço para gerenciamento de questões
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final CertificationRepository certificationRepository;
    private final AttemptRepository attemptRepository;

    /**
     * Cria uma nova questão
     */
    @Transactional
    public QuestionDetailResponse createQuestion(QuestionRequest request) {
        // Busca a certificação
        Certification certification = certificationRepository.findById(request.getCertificationId())
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Valida as opções conforme o tipo de questão
        validateQuestionOptions(request);
        
        // Mapeia DTO para entidade
        Question question = mapToQuestion(request, certification, null);
        
        // Salva a questão
        question = questionRepository.save(question);
        
        // Retorna DTO com dados completos
        return mapToDetailResponse(question);
    }
    
    /**
     * Atualiza uma questão existente
     */
    @Transactional
    public QuestionDetailResponse updateQuestion(String id, QuestionRequest request) {
        // Busca a questão
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Questão não encontrada"));
        
        // Verifica se a questão foi usada em algum exame
        boolean usedInExams = attemptRepository.existsByQuestionId(id);
        if (usedInExams) {
            throw new BadRequestException("question.used_in_exams");
        }
        
        // Busca a certificação
        Certification certification = certificationRepository.findById(request.getCertificationId())
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Valida as opções conforme o tipo de questão
        validateQuestionOptions(request);
        
        // Mapeia DTO para entidade e atualiza
        Question updatedQuestion = mapToQuestion(request, certification, question);
        
        // Salva as alterações
        updatedQuestion = questionRepository.save(updatedQuestion);
        
        // Retorna DTO com dados completos
        return mapToDetailResponse(updatedQuestion);
    }
    
    /**
     * Busca uma questão pelo ID
     */
    @Transactional(readOnly = true)
    public QuestionDetailResponse getQuestionById(String id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Questão não encontrada"));
        
        return mapToDetailResponse(question);
    }
    
    /**
     * Lista questões com paginação
     */
    @Transactional(readOnly = true)
    public PageResponse<QuestionSummaryResponse> getAllQuestions(Pageable pageable) {
        Page<Question> page = questionRepository.findAll(pageable);
        return mapToPageResponse(page);
    }
    
    /**
     * Lista questões ativas por certificação com paginação
     */
    @Transactional(readOnly = true)
    public PageResponse<QuestionSummaryResponse> getQuestionsByCertification(String certificationId, Pageable pageable) {
        // Busca a certificação
        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Busca as questões
        Page<Question> page = questionRepository.findByCertificationAndActiveTrue(certification, pageable);
        
        return mapToPageResponse(page);
    }
    
    /**
     * Busca questões com critérios avançados
     */
    @Transactional(readOnly = true)
    public PageResponse<QuestionSummaryResponse> searchQuestions(QuestionSearchRequest searchRequest) {
    QuestionSearchRequest safeRequest = searchRequest != null
        ? searchRequest
        : QuestionSearchRequest.builder().page(0).size(25).build();

    int page = Math.max(0, safeRequest.getPage());
    int size = safeRequest.getSize() > 0 ? safeRequest.getSize() : 25;
    String sortBy = StringUtils.hasText(safeRequest.getSortBy()) ? safeRequest.getSortBy() : "content";
    Sort.Direction direction = StringUtils.hasText(safeRequest.getSortDirection())
        && safeRequest.getSortDirection().equalsIgnoreCase("desc")
        ? Sort.Direction.DESC
        : Sort.Direction.ASC;

    Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

    Specification<Question> specification = buildSpecification(
        safeRequest.getCertificationId(),
        safeRequest.getQuery(),
        safeRequest.getDifficulty(),
        safeRequest.getDomain(),
        safeRequest.getType(),
        safeRequest.getTags()
    );

    Page<Question> pageResult = questionRepository.findAll(specification, pageable);
    return mapToPageResponse(pageResult);
    }
    
    /**
     * Desativa uma questão
     */
    @Transactional
    public void deactivateQuestion(String id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Questão não encontrada"));
        
        question.setActive(false);
        questionRepository.save(question);
        
        log.info("Questão {} desativada", id);
    }

    /**
     * Desativa múltiplas questões em uma única operação
     */
    @Transactional
    public void deactivateQuestions(List<String> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return;
        }

        List<Question> questions = questionRepository.findAllById(ids);
        if (questions.isEmpty()) {
            return;
        }

        questions.forEach(question -> question.setActive(false));
        questionRepository.saveAll(questions);

        log.info("{} questões desativadas em operação em massa", questions.size());
    }
    
    /**
     * Obtém estatísticas de questões por certificação
     */
    @Transactional(readOnly = true)
    public QuestionDomainStatsResponse getQuestionStatsByCertification(String certificationId) {
        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        Map<String, Long> breakdown = new LinkedHashMap<>();
        certification.getDomains().stream()
                .sorted(Comparator.comparing(CertificationDomain::getName, String.CASE_INSENSITIVE_ORDER))
                .forEach(domain -> breakdown.put(domain.getName(), 0L));

        List<Object[]> results = questionRepository.countActiveByCertificationGroupedByDomain(certificationId);
        long total = 0L;
        for (Object[] row : results) {
            String domainName = row[0] != null ? row[0].toString() : "UNKNOWN";
            long count = row[1] instanceof Number ? ((Number) row[1]).longValue() : 0L;
            breakdown.put(domainName, count);
            total += count;
        }

        return QuestionDomainStatsResponse.builder()
                .totalActiveQuestions(total)
                .breakdown(breakdown)
                .build();
    }
    
    /**
     * Obtém estatísticas de questões por dificuldade e certificação
     */
    @Transactional(readOnly = true)
    public QuestionDifficultyStatsResponse getQuestionStatsByDifficulty(String certificationId) {
        certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        EnumMap<QuestionDifficulty, Long> breakdown = new EnumMap<>(QuestionDifficulty.class);
        List<Object[]> results = questionRepository.countActiveByCertificationGroupedByDifficulty(certificationId);
        long total = 0L;
        for (Object[] row : results) {
            QuestionDifficulty difficulty = row[0] instanceof QuestionDifficulty
                    ? (QuestionDifficulty) row[0]
                    : QuestionDifficulty.valueOf(row[0].toString());
            long count = row[1] instanceof Number ? ((Number) row[1]).longValue() : 0L;
            breakdown.put(difficulty, count);
            total += count;
        }

        for (QuestionDifficulty difficulty : QuestionDifficulty.values()) {
            breakdown.putIfAbsent(difficulty, 0L);
        }

        return QuestionDifficultyStatsResponse.builder()
                .totalActiveQuestions(total)
                .breakdown(breakdown)
                .build();
    }

    /**
     * Consolida métricas gerais do banco de questões aplicando os filtros informados
     */
    @Transactional(readOnly = true)
    public QuestionOverviewStatsResponse getOverviewStats(QuestionOverviewStatsRequest request) {
    QuestionOverviewStatsRequest safeRequest = request != null
        ? request
        : QuestionOverviewStatsRequest.builder().build();

    Specification<Question> baseSpecification = buildSpecification(
        safeRequest.getCertificationId(),
        safeRequest.getQuery(),
        safeRequest.getDifficulty(),
        safeRequest.getDomain(),
        safeRequest.getType(),
        safeRequest.getTags()
    );

    long total = questionRepository.count(baseSpecification);
    long active = questionRepository.count(andSpecification(baseSpecification, QuestionSpecifications.isActive(true)));
    long inactive = Math.max(0L, total - active);
    long tagged = questionRepository.count(andSpecification(baseSpecification, QuestionSpecifications.hasAnyTagAssigned()));

        EnumMap<QuestionType, Long> typeDistribution = new EnumMap<>(QuestionType.class);
        for (QuestionType type : QuestionType.values()) {
            long count = questionRepository.count(andSpecification(baseSpecification, QuestionSpecifications.hasType(type)));
            typeDistribution.put(type, count);
        }

    long multipleChoice = typeDistribution.getOrDefault(QuestionType.MULTIPLE_CHOICE, 0L);

    return QuestionOverviewStatsResponse.builder()
        .totalQuestions(total)
        .activeQuestions(active)
        .inactiveQuestions(inactive)
        .activePercentage(calculatePercentage(active, total))
        .taggedQuestions(tagged)
        .taggedPercentage(calculatePercentage(tagged, total))
        .multipleChoiceQuestions(multipleChoice)
        .multipleChoicePercentage(calculatePercentage(multipleChoice, total))
        .typeDistribution(typeDistribution)
        .build();
    }

    private Specification<Question> buildSpecification(String certificationId,
                                                       String query,
                                                       QuestionDifficulty difficulty,
                                                       String domain,
                                                       QuestionType type,
                                                       Set<String> tags) {
        Specification<Question> specification = null;
        specification = andSpecification(specification, QuestionSpecifications.hasCertification(certificationId));
        specification = andSpecification(specification, QuestionSpecifications.containsText(query));
        specification = andSpecification(specification, QuestionSpecifications.hasDifficulty(difficulty));
        specification = andSpecification(specification, QuestionSpecifications.hasDomain(domain));
        specification = andSpecification(specification, QuestionSpecifications.hasType(type));
        specification = andSpecification(specification, QuestionSpecifications.hasAnyTag(tags));
        return specification;
    }

    private Specification<Question> andSpecification(Specification<Question> base, Specification<Question> addition) {
        if (base == null) {
            return addition;
        }
        if (addition == null) {
            return base;
        }
        return base.and(addition);
    }

    private double calculatePercentage(long part, long total) {
        if (total <= 0L || part <= 0L) {
            return 0.0;
        }
        return Math.round((part * 1000.0) / total) / 10.0;
    }
    
    /**
     * Valida as opções da questão conforme seu tipo
     */
    private void validateQuestionOptions(QuestionRequest request) {
        if (request.getOptions() == null || request.getOptions().isEmpty()) {
            throw new BadRequestException("A questão deve ter pelo menos uma opção");
        }
        
        long correctOptionsCount = request.getOptions().stream()
                .filter(QuestionOptionDto::getCorrect)
                .count();
        
        switch (request.getType()) {
            case SINGLE_CHOICE:
                if (correctOptionsCount != 1) {
                    throw new BadRequestException("Questões de escolha única devem ter exatamente uma opção correta");
                }
                break;
            case MULTIPLE_CHOICE:
                if (correctOptionsCount < 1) {
                    throw new BadRequestException("Questões de múltipla escolha devem ter pelo menos uma opção correta");
                }
                break;
            case TRUE_FALSE:
                if (request.getOptions().size() != 2 || correctOptionsCount != 1) {
                    throw new BadRequestException("Questões de verdadeiro/falso devem ter exatamente duas opções, sendo uma correta");
                }
                break;
        }
    }
    
    /**
     * Mapeia um DTO para uma entidade Question
     */
    private Question mapToQuestion(QuestionRequest request, Certification certification, Question existingQuestion) {
        Question question;
        
        if (existingQuestion != null) {
            // Atualiza questão existente
            question = existingQuestion;
            question.setCertification(certification);
            question.setContent(request.getContent());
            question.setExplanation(request.getExplanation());
            question.setType(request.getType());
            question.setDomain(request.getDomain());
            question.setDifficulty(request.getDifficulty());
            
            // Atualiza tags
            if (request.getTags() != null) {
                question.setTags(new HashSet<>(request.getTags()));
            } else {
                question.setTags(new HashSet<>());
            }
            
            // Atualiza opções de forma inteligente (não deleta, apenas atualiza/adiciona)
            // Remove todas as opções existentes da lista (sem deletar do banco ainda)
            question.getOptions().clear();
            
            // Adiciona as novas opções
            for (QuestionOptionDto optionDto : request.getOptions()) {
                QuestionOption option = QuestionOption.builder()
                        .text(optionDto.getText())
                        .correct(optionDto.getCorrect())
                        .displayOrder(optionDto.getDisplayOrder())
                        .explanation(optionDto.getExplanation())
                        .question(question)
                        .build();
                
                question.getOptions().add(option);
            }
            
            // Nota: As opções antigas que não foram re-adicionadas serão automaticamente
            // deletadas pelo orphanRemoval=true, mas apenas se não tiverem foreign keys ativas.
            // Se uma opção foi usada em um exame, o banco impedirá a deleção e lançará
            // uma exceção. Para evitar isso, não devemos permitir edição de questões
            // que já foram usadas em exames.
            
        } else {
            // Cria nova questão
            question = Question.builder()
                    .certification(certification)
                    .content(request.getContent())
                    .explanation(request.getExplanation())
                    .type(request.getType())
                    .domain(request.getDomain())
                    .difficulty(request.getDifficulty())
                    .options(new ArrayList<>())
                    .tags(request.getTags() != null ? new HashSet<>(request.getTags()) : new HashSet<>())
                    .active(true)
                    .build();
            
            // Adiciona opções
            for (QuestionOptionDto optionDto : request.getOptions()) {
                QuestionOption option = QuestionOption.builder()
                        .text(optionDto.getText())
                        .correct(optionDto.getCorrect())
                        .displayOrder(optionDto.getDisplayOrder())
                        .explanation(optionDto.getExplanation())
                        .question(question)
                        .build();
                
                question.getOptions().add(option);
            }
        }
        
        return question;
    }
    
    /**
     * Mapeia uma entidade Question para um DTO de resposta detalhada
     */
    private QuestionDetailResponse mapToDetailResponse(Question question) {
        List<QuestionOptionDto> options = question.getOptions().stream()
                .map(option -> QuestionOptionDto.builder()
                        .text(option.getText())
                        .correct(option.getCorrect())
                        .displayOrder(option.getDisplayOrder())
                        .explanation(option.getExplanation())
                        .build())
                .collect(Collectors.toList());
        
        return QuestionDetailResponse.builder()
                .id(question.getId())
                .certificationId(question.getCertification().getId())
                .certificationTitle(question.getCertification().getTitle())
                .content(question.getContent())
                .explanation(question.getExplanation())
                .type(question.getType())
                .domain(question.getDomain())
                .difficulty(question.getDifficulty())
                .options(options)
                .tags(question.getTags() != null ? new HashSet<>(question.getTags()) : new HashSet<>())
                .active(question.getActive())
                .build();
    }
    
    /**
     * Mapeia uma entidade Question para um DTO de resposta resumida
     */
    private QuestionSummaryResponse mapToSummaryResponse(Question question) {
        return QuestionSummaryResponse.builder()
                .id(question.getId())
                .certificationId(question.getCertification().getId())
        .certificationTitle(question.getCertification().getTitle())
        .content(question.getContent())
                .type(question.getType())
                .domain(question.getDomain())
                .difficulty(question.getDifficulty())
                .active(question.getActive())
                .optionCount(question.getOptions().size())
        .tags(new HashSet<>(question.getTags()))
                .build();
    }
    
    /**
     * Mapeia uma página de Question para PageResponse de QuestionSummaryResponse
     */
    private PageResponse<QuestionSummaryResponse> mapToPageResponse(Page<Question> page) {
        List<QuestionSummaryResponse> content = page.getContent().stream()
                .map(this::mapToSummaryResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<QuestionSummaryResponse>builder()
                .content(content)
                .number(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .build();
    }

    /**
     * Método para gerar questões aleatórias para um exame
     */
    public List<Question> generateRandomQuestionsForExam(
            String certificationId, 
            Map<String, Integer> domainDistribution, 
            Map<QuestionDifficulty, Integer> difficultyDistribution) {
        
        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        List<Question> selectedQuestions = new ArrayList<>();
        
        // Seleciona questões por domínio
        if (domainDistribution != null && !domainDistribution.isEmpty()) {
            for (Map.Entry<String, Integer> entry : domainDistribution.entrySet()) {
                String domain = entry.getKey();
                Integer count = entry.getValue();
                
                PageRequest pageRequest = PageRequest.of(0, count);
                List<Question> domainQuestions = questionRepository.findRandomByCertificationAndDomain(
                        certification, domain, pageRequest);
                
                selectedQuestions.addAll(domainQuestions);
            }
        }
        
        // Se não conseguiu questões suficientes por domínio, completa com questões aleatórias
        if (selectedQuestions.isEmpty()) {
            int totalQuestions = difficultyDistribution.values().stream().mapToInt(Integer::intValue).sum();
            PageRequest pageRequest = PageRequest.of(0, totalQuestions);
            selectedQuestions = questionRepository.findRandomByCertification(certification, pageRequest);
        }
        
        return selectedQuestions;
    }
}
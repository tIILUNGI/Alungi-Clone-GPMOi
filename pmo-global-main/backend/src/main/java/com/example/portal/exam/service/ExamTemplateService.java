package com.example.portal.exam.service;

import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.exam.ExamTemplate;
import com.example.portal.exam.dto.ExamTemplateRequest;
import com.example.portal.exam.dto.ExamTemplateResponse;
import com.example.portal.exam.dto.TemplateValidationResponse;
import com.example.portal.exam.repository.ExamTemplateRepository;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Serviço para gerenciamento de templates de exame
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ExamTemplateService {

    private final ExamTemplateRepository templateRepository;
    private final CertificationRepository certificationRepository;
    private final QuestionRepository questionRepository;
    private final MessageSource messageSource;
    
    /**
     * Cria um novo template de exame
     */
    @Transactional
    public ExamTemplateResponse createExamTemplate(ExamTemplateRequest request) {
        Locale locale = Locale.getDefault();
        
        // Busca a certificação
        Certification certification = certificationRepository.findById(request.getCertificationId())
                .orElseThrow(() -> new NotFoundException(messageSource.getMessage("template.certification_not_found", null, locale)));
        
        // Verifica se já existe template com mesmo número de versão
        if (templateRepository.findByCertificationAndVersionNumberAndActiveTrue(
                certification, request.getVersionNumber()).isPresent()) {
            throw new BadRequestException(messageSource.getMessage("template.version_exists", null, locale));
        }
        
        // Valida se há questões suficientes para cada domínio/dificuldade
        validateQuestionAvailability(certification, request);
        
        // Mapeia DTO para entidade
        ExamTemplate template = ExamTemplate.builder()
                .certification(certification)
                .name(request.getName())
                .description(request.getDescription())
                .versionNumber(request.getVersionNumber())
                .totalQuestions(request.getTotalQuestions())
                .durationMinutes(request.getDurationMinutes())
                .domainDistribution(request.getDomainDistribution())
                .difficultyDistribution(request.getDifficultyDistribution())
                .randomizeQuestions(request.getRandomizeQuestions() != null ? 
                        request.getRandomizeQuestions() : true)
                .randomizeOptions(request.getRandomizeOptions() != null ? 
                        request.getRandomizeOptions() : true)
                .allowReview(request.getAllowReview() != null ? 
                        request.getAllowReview() : true)
                .allowFlagging(request.getAllowFlagging() != null ? 
                        request.getAllowFlagging() : true)
                .maxAttempts(request.getMaxAttempts() != null ? 
                        request.getMaxAttempts() : 3)
                .active(request.getActive() != null ? 
                        request.getActive() : true)
                .build();
        
        // Salva o template
        template = templateRepository.save(template);
        
        // Retorna DTO de resposta
        return mapToTemplateResponse(template);
    }
    
    /**
     * Atualiza um template de exame existente
     */
    @Transactional
    public ExamTemplateResponse updateExamTemplate(String id, ExamTemplateRequest request) {
        // Busca o template
        ExamTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Template de exame não encontrado"));
        
        // Busca a certificação
        Certification certification = certificationRepository.findById(request.getCertificationId())
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Verifica se está mudando o número de versão e se já existe outro template com esta versão
        if (!template.getVersionNumber().equals(request.getVersionNumber())) {
            if (templateRepository.findByCertificationAndVersionNumberAndActiveTrue(
                    certification, request.getVersionNumber()).isPresent()) {
                throw new BadRequestException("Já existe um template ativo com esta versão para a certificação");
            }
        }
        
        // Valida se há questões suficientes para cada domínio/dificuldade
        validateQuestionAvailability(certification, request);
        
        // Atualiza os dados
        template.setCertification(certification);
        template.setName(request.getName());
        template.setDescription(request.getDescription());
        template.setVersionNumber(request.getVersionNumber());
        template.setTotalQuestions(request.getTotalQuestions());
        template.setDurationMinutes(request.getDurationMinutes());
        template.setDomainDistribution(request.getDomainDistribution());
        template.setDifficultyDistribution(request.getDifficultyDistribution());
        
        if (request.getRandomizeQuestions() != null) {
            template.setRandomizeQuestions(request.getRandomizeQuestions());
        }
        
        if (request.getRandomizeOptions() != null) {
            template.setRandomizeOptions(request.getRandomizeOptions());
        }
        
        if (request.getAllowReview() != null) {
            template.setAllowReview(request.getAllowReview());
        }
        
        if (request.getAllowFlagging() != null) {
            template.setAllowFlagging(request.getAllowFlagging());
        }
        
        if (request.getMaxAttempts() != null) {
            template.setMaxAttempts(request.getMaxAttempts());
        }
        
        if (request.getActive() != null) {
            template.setActive(request.getActive());
        }
        
        // Salva as alterações
        template = templateRepository.save(template);
        
        // Retorna DTO de resposta
        return mapToTemplateResponse(template);
    }
    
    /**
     * Busca um template de exame pelo ID
     */
    @Transactional(readOnly = true)
    public ExamTemplateResponse getExamTemplateById(String id) {
        ExamTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Template de exame não encontrado"));
        
        return mapToTemplateResponse(template);
    }
    
    /**
     * Lista todos os templates de exame
     */
    @Transactional(readOnly = true)
    public List<ExamTemplateResponse> getAllExamTemplates() {
        return templateRepository.findAll().stream()
                .map(this::mapToTemplateResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista templates de exame paginados
     */
    @Transactional(readOnly = true)
    public PageResponse<ExamTemplateResponse> getExamTemplatesPaged(Pageable pageable) {
        Page<ExamTemplate> page = templateRepository.findAll(pageable);
        
        List<ExamTemplateResponse> content = page.getContent().stream()
                .map(this::mapToTemplateResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<ExamTemplateResponse>builder()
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
     * Lista templates de exame por certificação
     */
    @Transactional(readOnly = true)
    public List<ExamTemplateResponse> getExamTemplatesByCertification(String certificationId) {
        Certification certification = certificationRepository.findById(certificationId)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        return templateRepository.findByCertificationAndActiveTrue(certification).stream()
                .map(this::mapToTemplateResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Ativa um template de exame e desativa automaticamente os outros da mesma certificação
     */
    @Transactional
    public ExamTemplateResponse activateExamTemplate(String id) {
        ExamTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Template de exame não encontrado"));
        
        // Desativa todos os outros templates ativos da mesma certificação
        List<ExamTemplate> activeTemplates = templateRepository
                .findByCertificationAndActiveTrue(template.getCertification());
        
        for (ExamTemplate activeTemplate : activeTemplates) {
            if (!activeTemplate.getId().equals(id)) {
                activeTemplate.setActive(false);
                templateRepository.save(activeTemplate);
                log.info("Template de exame {} desativado automaticamente", activeTemplate.getName());
            }
        }
        
        // Ativa o template selecionado
        template.setActive(true);
        template = templateRepository.save(template);
        
        log.info("Template de exame {} ativado para certificação {}", 
                template.getName(), template.getCertification().getTitle());
        
        return mapToTemplateResponse(template);
    }
    
    /**
     * Desativa um template de exame
     */
    @Transactional
    public void deactivateExamTemplate(String id) {
        ExamTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Template de exame não encontrado"));
        
        template.setActive(false);
        templateRepository.save(template);
        
        log.info("Template de exame {} desativado", template.getName());
    }
    
    /**
     * Valida se há questões suficientes disponíveis para atender a distribuição solicitada
     */
    private void validateQuestionAvailability(Certification certification, ExamTemplateRequest request) {
        Locale locale = Locale.getDefault();
        List<String> errors = new java.util.ArrayList<>();
        
        // Se houver distribuição por domínio E dificuldade, valida a combinação
        if (request.getDomainDistribution() != null && !request.getDomainDistribution().isEmpty() &&
            request.getDifficultyDistribution() != null && !request.getDifficultyDistribution().isEmpty()) {
            
            // Para cada combinação de domínio/dificuldade, precisamos garantir que há questões suficientes
            for (Map.Entry<String, Integer> domainEntry : request.getDomainDistribution().entrySet()) {
                String domain = domainEntry.getKey();
                int totalForDomain = domainEntry.getValue();
                
                // Distribui proporcionalmente pelas dificuldades
                for (Map.Entry<QuestionDifficulty, Integer> diffEntry : request.getDifficultyDistribution().entrySet()) {
                    QuestionDifficulty difficulty = diffEntry.getKey();
                    
                    // Calcula quantas questões precisamos desta combinação domínio/dificuldade
                    double proportion = (double) diffEntry.getValue() / request.getTotalQuestions();
                    int neededForCombination = (int) Math.ceil(totalForDomain * proportion);
                    
                    // Conta questões disponíveis
                    long available = questionRepository.countByCertificationAndDomainAndDifficultyAndActiveTrue(
                            certification, domain, difficulty);
                    
                    if (available < neededForCombination) {
                        errors.add(String.format(
                            "Domínio '%s' com dificuldade '%s': necessário %d, disponível %d",
                            domain, difficulty.name(), neededForCombination, available));
                    }
                }
            }
        } else {
            // Valida apenas por domínio
            if (request.getDomainDistribution() != null) {
                for (Map.Entry<String, Integer> entry : request.getDomainDistribution().entrySet()) {
                    String domain = entry.getKey();
                    int needed = entry.getValue();
                    long available = questionRepository.countByCertificationAndDomainAndActiveTrue(
                            certification, domain);
                    
                    if (available < needed) {
                        errors.add(String.format(
                            "Domínio '%s': necessário %d, disponível %d",
                            domain, needed, available));
                    }
                }
            }
            
            // Valida apenas por dificuldade
            if (request.getDifficultyDistribution() != null) {
                for (Map.Entry<QuestionDifficulty, Integer> entry : request.getDifficultyDistribution().entrySet()) {
                    QuestionDifficulty difficulty = entry.getKey();
                    int needed = entry.getValue();
                    long available = questionRepository.countByCertificationAndDifficultyAndActiveTrue(
                            certification, difficulty);
                    
                    if (available < needed) {
                        errors.add(String.format(
                            "Dificuldade '%s': necessário %d, disponível %d",
                            difficulty.name(), needed, available));
                    }
                }
            }
        }
        
        // Se houver erros, lança exceção
        if (!errors.isEmpty()) {
            String errorDetails = String.join("\n", errors);
            String baseMessage = messageSource.getMessage("template.insufficient_questions", null, locale);
            throw new BadRequestException(baseMessage + ":\n" + errorDetails);
        }
        
        log.info("Validação de disponibilidade de questões concluída com sucesso para certificação {}", 
                certification.getTitle());
    }
    
    /**
     * Busca o template ativo de uma certificação
     */
    @Transactional(readOnly = true)
    public ExamTemplate getActiveTemplateForCertification(String certificationId) {
        return templateRepository.findActiveByCertificationId(certificationId)
                .orElseThrow(() -> new BadRequestException(
                    "Nenhum template ativo encontrado para esta certificação. " +
                    "Por favor, contacte o administrador para configurar o exame."));
    }
    
    /**
     * Valida se há questões suficientes para a distribuição desejada
     */
    public TemplateValidationResponse validateTemplateDistribution(ExamTemplateRequest request) {
        // Esta é uma implementação mock que sempre retorna válido
        // Na implementação real, seria necessário consultar o banco de questões
        
        Map<String, Integer> availableQuestions = new HashMap<>();
        // Simular disponibilidade de questões para cada domínio
        request.getDomainDistribution().forEach((domain, count) -> {
            // Assume que temos 2x mais questões do que o necessário para cada domínio
            availableQuestions.put(domain, count * 2);
        });
        
        Map<QuestionDifficulty, Integer> availableDifficulties = new HashMap<>();
        // Simular disponibilidade de questões para cada nível de dificuldade
        request.getDifficultyDistribution().forEach((difficulty, count) -> {
            // Assume que temos 2x mais questões do que o necessário para cada dificuldade
            availableDifficulties.put(difficulty, count * 2);
        });
        
        // Verifica se a soma de questões por domínio e dificuldade corresponde ao total
        int totalByDomain = request.getDomainDistribution().values().stream().mapToInt(Integer::intValue).sum();
        int totalByDifficulty = request.getDifficultyDistribution().values().stream().mapToInt(Integer::intValue).sum();
        
        boolean valid = totalByDomain == request.getTotalQuestions() && 
                       totalByDifficulty == request.getTotalQuestions();
        
        String message = valid ? 
                "Distribuição de questões válida" : 
                "A soma de questões por domínio e dificuldade deve ser igual ao total de questões";
        
        return TemplateValidationResponse.builder()
                .valid(valid)
                .message(message)
                .availableQuestions(availableQuestions)
                .requestedQuestions(request.getDomainDistribution())
                .availableDifficulties(availableDifficulties)
                .requestedDifficulties(request.getDifficultyDistribution())
                .build();
    }
    
    /**
     * Mapeia um template para um DTO de resposta
     */
    private ExamTemplateResponse mapToTemplateResponse(ExamTemplate template) {
    return ExamTemplateResponse.builder()
        .id(template.getId())
        .certificationId(template.getCertification().getId())
        .certificationTitle(template.getCertification().getTitle())
        .name(template.getName())
        .description(template.getDescription())
        .versionNumber(template.getVersionNumber())
        .totalQuestions(template.getTotalQuestions())
        .durationMinutes(template.getDurationMinutes())
        .domainDistribution(template.getDomainDistribution() != null
            ? new java.util.HashMap<>(template.getDomainDistribution())
            : java.util.Collections.emptyMap())
        .difficultyDistribution(template.getDifficultyDistribution() != null
            ? new java.util.HashMap<>(template.getDifficultyDistribution())
            : java.util.Collections.emptyMap())
        .randomizeQuestions(template.getRandomizeQuestions())
        .randomizeOptions(template.getRandomizeOptions())
        .allowReview(template.getAllowReview())
        .allowFlagging(template.getAllowFlagging())
        .maxAttempts(template.getMaxAttempts())
        .active(template.getActive())
        .build();
    }
}
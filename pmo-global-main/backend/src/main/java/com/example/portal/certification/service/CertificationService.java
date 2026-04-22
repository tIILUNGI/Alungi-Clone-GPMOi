package com.example.portal.certification.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.portal.admin.dto.AdminCertificationSettingsRequest;
import com.example.portal.admin.dto.AdminCertificationStatsResponse;
import com.example.portal.certificate.repository.CertificateRepository;
import com.example.portal.certificate.repository.CertificateTemplateRepository;
import com.example.portal.certification.Certification;
import com.example.portal.certification.CertificationDomain;
import com.example.portal.certification.CertificationLevel;
import com.example.portal.certification.dto.CertificationDetailResponse;
import com.example.portal.certification.dto.CertificationRequest;
import com.example.portal.certification.dto.CertificationStatsResponse;
import com.example.portal.certification.dto.CertificationSummaryResponse;
import com.example.portal.certification.dto.DomainDto;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.elearning.repository.ElearningCourseRepository;
import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.repository.AttemptRepository;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.exam.repository.ExamSessionRepository;
import com.example.portal.exam.repository.ExamTemplateRepository;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.question.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Serviço para gerenciamento de certificações
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CertificationService {

    private final CertificationRepository certificationRepository;
    private final AttemptRepository attemptRepository;
    private final QuestionRepository questionRepository;
    private final ExamTemplateRepository examTemplateRepository;
    private final ExamSessionRepository examSessionRepository;
    private final ExamAssignmentRepository examAssignmentRepository;
    private final ElearningCourseRepository elearningCourseRepository;
    private final CertificateRepository certificateRepository;
    private final CertificateTemplateRepository certificateTemplateRepository;

    /**
     * Cria uma nova certificação
     */
    @Transactional
    public CertificationDetailResponse createCertification(CertificationRequest request) {
        // Verifica se já existe certificação com o mesmo código
        if (certificationRepository.existsByCode(request.getCode())) {
            throw new BadRequestException("Já existe uma certificação com o código " + request.getCode());
        }

        // Converte DTO para entidade
        Certification certification = mapToCertification(request);
        
        // Salva a certificação
        certification = certificationRepository.save(certification);
        
        // Retorna DTO com dados completos, sem as estatísticas
        return mapToDetailResponse(certification);
    }

    /**
     * Atualiza uma certificação existente
     */
    @Transactional
    public CertificationDetailResponse updateCertification(String id, CertificationRequest request) {
        // Busca a certificação pelo ID
        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Verifica se o código já existe em outra certificação
        if (!certification.getCode().equals(request.getCode()) && 
                certificationRepository.existsByCode(request.getCode())) {
            throw new BadRequestException("Já existe uma certificação com o código " + request.getCode());
        }
        
        // Atualiza os dados da certificação
        updateCertificationFromRequest(certification, request);
        
        // Salva as alterações
        certification = certificationRepository.save(certification);
        
        // Estatísticas removidas conforme solicitado - serão implementadas futuramente
        
        // Retorna DTO com dados completos
        return mapToDetailResponse(certification);
    }

    /**
     * Atualiza configurações administrativas específicas de uma certificação
     */
    @Transactional
    public CertificationDetailResponse updateAdminCertificationSettings(String id, AdminCertificationSettingsRequest request) {
        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));

        // Determina os novos estados considerando valores atuais e os informados
        boolean newActive = request.getActive() != null ? request.getActive() : certification.getActive();
        boolean newFeatured = request.getFeatured() != null ? request.getFeatured() : certification.getFeatured();
        boolean newVisible = request.getPubliclyVisible() != null ? request.getPubliclyVisible() : certification.getPubliclyVisible();

        // Validações de consistência de estados
        if (newFeatured && !newActive) {
            throw new BadRequestException("Não é possível destacar uma certificação inativa");
        }

        if (newVisible && !newActive) {
            throw new BadRequestException("Não é possível tornar visível uma certificação inativa");
        }

        if (newFeatured && !newVisible) {
            throw new BadRequestException("Não é possível destacar uma certificação que não está visível publicamente");
        }

        // Ajusta estados dependentes quando a certificação é desativada
        if (!newActive) {
            newFeatured = false;
            newVisible = false;
        }

        certification.setActive(newActive);
        certification.setFeatured(newFeatured);
        certification.setPubliclyVisible(newVisible);

        certification = certificationRepository.save(certification);

        log.info("Configurações administrativas atualizadas para certificação {}", certification.getCode());

        return mapToDetailResponse(certification);
    }

    /**
     * Busca uma certificação pelo ID
     */
    @Transactional(readOnly = true)
    public CertificationDetailResponse getCertificationById(String id) {
        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Estatísticas removidas conforme solicitado - serão implementadas futuramente
        return mapToDetailResponse(certification);
    }

    /**
     * Busca uma certificação pelo código
     */
    @Transactional(readOnly = true)
    public CertificationDetailResponse getCertificationByCode(String code) {
        Certification certification = certificationRepository.findByCode(code)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Estatísticas removidas conforme solicitado - serão implementadas futuramente
        return mapToDetailResponse(certification);
    }

    /**
     * Lista todas as certificações com paginação
     */
    @Transactional(readOnly = true)
    public PageResponse<CertificationSummaryResponse> getAllCertifications(Pageable pageable) {
        Page<Certification> page = certificationRepository.findAll(pageable);
        return mapToPageResponse(page);
    }

    /**
     * Lista certificações ativas com paginação
     */
    @Transactional(readOnly = true)
    public PageResponse<CertificationSummaryResponse> getActiveCertifications(Pageable pageable) {
        Page<Certification> page = certificationRepository.findByActiveTrueAndPubliclyVisibleTrue(pageable);
        return mapToPageResponse(page);
    }

    /**
     * Lista certificações em destaque
     */
    @Transactional(readOnly = true)
    public List<CertificationSummaryResponse> getFeaturedCertifications() {
        List<Certification> certifications = certificationRepository.findByActiveTrueAndFeaturedTrue();
        return certifications.stream()
                .map(this::mapToSummaryResponse)
                .collect(Collectors.toList());
    }

    /**
     * Busca certificações por termo de pesquisa
     */
    @Transactional(readOnly = true)
    public PageResponse<CertificationSummaryResponse> searchCertifications(
            String searchTerm, CertificationLevel level, Pageable pageable) {
        
        Page<Certification> page;
        
        if (level == null) {
            if (searchTerm == null || searchTerm.trim().isEmpty()) {
                page = certificationRepository.findByActiveTrueAndPubliclyVisibleTrue(pageable);
            } else {
                page = certificationRepository.searchByTitleOrDescription(searchTerm, pageable);
            }
        } else {
            if (searchTerm == null || searchTerm.trim().isEmpty()) {
                page = certificationRepository.findByActiveTrueAndLevel(level, pageable);
            } else {
                page = certificationRepository.searchByLevelAndTitleOrDescription(level, searchTerm, pageable);
            }
        }
        
        return mapToPageResponse(page);
    }

    /**
     * Lista certificações para administração com filtros e paginação
     */
    @Transactional(readOnly = true)
    public PageResponse<CertificationDetailResponse> getAdminCertifications(
            String searchTerm,
            Boolean active,
            CertificationLevel level,
            Pageable pageable) {

        Specification<Certification> specification = buildAdminCertificationSpecification(searchTerm, active, level);
        Page<Certification> page = certificationRepository.findAll(specification, pageable);

        return mapToDetailPageResponse(page);
    }

    /**
     * Obtém estatísticas administrativas de certificações
     */
    @Transactional(readOnly = true)
    public AdminCertificationStatsResponse getAdminCertificationStats() {
        long totalCertifications = certificationRepository.count();
        long activeCertifications = certificationRepository.countByActiveTrue();
        long inactiveCertifications = certificationRepository.countByActiveFalse();

        Double averagePassingScoreRaw = certificationRepository.findAveragePassingScore();
        BigDecimal averagePassingScore = BigDecimal.valueOf(
                averagePassingScoreRaw != null ? averagePassingScoreRaw : 0.0
        ).setScale(2, RoundingMode.HALF_UP);

        return AdminCertificationStatsResponse.builder()
                .totalCertifications(totalCertifications)
                .activeCertifications(activeCertifications)
                .inactiveCertifications(inactiveCertifications)
                .averagePassingScore(averagePassingScore)
                .build();
    }

    /**
     * Remove uma certificação completamente do sistema (exclusão física)
     */
    @Transactional
    public void deleteCertification(String id) {
        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        
        // Deleta todas as entidades relacionadas em cascata
        // Ordem importa para evitar violações de constraint
        
        // 1. Deleta tentativas de exame (Attempt)
        attemptRepository.deleteAll(
            attemptRepository.findAll().stream()
                .filter(a -> a.getCertification().getId().equals(id))
                .toList()
        );
        
        // 2. Deleta atribuições de exame (ExamAssignment)
        examAssignmentRepository.deleteAll(
            examAssignmentRepository.findAll().stream()
                .filter(a -> a.getCertification().getId().equals(id))
                .toList()
        );
        
        // 3. Deleta sessões de exame (ExamSession)
        examSessionRepository.deleteAll(
            examSessionRepository.findAll().stream()
                .filter(s -> s.getCertification().getId().equals(id))
                .toList()
        );
        
        // 4. Deleta templates de exame (ExamTemplate)
        examTemplateRepository.deleteAll(
            examTemplateRepository.findAll().stream()
                .filter(t -> t.getCertification().getId().equals(id))
                .toList()
        );
        
        // 5. Deleta questões (Question)
        questionRepository.deleteAll(questionRepository.findByCertification(certification));
        
        // 6. Deleta cursos de e-learning (ElearningCourse)
        elearningCourseRepository.deleteAll(
            elearningCourseRepository.findByCertificationId(id)
        );
        
        // 7. Deleta certificados (Certificate)
        certificateRepository.deleteAll(certificateRepository.findByCertification(certification));
        
        // 8. Deleta templates de certificado (CertificateTemplate)
        certificateTemplateRepository.deleteAll(certificateTemplateRepository.findByCertification(certification));
        
        // 9. Deleta a certificação em si
        certificationRepository.delete(certification);
        
        log.info("Certificação {} completamente removida do sistema", certification.getCode());
    }

    /**
     * Mapeia um DTO de requisição para uma entidade Certification
     */
    private Certification mapToCertification(CertificationRequest request) {
        Set<CertificationDomain> domains = null;
        
        if (request.getDomains() != null) {
            domains = request.getDomains().stream()
                    .map(domainDto -> CertificationDomain.builder()
                            .name(domainDto.getName())
                            .weightPercentage(domainDto.getWeightPercentage())
                            .description(domainDto.getDescription())
                            .build())
                    .collect(Collectors.toSet());
        }
        
        return Certification.builder()
                .code(request.getCode())
                .title(request.getTitle())
                .description(request.getDescription())
                .shortDescription(request.getObjectives())
                .prerequisites(request.getPrerequisites())
                .level(request.getLevel())
                .validityYears(request.getValidityYears())
                .passingScore(BigDecimal.valueOf(request.getPassingScore()))
                .domains(domains)
                .active(request.getActive() != null ? request.getActive() : true)
                .featured(request.getFeatured() != null ? request.getFeatured() : false)
                .publiclyVisible(request.getPubliclyVisible() != null ? request.getPubliclyVisible() : true)
                .examOnlyPrice(request.getExamOnlyPrice() != null ? BigDecimal.valueOf(request.getExamOnlyPrice()) : null)
                .examWithTrainingPrice(request.getExamWithTrainingPrice() != null ? BigDecimal.valueOf(request.getExamWithTrainingPrice()) : null)
                .launchDate(request.getLaunchDate() != null ? request.getLaunchDate() : LocalDate.now())
                .retirementDate(request.getRetirementDate())
                .build();
    }

    /**
     * Atualiza uma certificação com dados do DTO
     */
    private void updateCertificationFromRequest(Certification certification, CertificationRequest request) {
        certification.setCode(request.getCode());
        certification.setTitle(request.getTitle());
        certification.setDescription(request.getDescription());
        certification.setShortDescription(request.getObjectives());
        certification.setPrerequisites(request.getPrerequisites());
        certification.setLevel(request.getLevel());
        certification.setValidityYears(request.getValidityYears());
        certification.setPassingScore(BigDecimal.valueOf(request.getPassingScore()));
        
        // Atualiza domínios
        if (request.getDomains() != null) {
            Set<CertificationDomain> domains = request.getDomains().stream()
                    .map(domainDto -> CertificationDomain.builder()
                            .name(domainDto.getName())
                            .weightPercentage(domainDto.getWeightPercentage())
                            .description(domainDto.getDescription())
                            .build())
                    .collect(Collectors.toSet());
            
            certification.setDomains(domains);
        }
        
        if (request.getActive() != null) {
            certification.setActive(request.getActive());
        }
        
        if (request.getFeatured() != null) {
            certification.setFeatured(request.getFeatured());
        }
        
        if (request.getPubliclyVisible() != null) {
            certification.setPubliclyVisible(request.getPubliclyVisible());
        }
        
        if (request.getExamOnlyPrice() != null) {
            certification.setExamOnlyPrice(BigDecimal.valueOf(request.getExamOnlyPrice()));
        }
        
        if (request.getExamWithTrainingPrice() != null) {
            certification.setExamWithTrainingPrice(BigDecimal.valueOf(request.getExamWithTrainingPrice()));
        }

        if (request.getMemberExamOnlyPrice() != null) {
            certification.setMemberExamOnlyPrice(BigDecimal.valueOf(request.getMemberExamOnlyPrice()));
        }

        if (request.getMemberExamWithTrainingPrice() != null) {
            certification.setMemberExamWithTrainingPrice(BigDecimal.valueOf(request.getMemberExamWithTrainingPrice()));
        }
        
        certification.setLaunchDate(request.getLaunchDate());
        certification.setRetirementDate(request.getRetirementDate());
    }

    /**
     * Mapeia uma entidade Certification para um DTO de resposta detalhada
     */
    private CertificationDetailResponse mapToDetailResponse(Certification certification) {
        List<DomainDto> domains = null;
        
        if (certification.getDomains() != null) {
            domains = certification.getDomains().stream()
                    .map(domain -> DomainDto.builder()
                            .name(domain.getName())
                            .weightPercentage(domain.getWeightPercentage().doubleValue())
                            .description(domain.getDescription())
                            .build())
                    .collect(Collectors.toList());
        }
        
        return CertificationDetailResponse.builder()
                .id(certification.getId())
                .code(certification.getCode())
                .title(certification.getTitle())
                .description(certification.getDescription())
                .objectives(certification.getShortDescription())
                .prerequisites(certification.getPrerequisites())
                .level(certification.getLevel())
                .passingScore(certification.getPassingScore().doubleValue())
                .validityYears(certification.getValidityYears())
                .domains(domains)
                .examOnlyPrice(certification.getExamOnlyPrice() != null ? 
                        certification.getExamOnlyPrice().doubleValue() : null)
                .examWithTrainingPrice(certification.getExamWithTrainingPrice() != null ? 
                        certification.getExamWithTrainingPrice().doubleValue() : null)
                .memberExamOnlyPrice(certification.getMemberExamOnlyPrice() != null ?
                        certification.getMemberExamOnlyPrice().doubleValue() : null)
                .memberExamWithTrainingPrice(certification.getMemberExamWithTrainingPrice() != null ?
                        certification.getMemberExamWithTrainingPrice().doubleValue() : null)
                .featured(certification.getFeatured())
                .active(certification.getActive())
                .publiclyVisible(certification.getPubliclyVisible())
                .launchDate(certification.getLaunchDate())
                .retirementDate(certification.getRetirementDate())
                .build();
    }

    /**
     * Mapeia uma entidade Certification para um DTO de resposta resumida
     */
    private CertificationSummaryResponse mapToSummaryResponse(Certification certification) {
        return CertificationSummaryResponse.builder()
                .id(certification.getId())
                .code(certification.getCode())
                .title(certification.getTitle())
                .description(certification.getDescription())
                .prerequisites(certification.getPrerequisites())
                .level(certification.getLevel())
                .passingScore(certification.getPassingScore().doubleValue())
                .validityYears(certification.getValidityYears())
                .examOnlyPrice(certification.getExamOnlyPrice() != null ? 
                        certification.getExamOnlyPrice().doubleValue() : null)
                .examWithTrainingPrice(certification.getExamWithTrainingPrice() != null ? 
                        certification.getExamWithTrainingPrice().doubleValue() : null)
                .memberExamOnlyPrice(certification.getMemberExamOnlyPrice() != null ?
                        certification.getMemberExamOnlyPrice().doubleValue() : null)
                .memberExamWithTrainingPrice(certification.getMemberExamWithTrainingPrice() != null ?
                        certification.getMemberExamWithTrainingPrice().doubleValue() : null)
                .featured(certification.getFeatured())
                .launchDate(certification.getLaunchDate())
                .build();
    }

    /**
     * Mapeia uma página de Certification para PageResponse
     */
    private PageResponse<CertificationSummaryResponse> mapToPageResponse(Page<Certification> page) {
        List<CertificationSummaryResponse> content = page.getContent().stream()
                .map(this::mapToSummaryResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<CertificationSummaryResponse>builder()
                .content(content)
                .number(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .build();
    }

    private PageResponse<CertificationDetailResponse> mapToDetailPageResponse(Page<Certification> page) {
        List<CertificationDetailResponse> content = page.getContent().stream()
                .map(this::mapToDetailResponse)
                .collect(Collectors.toList());

        return PageResponse.<CertificationDetailResponse>builder()
                .content(content)
                .number(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .build();
    }

    private Specification<Certification> buildAdminCertificationSpecification(String searchTerm,
                                                                              Boolean active,
                                                                              CertificationLevel level) {
        Specification<Certification> specification = Specification.where(null);

        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            String likePattern = "%" + searchTerm.trim().toLowerCase() + "%";
            specification = specification.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.or(
                            criteriaBuilder.like(criteriaBuilder.lower(root.get("code")), likePattern),
                            criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), likePattern)
                    )
            );
        }

        if (active != null) {
            specification = specification.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.equal(root.get("active"), active));
        }

        if (level != null) {
            specification = specification.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.equal(root.get("level"), level));
        }

        return specification;
    }
    
    /**
     * Obtém certificações disponíveis para o usuário se candidatar
     * Filtra certificações onde o usuário não possui candidatura ativa (PENDING_APPROVAL, APPROVED, AWAITING_PAYMENT, PAYMENT_CONFIRMED)
     * 
     * @param userId ID do usuário
     * @param pageable Configurações de paginação
     * @return Página de certificações disponíveis
     */
    @Transactional(readOnly = true)
    public PageResponse<CertificationSummaryResponse> getAvailableForApplication(String userId, Pageable pageable) {
        // Busca todas as certificações ativas
        Page<Certification> certificationsPage = certificationRepository.findByActiveTrueAndPubliclyVisibleTrue(pageable);
        
        // Para cada certificação, verifica se o usuário pode se candidatar
        List<CertificationSummaryResponse> availableCertifications = certificationsPage.getContent().stream()
                .filter(cert -> {
                    // Verifica se o usuário tem candidatura ativa para esta certificação
                    // Uma candidatura é considerada ativa se está em um dos seguintes estados:
                    // PENDING_APPROVAL, APPROVED, AWAITING_PAYMENT, PAYMENT_CONFIRMED, ASSIGNED
                    boolean hasActiveApplication = certificationRepository.hasUserActiveApplication(userId, cert.getId());
                    
                    // Retorna true se NÃO tiver candidatura ativa (ou seja, está disponível)
                    return !hasActiveApplication;
                })
                .map(this::mapToSummaryResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(
                availableCertifications,
                certificationsPage.getNumber(),
                certificationsPage.getSize(),
                certificationsPage.getTotalElements(),
                certificationsPage.getTotalPages(),
                certificationsPage.isFirst(),
                certificationsPage.isLast()
        );
    }
    
    /**
     * Obtém estatísticas gerais sobre certificações
     * 
     * @return Objeto contendo estatísticas sobre certificações e usuários certificados
     */
    @Transactional(readOnly = true)
    public CertificationStatsResponse getStats() {
        // Total de certificações
        long totalCertifications = certificationRepository.count();
        
        // Total de certificações ativas
        long activeCertifications = certificationRepository.findByActiveTrueAndPubliclyVisibleTrue().size();
        
        // Total de usuários certificados (usuários distintos que passaram em pelo menos um exame)
        long certifiedUsers = attemptRepository.countDistinctUsersByStatusAndPassed(AttemptStatus.GRADED, true);
        
        return CertificationStatsResponse.builder()
                .totalCertifications(totalCertifications)
                .activeCertifications(activeCertifications)
                .totalCertifiedUsers(certifiedUsers)
                .build();
    }
}
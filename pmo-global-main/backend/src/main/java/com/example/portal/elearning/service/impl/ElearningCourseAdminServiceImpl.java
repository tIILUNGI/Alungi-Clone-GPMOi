package com.example.portal.elearning.service.impl;

import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.elearning.*;
import com.example.portal.elearning.dto.*;
import com.example.portal.elearning.mapper.ElearningMapper;
import com.example.portal.elearning.repository.*;
import com.example.portal.elearning.service.ElearningCourseAdminService;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ElearningCourseAdminServiceImpl implements ElearningCourseAdminService {

    private final ElearningCourseRepository courseRepository;
    private final ElearningModuleRepository moduleRepository;
    private final ElearningLessonRepository lessonRepository;
    private final ElearningCourseProgressRepository courseProgressRepository;
    private final CertificationRepository certificationRepository;

    @Override
    @Transactional(readOnly = true)
    public ElearningCourseStatsResponse getCourseStats() {
        long totalCourses = courseRepository.count();
        long publishedCourses = courseRepository.countByStatus(ElearningCourseStatus.PUBLISHED);
        long archivedCourses = courseRepository.countByStatus(ElearningCourseStatus.ARCHIVED);
        long totalModules = moduleRepository.count();
        long totalLessons = lessonRepository.count();
        long totalLearners = courseProgressRepository.count();
        long activeLearners = courseProgressRepository.countByCompleted(false);

        return ElearningCourseStatsResponse.builder()
                .totalCourses(totalCourses)
                .publishedCourses(publishedCourses)
                .archivedCourses(archivedCourses)
                .totalModules(totalModules)
                .totalLessons(totalLessons)
                .totalLearners(totalLearners)
                .activeLearners(activeLearners)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ElearningCourseSummaryResponse> listCourses(String search,
                                                                    String certificationId,
                                                                    ElearningCourseStatus status,
                                                                    Pageable pageable) {
        Specification<ElearningCourse> specification = buildCourseSpecification(search, certificationId, status);
        Page<ElearningCourse> page = courseRepository.findAll(specification, pageable);
        Page<ElearningCourseSummaryResponse> mapped = page.map(ElearningMapper::toCourseSummary);
        return new PageResponse<>(mapped);
    }

    @Override
    @Transactional(readOnly = true)
    public ElearningCourseDetailResponse getCourseById(String courseId) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));
        return ElearningMapper.toCourseDetail(course);
    }

    @Override
    public ElearningCourseDetailResponse createCourse(ElearningCourseRequest request) {
        ElearningCourse course = new ElearningCourse();
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setStatus(ElearningCourseStatus.DRAFT);
        course.setSequential(request.isSequential());
        
        // Certificação é obrigatória
        Certification certification = certificationRepository.findById(request.getCertificationId())
                .orElseThrow(() -> new NotFoundException("Certificação não encontrada"));
        course.setCertification(certification);
        
        course.setTotalLessons(0);

        ElearningCourse saved = courseRepository.save(course);
        log.info("Curso de e-learning criado: {} (ID: {})", saved.getTitle(), saved.getId());
        ElearningCourse reloaded = courseRepository.findDetailedById(saved.getId()).orElse(saved);
        return ElearningMapper.toCourseDetail(reloaded);
    }

    @Override
    public ElearningCourseDetailResponse updateCourse(String courseId, ElearningCourseUpdateRequest request) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setSequential(request.isSequential());

        ElearningCourse saved = courseRepository.save(course);
        log.info("Curso de e-learning atualizado: {} (ID: {})", saved.getTitle(), saved.getId());
        ElearningCourse reloaded = courseRepository.findDetailedById(saved.getId()).orElse(saved);
        return ElearningMapper.toCourseDetail(reloaded);
    }

    @Override
    public ElearningCourseDetailResponse publishCourse(String courseId) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        if (course.getModules() == null || course.getModules().isEmpty()) {
            throw new BadRequestException("Não é possível publicar um curso sem módulos");
        }
        long totalLessons = course.getModules().stream()
                .mapToLong(module -> module.getLessons() == null ? 0 : module.getLessons().size())
                .sum();
        if (totalLessons == 0) {
            throw new BadRequestException("Não é possível publicar um curso sem lições");
        }

        course.publish();
        updateDerivedFields(course);

        ElearningCourse saved = courseRepository.save(course);
        log.info("Curso publicado: {}", saved.getTitle());
        ElearningCourse reloaded = courseRepository.findDetailedById(saved.getId()).orElse(saved);
        return ElearningMapper.toCourseDetail(reloaded);
    }

    @Override
    public ElearningCourseDetailResponse unpublishCourse(String courseId) {
        ElearningCourse course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        course.unpublish();
        ElearningCourse saved = courseRepository.save(course);
        log.info("Curso despublicado: {}", saved.getTitle());
        ElearningCourse reloaded = courseRepository.findDetailedById(saved.getId()).orElse(saved);
        return ElearningMapper.toCourseDetail(reloaded);
    }

    @Override
    public ElearningCourseDetailResponse archiveCourse(String courseId) {
        ElearningCourse course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        course.archive();
        ElearningCourse saved = courseRepository.save(course);
        log.info("Curso arquivado: {}", saved.getTitle());
        ElearningCourse reloaded = courseRepository.findDetailedById(saved.getId()).orElse(saved);
        return ElearningMapper.toCourseDetail(reloaded);
    }

    @Override
    public void deleteCourse(String courseId) {
        ElearningCourse course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        long learners = courseProgressRepository.countByCourseId(courseId);
        if (learners > 0) {
            throw new BadRequestException("Não é possível remover um curso que possui alunos inscritos");
        }

        log.info("Removendo curso de e-learning {} (ID: {})", course.getTitle(), course.getId());
        courseRepository.delete(course);
    }

    private Specification<ElearningCourse> buildCourseSpecification(String search,
                                                                    String certificationId,
                                                                    ElearningCourseStatus status) {
        return (root, query, criteriaBuilder) -> {
            if (query != null) {
                query.distinct(true);
            }
            Join<ElearningCourse, Certification> certificationJoin = root.join("certification", jakarta.persistence.criteria.JoinType.LEFT);
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(search)) {
                String like = "%" + search.toLowerCase(Locale.ROOT) + "%";
                Predicate titlePredicate = criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), like);
                Predicate certificationTitlePredicate = criteriaBuilder.like(criteriaBuilder.lower(certificationJoin.get("title")), like);
                Predicate certificationCodePredicate = criteriaBuilder.like(criteriaBuilder.lower(certificationJoin.get("code")), like);
                predicates.add(criteriaBuilder.or(titlePredicate, certificationTitlePredicate, certificationCodePredicate));
            }

            if (StringUtils.hasText(certificationId)) {
                predicates.add(criteriaBuilder.equal(certificationJoin.get("id"), certificationId));
            }

            if (status != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), status));
            }

            if (predicates.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    // Module Management
    @Override
    public ElearningModuleResponse createModule(String courseId, ElearningModuleRequest request) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = new ElearningModule();
        module.setCourse(course);
        module.setTitle(request.getTitle());
        module.setDescription(request.getDescription());
        module.setDisplayOrder(course.getModules().size() + 1);

        course.addModule(module);
        updateDerivedFields(course);
        courseRepository.save(course);
        
        return ElearningMapper.toModuleResponse(module);
    }

    @Override
    public ElearningModuleResponse updateModule(String courseId, String moduleId, ElearningModuleRequest request) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Módulo de e-learning não encontrado"));

        if (!module.getCourse().getId().equals(course.getId())) {
            throw new BadRequestException("Módulo não pertence ao curso informado");
        }

        module.setTitle(request.getTitle());
        module.setDescription(request.getDescription());
        if (request.getDisplayOrder() != null && request.getDisplayOrder() > 0) {
            module.setDisplayOrder(request.getDisplayOrder());
        }

        ElearningModule saved = moduleRepository.save(module);
        return ElearningMapper.toModuleResponse(saved);
    }

    @Override
    public void deleteModule(String courseId, String moduleId) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Módulo de e-learning não encontrado"));

        if (!module.getCourse().getId().equals(course.getId())) {
            throw new BadRequestException("Módulo não pertence ao curso informado");
        }

        course.removeModule(module);
        courseRepository.save(course);
        updateDerivedFields(course);
        courseRepository.save(course);
    }

    @Override
    public ElearningCourseDetailResponse reorderModules(String courseId, List<String> moduleIds) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        if (moduleIds == null || moduleIds.isEmpty()) {
            return ElearningMapper.toCourseDetail(course);
        }

        Map<String, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < moduleIds.size(); i++) {
            orderMap.put(moduleIds.get(i), i + 1);
        }

        for (ElearningModule module : course.getModules()) {
            if (orderMap.containsKey(module.getId())) {
                module.setDisplayOrder(orderMap.get(module.getId()));
            }
        }

        course.getModules().sort(java.util.Comparator.comparingInt(ElearningModule::getDisplayOrder));
        courseRepository.save(course);

        ElearningCourse reloaded = courseRepository.findDetailedById(courseId).orElse(course);
        return ElearningMapper.toCourseDetail(reloaded);
    }

    // Lesson Management
    @Override
    public ElearningLessonResponse createLesson(String courseId, String moduleId, ElearningLessonRequest request) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Módulo de e-learning não encontrado"));

        if (!module.getCourse().getId().equals(course.getId())) {
            throw new BadRequestException("Módulo não pertence ao curso informado");
        }

        Integer currentMaxOrder = lessonRepository.findMaxDisplayOrderByModuleId(moduleId);
        int nextOrder = (currentMaxOrder != null ? currentMaxOrder : 0) + 1;

        ElearningLesson lesson = new ElearningLesson();
        lesson.setModule(module);
        lesson.setTitle(request.getTitle());
        lesson.setDescription(request.getDescription());
        lesson.setLessonType(request.getLessonType());
        lesson.setContentUrl(request.getContentUrl());
        lesson.setDisplayOrder(nextOrder);
        lesson.setRequired(request.getRequired() != null ? request.getRequired() : true);

        ElearningLesson savedLesson = lessonRepository.save(lesson);

        if (module.getLessons() != null && module.getLessons().stream().noneMatch(existing -> existing.getId().equals(savedLesson.getId()))) {
            module.getLessons().add(savedLesson);
        }

        updateDerivedFields(course);
        courseRepository.save(course);

        return ElearningMapper.toLessonResponse(savedLesson);
    }

    @Override
    public ElearningLessonResponse updateLesson(String courseId, String moduleId, String lessonId, ElearningLessonUpdateRequest request) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Módulo de e-learning não encontrado"));

        ElearningLesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lição de e-learning não encontrada"));

        if (!module.getCourse().getId().equals(course.getId())) {
            throw new BadRequestException("Módulo não pertence ao curso informado");
        }

        if (!lesson.getModule().getId().equals(module.getId())) {
            throw new BadRequestException("Lição não pertence ao módulo informado");
        }

        // Atualizar apenas campos editáveis
        lesson.setTitle(request.getTitle());
        lesson.setDescription(request.getDescription());
        lesson.setRequired(request.getRequired() != null ? request.getRequired() : lesson.isRequired());

        ElearningLesson saved = lessonRepository.save(lesson);
        return ElearningMapper.toLessonResponse(saved);
    }

    @Override
    public void deleteLesson(String courseId, String moduleId, String lessonId) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Módulo de e-learning não encontrado"));

        ElearningLesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lição de e-learning não encontrada"));

        if (!module.getCourse().getId().equals(course.getId())) {
            throw new BadRequestException("Módulo não pertence ao curso informado");
        }

        if (!lesson.getModule().getId().equals(module.getId())) {
            throw new BadRequestException("Lição não pertence ao módulo informado");
        }

        module.removeLesson(lesson);
        moduleRepository.save(module);
        updateDerivedFields(course);
        courseRepository.save(course);
    }

    @Override
    public ElearningModuleResponse reorderLessons(String courseId, String moduleId, List<String> lessonIds) {
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));

        ElearningModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Módulo de e-learning não encontrado"));

        if (!module.getCourse().getId().equals(course.getId())) {
            throw new BadRequestException("Módulo não pertence ao curso informado");
        }

        if (lessonIds == null || lessonIds.isEmpty()) {
            return ElearningMapper.toModuleResponse(module);
        }

        Map<String, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < lessonIds.size(); i++) {
            orderMap.put(lessonIds.get(i), i + 1);
        }

        for (ElearningLesson lesson : module.getLessons()) {
            if (orderMap.containsKey(lesson.getId())) {
                lesson.setDisplayOrder(orderMap.get(lesson.getId()));
            }
        }

        module.getLessons().sort(java.util.Comparator.comparingInt(ElearningLesson::getDisplayOrder));
        moduleRepository.save(module);

        ElearningModule reloaded = moduleRepository.findById(moduleId).orElse(module);
        return ElearningMapper.toModuleResponse(reloaded);
    }

    private void updateDerivedFields(ElearningCourse course) {
        int totalLessons = course.getModules() == null ? 0 : course.getModules().stream()
                .mapToInt(module -> module.getLessons() == null ? 0 : module.getLessons().size())
                .sum();
        course.setTotalLessons(totalLessons);

        if (course.getEstimatedMinutes() == null) {
            int totalMinutes = course.getModules() == null ? 0 : course.getModules().stream()
                    .mapToInt(module -> module.getLessons() == null ? 0 : module.getLessons().stream()
                            .mapToInt(lesson -> lesson.getEstimatedMinutes() != null ? lesson.getEstimatedMinutes() : 0)
                            .sum())
                    .sum();
            course.setEstimatedMinutes(totalMinutes == 0 ? null : totalMinutes);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ElearningLesson> getLessonById(String lessonId) {
        return lessonRepository.findById(lessonId);
    }
    
    @Override
    public void updateLesson(ElearningLesson lesson) {
        lessonRepository.save(lesson);
    }
}

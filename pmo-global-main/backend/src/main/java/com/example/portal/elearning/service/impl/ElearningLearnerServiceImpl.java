package com.example.portal.elearning.service.impl;

import com.example.portal.elearning.*;
import com.example.portal.elearning.dto.*;
import com.example.portal.elearning.mapper.ElearningMapper;
import com.example.portal.elearning.repository.*;
import com.example.portal.elearning.service.ElearningAccessService;
import com.example.portal.elearning.service.ElearningLearnerService;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.ForbiddenException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ElearningLearnerServiceImpl implements ElearningLearnerService {

    private final ElearningCourseRepository courseRepository;
    private final ElearningCourseProgressRepository courseProgressRepository;
    private final ElearningLessonRepository lessonRepository;
    private final ElearningLessonProgressRepository lessonProgressRepository;
    private final ElearningLessonNoteRepository lessonNoteRepository;
    private final UserRepository userRepository;
    private final ElearningAccessService accessService;

    @Override
    @Transactional(readOnly = true)
    public List<ElearningLearnerCourseSummaryResponse> listLearnerCourses(String userId) {
        validateUserId(userId);
        List<ElearningCourse> publishedCourses = courseRepository.findByStatus(ElearningCourseStatus.PUBLISHED);
        List<ElearningLearnerCourseSummaryResponse> responses = new ArrayList<>();

        for (ElearningCourse course : publishedCourses) {
            if (!accessService.userHasCourseAccess(userId, course)) {
                continue;
            }
            ElearningCourseProgress progress = courseProgressRepository
                    .findByUserIdAndCourseId(userId, course.getId())
                    .orElse(null);
            responses.add(ElearningMapper.toLearnerCourseSummary(course, progress));
        }

        responses.sort(Comparator.comparing(ElearningLearnerCourseSummaryResponse::getLastAccessedAt,
                Comparator.nullsLast(Comparator.reverseOrder())));
        return responses;
    }

    @Override
    @Transactional(readOnly = true)
    public ElearningLearnerCourseResponse getLearnerCourse(String courseId, String userId) {
        validateUserId(userId);
        ElearningCourse course = courseRepository.findDetailedById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));
        accessService.assertUserHasCourseAccess(userId, course);

        ElearningCourseProgress progress = courseProgressRepository
                .findDetailedByUserIdAndCourseId(userId, courseId)
                .orElseGet(() -> initializeCourseProgress(course, userId));

        Map<String, ElearningLessonProgress> progressByLesson = buildProgressMap(progress);
        Map<String, ElearningLessonNote> notesByLesson = buildNotesMap(course, userId);

        progress.setLastAccessedAt(Instant.now());
        courseProgressRepository.save(progress);

        return ElearningMapper.toLearnerCourseResponse(course, progress, progressByLesson, notesByLesson);
    }

    @Override
    @Transactional(readOnly = true)
    public ElearningCourseProgressResponse getCourseProgress(String courseId, String userId) {
        validateUserId(userId);
        ElearningCourse course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso de e-learning não encontrado"));
        accessService.assertUserHasCourseAccess(userId, course);

        ElearningCourseProgress progress = courseProgressRepository
                .findDetailedByUserIdAndCourseId(userId, courseId)
                .orElseGet(() -> initializeCourseProgress(course, userId));

        progress.setLastAccessedAt(Instant.now());
        courseProgressRepository.save(progress);

        return ElearningMapper.toCourseProgressResponse(progress);
    }

    @Override
    public ElearningLessonProgressResponse updateLessonProgress(String userId, ElearningLessonProgressRequest request) {
        validateUserId(userId);
        if (!StringUtils.hasText(request.getLessonId())) {
            throw new BadRequestException("A lição informada é inválida");
        }

        ElearningLesson lesson = lessonRepository.findById(request.getLessonId())
                .orElseThrow(() -> new NotFoundException("Lição não encontrada"));
        ElearningCourse course = lesson.getModule().getCourse();
        accessService.assertUserHasCourseAccess(userId, course);

        // Validar sequência se curso é sequencial
        if (course.isSequential()) {
            validateSequentialLessonAccess(userId, lesson, course);
        }

        ElearningCourseProgress courseProgress = courseProgressRepository
                .findDetailedByUserIdAndCourseId(userId, course.getId())
                .orElseGet(() -> initializeCourseProgress(course, userId));

        ElearningLessonProgress lessonProgress = lessonProgressRepository
                .findByUserIdAndLessonId(userId, lesson.getId())
                .orElseGet(() -> createLessonProgress(userId, lesson, courseProgress));

        int progressPercent = request.getProgressPercent() != null ? request.getProgressPercent() : 0;
        progressPercent = Math.min(100, Math.max(0, progressPercent));
        long timeSpent = request.getTimeSpentSeconds() != null ? request.getTimeSpentSeconds() : 0;
        if (timeSpent < 0) {
            timeSpent = 0;
        }
        boolean markCompleted = Boolean.TRUE.equals(request.getMarkCompleted());

        lessonProgress.registerProgress(progressPercent, timeSpent, markCompleted);
        lessonProgressRepository.save(lessonProgress);

        recomputeCourseProgress(courseProgress);
        courseProgressRepository.save(courseProgress);

        log.debug("Atualizado progresso da lição {} para usuário {}: {}%", lesson.getId(), userId, lessonProgress.getProgressPercent());
        return ElearningMapper.toLessonProgressResponse(lessonProgress);
    }

    @Override
    public ElearningLessonNoteResponse upsertLessonNote(String userId, ElearningLessonNoteRequest request) {
        validateUserId(userId);
        if (!StringUtils.hasText(request.getLessonId())) {
            throw new BadRequestException("A lição informada é inválida");
        }

        ElearningLesson lesson = lessonRepository.findById(request.getLessonId())
                .orElseThrow(() -> new NotFoundException("Lição não encontrada"));
        ElearningCourse course = lesson.getModule().getCourse();
        accessService.assertUserHasCourseAccess(userId, course);

        ElearningLessonNote note = lessonNoteRepository.findActiveByUserIdAndLessonId(userId, lesson.getId())
                .orElseGet(() -> createLessonNote(userId, lesson));

        note.setContent(request.getContent());
        lessonNoteRepository.save(note);
        log.debug("Atualizada nota da lição {} para usuário {}", lesson.getId(), userId);
        return ElearningMapper.toLessonNoteResponse(note);
    }

    @Override
    public void deleteLessonNote(String userId, String noteId) {
        validateUserId(userId);
        ElearningLessonNote note = lessonNoteRepository.findById(noteId)
                .orElseThrow(() -> new NotFoundException("Nota não encontrada"));

        if (note.isDeleted()) {
            return;
        }

        ElearningLesson lesson = note.getLesson();
        ElearningCourse course = lesson.getModule().getCourse();
        accessService.assertUserHasCourseAccess(userId, course);

        if (!Objects.equals(note.getUser().getId(), userId)) {
            throw new ForbiddenException("Não é possível remover uma nota de outro utilizador");
        }

        note.softDelete();
        lessonNoteRepository.save(note);
        log.debug("Nota {} marcada como removida pelo utilizador {}", noteId, userId);
    }

    private void validateUserId(String userId) {
        if (!StringUtils.hasText(userId)) {
            throw new BadRequestException("Utilizador inválido");
        }
    }

    private ElearningCourseProgress initializeCourseProgress(ElearningCourse course, String userId) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException("Utilizador não encontrado"));

    ElearningCourseProgress progress = ElearningCourseProgress.builder()
        .course(course)
        .user(user)
                .progressPercent(0)
                .completedLessons(0)
        .totalLessons(course != null && course.getId() != null
            ? Math.toIntExact(lessonRepository.countByModuleCourseId(course.getId()))
            : (course != null && course.getTotalLessons() != null ? course.getTotalLessons() : 0))
                .completed(false)
        .lastAccessedAt(Instant.now())
        .totalTimeSpentSeconds(0L)
                .build();
        return courseProgressRepository.save(progress);
    }

    private Map<String, ElearningLessonProgress> buildProgressMap(ElearningCourseProgress courseProgress) {
        if (courseProgress.getLessonProgresses() == null) {
            return Map.of();
        }
        return courseProgress.getLessonProgresses().stream()
                .filter(lp -> lp.getLesson() != null)
                .collect(Collectors.toMap(lp -> lp.getLesson().getId(), lp -> lp));
    }

    private Map<String, ElearningLessonNote> buildNotesMap(ElearningCourse course, String userId) {
        List<ElearningLessonNote> notes = lessonNoteRepository.findActiveByUserId(userId);
        return notes.stream()
                .filter(note -> note.getLesson() != null && Objects.equals(note.getLesson().getModule().getCourse().getId(), course.getId()))
                .collect(Collectors.toMap(note -> note.getLesson().getId(), note -> note, (existing, replacement) -> replacement));
    }

    private ElearningLessonProgress createLessonProgress(String userId,
                                                         ElearningLesson lesson,
                                                         ElearningCourseProgress courseProgress) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException("Utilizador não encontrado"));
        ElearningLessonProgress progress = ElearningLessonProgress.builder()
        .user(user)
                .lesson(lesson)
                .courseProgress(courseProgress)
                .status(ElearningLessonProgressStatus.NOT_STARTED)
                .progressPercent(0)
                .build();
        return lessonProgressRepository.save(progress);
    }

    private ElearningLessonNote createLessonNote(String userId, ElearningLesson lesson) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException("Utilizador não encontrado"));
        ElearningLessonNote note = ElearningLessonNote.builder()
        .user(user)
                .lesson(lesson)
                .content("")
                .build();
        return lessonNoteRepository.save(note);
    }

    private void recomputeCourseProgress(ElearningCourseProgress courseProgress) {
        List<ElearningLessonProgress> lessonProgresses = lessonProgressRepository
                .findByCourseProgressId(courseProgress.getId());

        int totalLessons = 0;
        ElearningCourse course = courseProgress.getCourse();
        if (course != null && course.getId() != null) {
            totalLessons = Math.toIntExact(lessonRepository.countByModuleCourseId(course.getId()));
        } else if (courseProgress.getTotalLessons() != null) {
            totalLessons = courseProgress.getTotalLessons();
        }
        int completed = 0;
        long totalTime = 0;
        for (ElearningLessonProgress progress : lessonProgresses) {
            if (progress.getTimeSpentSeconds() != null) {
                totalTime += progress.getTimeSpentSeconds();
            }
            if (progress.getStatus() == ElearningLessonProgressStatus.COMPLETED) {
                completed++;
            }
        }

        courseProgress.setCompletedLessons(completed);
        courseProgress.setTotalLessons(totalLessons);
        if (totalLessons > 0) {
            int percent = Math.min(100, Math.round((completed * 100f) / totalLessons));
            courseProgress.setProgressPercent(percent);
            if (percent >= 100) {
                if (!courseProgress.isCompleted()) {
                    courseProgress.setCompleted(true);
                    courseProgress.setCompletedAt(java.time.Instant.now());
                }
            } else {
                courseProgress.setCompleted(false);
                courseProgress.setCompletedAt(null);
            }
        } else {
            courseProgress.setProgressPercent(0);
            courseProgress.setCompleted(false);
            courseProgress.setCompletedAt(null);
        }
        courseProgress.setTotalTimeSpentSeconds(totalTime);
        courseProgress.setLastAccessedAt(java.time.Instant.now());
    }

    /**
     * Valida se o user pode acessar a lição em um curso sequencial
     * Em cursos sequenciais, só pode acessar se:
     * 1. É a primeira lição do curso, OU
     * 2. A lição anterior foi completada
     */
    private void validateSequentialLessonAccess(String userId, ElearningLesson lesson, ElearningCourse course) {
        if (!lesson.isRequired()) {
            // Lições opcionais não bloqueiam sequência
            return;
        }

        // Encontra a lição anterior (última lição da ordem de exibição)
        ElearningLesson previousLesson = findPreviousLesson(lesson);
        
        if (previousLesson == null) {
            // É a primeira lição, sempre permitido
            return;
        }

        // Verifica se lição anterior foi completada
        ElearningLessonProgress previousProgress = lessonProgressRepository
                .findByUserIdAndLessonId(userId, previousLesson.getId())
                .orElse(null);

        if (previousProgress == null || previousProgress.getStatus() != ElearningLessonProgressStatus.COMPLETED) {
            throw new ForbiddenException(
                "Para acessar esta lição, você deve completar a lição anterior: " + previousLesson.getTitle()
            );
        }
    }

    /**
     * Encontra a lição anterior na sequência do curso
     */
    private ElearningLesson findPreviousLesson(ElearningLesson currentLesson) {
        ElearningModule module = currentLesson.getModule();
        if (module == null) {
            return null;
        }

        // Pega todas as lições do módulo, ordenadas por displayOrder
        List<ElearningLesson> moduleLessons = lessonRepository
                .findByModuleId(module.getId()).stream()
                .sorted(Comparator.comparingInt(l -> l.getDisplayOrder() != null ? l.getDisplayOrder() : Integer.MAX_VALUE))
                .collect(Collectors.toList());

        // Encontra índice da lição atual
        int currentIndex = -1;
        for (int i = 0; i < moduleLessons.size(); i++) {
            if (moduleLessons.get(i).getId().equals(currentLesson.getId())) {
                currentIndex = i;
                break;
            }
        }

        // Se não é a primeira lição do módulo, retorna anterior do módulo
        if (currentIndex > 0) {
            return moduleLessons.get(currentIndex - 1);
        }

        // Se é a primeira do módulo, busca última lição do módulo anterior
        ElearningCourse course = module.getCourse();
        List<ElearningModule> courseModules = course.getModules().stream()
                .sorted(Comparator.comparingInt(m -> m.getDisplayOrder() != null ? m.getDisplayOrder() : Integer.MAX_VALUE))
                .collect(Collectors.toList());

        int moduleIndex = -1;
        for (int i = 0; i < courseModules.size(); i++) {
            if (courseModules.get(i).getId().equals(module.getId())) {
                moduleIndex = i;
                break;
            }
        }

        // Se é o primeiro módulo, não tem lição anterior
        if (moduleIndex <= 0) {
            return null;
        }

        // Retorna última lição do módulo anterior
        ElearningModule previousModule = courseModules.get(moduleIndex - 1);
        List<ElearningLesson> previousModuleLessons = lessonRepository
                .findByModuleId(previousModule.getId()).stream()
                .sorted(Comparator.comparingInt(l -> l.getDisplayOrder() != null ? l.getDisplayOrder() : Integer.MAX_VALUE))
                .collect(Collectors.toList());

        if (!previousModuleLessons.isEmpty()) {
            return previousModuleLessons.get(previousModuleLessons.size() - 1);
        }

        return null;
    }
}

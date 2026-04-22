package com.example.portal.elearning.api.learner;

import com.example.portal.elearning.dto.*;
import com.example.portal.elearning.service.ElearningLearnerService;
import com.example.portal.security.CurrentUser;
import com.example.portal.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elearning")
@RequiredArgsConstructor
@PreAuthorize("hasRole('USER')")
@Tag(name = "Learner - E-learning", description = "Consumo de cursos pelos alunos")
public class ElearningLearnerController {

    private final ElearningLearnerService learnerService;

    @GetMapping("/courses")
    @Operation(summary = "Listar cursos do aluno", description = "Cursos disponíveis para o aluno atual")
    public List<ElearningLearnerCourseSummaryResponse> listLearnerCourses(@CurrentUser UserPrincipal user) {
        return learnerService.listLearnerCourses(user.getId());
    }

    @GetMapping("/courses/{courseId}")
    @Operation(summary = "Detalhe do curso", description = "Obtém o curso completo com progresso")
    public ElearningLearnerCourseResponse getCourse(@PathVariable String courseId,
                                                    @CurrentUser UserPrincipal user) {
        return learnerService.getLearnerCourse(courseId, user.getId());
    }

    @GetMapping("/courses/{courseId}/progress")
    @Operation(summary = "Progresso do curso", description = "Obtém o progresso consolidado do curso")
    public ElearningCourseProgressResponse getCourseProgress(@PathVariable String courseId,
                                                             @CurrentUser UserPrincipal user) {
        return learnerService.getCourseProgress(courseId, user.getId());
    }

    @PostMapping("/lessons/progress")
    @Operation(summary = "Atualizar progresso da lição")
    public ElearningLessonProgressResponse updateLessonProgress(@CurrentUser UserPrincipal user,
                                                                @Valid @RequestBody ElearningLessonProgressRequest request) {
        return learnerService.updateLessonProgress(user.getId(), request);
    }

    @PostMapping("/lessons/notes")
    @Operation(summary = "Guardar nota da lição")
    public ElearningLessonNoteResponse upsertLessonNote(@CurrentUser UserPrincipal user,
                                                        @Valid @RequestBody ElearningLessonNoteRequest request) {
        return learnerService.upsertLessonNote(user.getId(), request);
    }

    @DeleteMapping("/lessons/notes/{noteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover nota da lição")
    public void deleteLessonNote(@CurrentUser UserPrincipal user,
                                 @PathVariable String noteId) {
        learnerService.deleteLessonNote(user.getId(), noteId);
    }
}

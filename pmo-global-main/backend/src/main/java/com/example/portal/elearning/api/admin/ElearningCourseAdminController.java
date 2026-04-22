package com.example.portal.elearning.api.admin;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.elearning.ElearningCourseStatus;
import com.example.portal.elearning.dto.*;
import com.example.portal.elearning.service.ElearningCourseAdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/elearning/courses")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - E-learning", description = "Gestão administrativa de cursos de e-learning")
public class ElearningCourseAdminController {

    private final ElearningCourseAdminService courseAdminService;

    @GetMapping("/stats")
    @Operation(summary = "Estatísticas de cursos", description = "Obtém estatísticas agregadas dos cursos de e-learning")
    public ElearningCourseStatsResponse getStats() {
        return courseAdminService.getCourseStats();
    }

    @GetMapping
    @Operation(summary = "Listar cursos", description = "Lista cursos com filtros e paginação")
    public PageResponse<ElearningCourseSummaryResponse> listCourses(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String certificationId,
            @RequestParam(required = false) ElearningCourseStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sort) {

        Pageable pageable = resolvePageable(page, size, sort);
        return courseAdminService.listCourses(search, certificationId, status, pageable);
    }

    @GetMapping("/{courseId}")
    @Operation(summary = "Obter curso", description = "Obtém os detalhes de um curso")
    public ElearningCourseDetailResponse getCourse(@PathVariable String courseId) {
        return courseAdminService.getCourseById(courseId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar curso", description = "Cria um novo curso de e-learning")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Curso criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(schema = @Schema(implementation = com.example.portal.common.error.ApiError.class)))
    })
    public ElearningCourseDetailResponse createCourse(@Valid @RequestBody ElearningCourseRequest request) {
        return courseAdminService.createCourse(request);
    }

    @PutMapping("/{courseId}")
    @Operation(summary = "Atualizar curso", description = "Atualiza um curso existente")
    public ElearningCourseDetailResponse updateCourse(@PathVariable String courseId,
                                                      @Valid @RequestBody ElearningCourseUpdateRequest request) {
        return courseAdminService.updateCourse(courseId, request);
    }

    @PostMapping("/{courseId}/publish")
    @Operation(summary = "Publicar curso", description = "Publica um curso para os alunos")
    public ElearningCourseDetailResponse publishCourse(@PathVariable String courseId) {
        return courseAdminService.publishCourse(courseId);
    }

    @PostMapping("/{courseId}/unpublish")
    @Operation(summary = "Despublicar curso", description = "Retira um curso do catálogo público")
    public ElearningCourseDetailResponse unpublishCourse(@PathVariable String courseId) {
        return courseAdminService.unpublishCourse(courseId);
    }

    @PostMapping("/{courseId}/archive")
    @Operation(summary = "Arquivar curso", description = "Arquiva permanentemente um curso")
    public ElearningCourseDetailResponse archiveCourse(@PathVariable String courseId) {
        return courseAdminService.archiveCourse(courseId);
    }

    @DeleteMapping("/{courseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover curso", description = "Remove um curso sem alunos ativos")
    public void deleteCourse(@PathVariable String courseId) {
        courseAdminService.deleteCourse(courseId);
    }

    // Module Management
    @PostMapping("/{courseId}/modules")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar módulo", description = "Adiciona um novo módulo ao curso")
    public ElearningModuleResponse createModule(@PathVariable String courseId, 
                                               @Valid @RequestBody ElearningModuleRequest request) {
        return courseAdminService.createModule(courseId, request);
    }

    @PutMapping("/{courseId}/modules/{moduleId}")
    @Operation(summary = "Atualizar módulo", description = "Atualiza um módulo existente")
    public ElearningModuleResponse updateModule(@PathVariable String courseId,
                                               @PathVariable String moduleId,
                                               @Valid @RequestBody ElearningModuleRequest request) {
        return courseAdminService.updateModule(courseId, moduleId, request);
    }

    @DeleteMapping("/{courseId}/modules/{moduleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover módulo", description = "Remove um módulo do curso")
    public void deleteModule(@PathVariable String courseId, @PathVariable String moduleId) {
        courseAdminService.deleteModule(courseId, moduleId);
    }

    @PostMapping("/{courseId}/modules/reorder")
    @Operation(summary = "Reordenar módulos", description = "Reordena módulos por IDs")
    public ElearningCourseDetailResponse reorderModules(@PathVariable String courseId,
                                                       @RequestBody List<String> moduleIds) {
        return courseAdminService.reorderModules(courseId, moduleIds);
    }

    // Lesson Management
    @PostMapping("/{courseId}/modules/{moduleId}/lessons")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar lição", description = "Adiciona uma nova lição ao módulo")
    public ElearningLessonResponse createLesson(@PathVariable String courseId,
                                               @PathVariable String moduleId,
                                               @Valid @RequestBody ElearningLessonRequest request) {
        return courseAdminService.createLesson(courseId, moduleId, request);
    }

    @PutMapping("/{courseId}/modules/{moduleId}/lessons/{lessonId}")
    @Operation(summary = "Atualizar lição", description = "Atualiza uma lição existente")
    public ElearningLessonResponse updateLesson(@PathVariable String courseId,
                                               @PathVariable String moduleId,
                                               @PathVariable String lessonId,
                                               @Valid @RequestBody ElearningLessonUpdateRequest request) {
        return courseAdminService.updateLesson(courseId, moduleId, lessonId, request);
    }

    @DeleteMapping("/{courseId}/modules/{moduleId}/lessons/{lessonId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover lição", description = "Remove uma lição do módulo")
    public void deleteLesson(@PathVariable String courseId,
                            @PathVariable String moduleId,
                            @PathVariable String lessonId) {
        courseAdminService.deleteLesson(courseId, moduleId, lessonId);
    }

    @PostMapping("/{courseId}/modules/{moduleId}/lessons/reorder")
    @Operation(summary = "Reordenar lições", description = "Reordena lições por IDs")
    public ElearningModuleResponse reorderLessons(@PathVariable String courseId,
                                                 @PathVariable String moduleId,
                                                 @RequestBody List<String> lessonIds) {
        return courseAdminService.reorderLessons(courseId, moduleId, lessonIds);
    }

    private Pageable resolvePageable(int page, int size, String sort) {
        Sort.Direction direction = Sort.Direction.DESC;
        String property = "createdAt";

        if (sort != null && !sort.isBlank()) {
            String[] parts = sort.split(",");
            if (parts.length > 0 && !parts[0].isBlank()) {
                property = parts[0].trim();
            }
            if (parts.length > 1) {
                direction = Sort.Direction.fromOptionalString(parts[1]).orElse(Sort.Direction.DESC);
            }
        }
        return PageRequest.of(page, size, Sort.by(direction, property));
    }
}

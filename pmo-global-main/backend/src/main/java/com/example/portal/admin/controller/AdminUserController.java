package com.example.portal.admin.controller;

import com.example.portal.admin.dto.*;
import com.example.portal.admin.service.AdminUserService;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.common.error.ApiError;
import com.example.portal.user.UserRole;
import com.example.portal.user.dto.UserProfileDtos.UserProfileResponse;
import com.example.portal.user.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

/**
 * Controller para gerenciamento administrativo de usuários
 */
@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - Users", description = "Operações de gerenciamento de usuários")
@RequiredArgsConstructor
@Slf4j
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final UserProfileService userProfileService;

    @GetMapping("/paged")
    @Operation(
        summary = "Lista usuários com paginação",
        description = "Busca usuários com filtros opcionais e paginação",
        responses = {
            @ApiResponse(responseCode = "200", description = "Usuários encontrados com sucesso"),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<PageResponse<UserResponse>> getUsersPaged(
            @Parameter(description = "Busca por nome ou email")
            @RequestParam(required = false) String q,
            
            @Parameter(description = "Filtrar por role")
            @RequestParam(required = false) UserRole role,
            
            @Parameter(description = "Data inicial (ISO format)")
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
            
            @Parameter(description = "Data final (ISO format)")
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to,
            
            @Parameter(description = "Número da página (inicia em 0)")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Tamanho da página")
            @RequestParam(defaultValue = "50") int size,
            
            @Parameter(description = "Campo para ordenação (formato: campo,direção)")
            @RequestParam(required = false) String sort
    ) {
        log.debug("Requisição para listar usuários - page: {}, size: {}, query: {}", page, size, q);
        
        // Parse do parâmetro sort que vem no formato "campo,direção"
        String sortField = "createdAt";
        String sortDirection = "desc";
        
        if (sort != null && !sort.isEmpty()) {
            String[] sortParts = sort.split(",");
            if (sortParts.length >= 1) {
                sortField = sortParts[0].trim();
            }
            if (sortParts.length >= 2) {
                sortDirection = sortParts[1].trim();
            }
        }
        
        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortField));
        
        PageResponse<UserResponse> users = adminUserService.getUsersPaged(q, role, from, to, pageable);
        
        return ResponseEntity.ok(users);
    }

    @GetMapping
    @Operation(
        summary = "Lista todos os usuários",
        description = "Retorna lista completa de usuários ativos (para estatísticas)",
        responses = {
            @ApiResponse(responseCode = "200", description = "Lista de usuários"),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        log.debug("Requisição para listar todos os usuários");
        
        List<UserResponse> users = adminUserService.getAllUsers();
        
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    @Operation(
        summary = "Obtém detalhes de um usuário",
        description = "Retorna informações detalhadas de um usuário específico",
        responses = {
            @ApiResponse(responseCode = "200", description = "Detalhes do usuário"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserResponse> getUserDetails(
            @Parameter(description = "ID do usuário")
            @PathVariable String userId
    ) {
        log.debug("Requisição para obter detalhes do usuário: {}", userId);
        
        UserResponse user = adminUserService.getUserDetails(userId);
        
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}/profile")
    @Operation(
        summary = "Obtém perfil completo do usuário",
        description = "Retorna todas as informações de perfil preenchidas pelo usuário",
        responses = {
            @ApiResponse(responseCode = "200", description = "Perfil encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "403", description = "Acesso negado",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserProfileResponse> getUserProfile(
            @Parameter(description = "ID do usuário")
            @PathVariable String userId
    ) {
        log.debug("Requisição para obter perfil detalhado do usuário: {}", userId);

        UserProfileResponse profile = userProfileService.getUserProfile(userId);

        return ResponseEntity.ok(profile);
    }

    @PatchMapping("/{userId}/lock")
    @Operation(
        summary = "Bloqueia/desbloqueia usuário",
        description = "Altera o status de bloqueio de um usuário",
        responses = {
            @ApiResponse(responseCode = "200", description = "Status alterado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "400", description = "Operação não permitida", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserResponse> lockUser(
            @Parameter(description = "ID do usuário")
            @PathVariable String userId,
            
            @Valid @RequestBody LockUserRequest request
    ) {
        log.info("Requisição para alterar bloqueio do usuário {} para {}", userId, request.locked());
        
        UserResponse user = adminUserService.lockUser(userId, request.locked());
        
        return ResponseEntity.ok(user);
    }

    @PostMapping("/create-admin")
    @Operation(
        summary = "Cria novo usuário administrador",
        description = "Cria um novo usuário com role ADMIN e envia credenciais por email",
        responses = {
            @ApiResponse(responseCode = "201", description = "Administrador criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Email já existe ou dados inválidos", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserResponse> createAdmin(
            @Valid @RequestBody CreateAdminRequest request
    ) {
        log.info("Requisição para criar novo administrador com email: {}", request.email());
        
        UserResponse user = adminUserService.createAdmin(request);
        
        return ResponseEntity.status(201).body(user);
    }

    @GetMapping("/stats")
    @Operation(
        summary = "Estatísticas dos usuários",
        description = "Retorna estatísticas gerais dos usuários do sistema",
        responses = {
            @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserManagementStatsResponse> getUserStats() {
        log.debug("Requisição para obter estatísticas dos usuários");
        
        UserManagementStatsResponse stats = adminUserService.getUserStats();
        
        return ResponseEntity.ok(stats);
    }

    @DeleteMapping("/{userId}")
    @Operation(
        summary = "Exclui usuário",
        description = "Realiza exclusão suave (soft delete) de um usuário",
        responses = {
            @ApiResponse(responseCode = "204", description = "Usuário excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "400", description = "Operação não permitida", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "ID do usuário")
            @PathVariable String userId
    ) {
        log.info("Requisição para excluir usuário: {}", userId);
        
        adminUserService.deleteUser(userId);
        
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{userId}/restore")
    @Operation(
        summary = "Restaura usuário excluído",
        description = "Restaura um usuário que foi excluído (soft delete)",
        responses = {
            @ApiResponse(responseCode = "200", description = "Usuário restaurado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", 
                content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "403", description = "Acesso negado", 
                content = @Content(schema = @Schema(implementation = ApiError.class)))
        }
    )
    public ResponseEntity<UserResponse> restoreUser(
            @Parameter(description = "ID do usuário")
            @PathVariable String userId
    ) {
        log.info("Requisição para restaurar usuário: {}", userId);
        
        UserResponse user = adminUserService.restoreUser(userId);
        
        return ResponseEntity.ok(user);
    }
}
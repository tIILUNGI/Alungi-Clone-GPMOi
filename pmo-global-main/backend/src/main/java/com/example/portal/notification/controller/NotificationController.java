package com.example.portal.notification.controller;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.dto.NotificationResponse;
import com.example.portal.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para operações com notificações
 */
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Tag(name = "Notificações", description = "Operações com notificações de usuários")
public class NotificationController {

    private final NotificationService notificationService;
    
    /**
     * Obtém o ID do usuário autenticado atual
     */
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            return userPrincipal.getId();
        }
        throw new IllegalStateException("Usuário não autenticado");
    }
    
    @Operation(summary = "Listar notificações", description = "Retorna as notificações do usuário atual")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(schema = @Schema(implementation = PageResponse.class))),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar notificações")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PageResponse<NotificationResponse>> getCurrentUserNotifications(
            @RequestParam(required = false, defaultValue = "false") @Parameter(description = "Apenas não lidas") boolean onlyUnread,
            @RequestParam(defaultValue = "0") @Parameter(description = "Número da página") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Itens por página") int size,
            @RequestParam(defaultValue = "createdAt") @Parameter(description = "Campo para ordenação") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Direção da ordenação (asc/desc)") String direction) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        String currentUserId = getCurrentUserId();
        
        Page<NotificationResponse> notifications = 
            notificationService.getUserNotifications(currentUserId, onlyUnread, pageRequest);
        
        return ResponseEntity.ok(new PageResponse<>(notifications));
    }
    
    @Operation(summary = "Buscar notificação por ID", description = "Retorna detalhes de uma notificação específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificação encontrada",
                content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar a notificação")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<NotificationResponse> getNotificationById(
            @PathVariable("id") @Parameter(description = "ID da notificação") String notificationId) {
        
        NotificationResponse notification = notificationService.getNotificationById(notificationId);
        return ResponseEntity.ok(notification);
    }
    
    @Operation(summary = "Marcar notificação como lida", description = "Marca uma notificação específica como lida")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificação marcada como lida",
                content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para modificar a notificação")
    })
    @PatchMapping("/{id}/read")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable("id") @Parameter(description = "ID da notificação") String notificationId) {
        
        NotificationResponse notification = notificationService.markAsRead(notificationId);
        return ResponseEntity.ok(notification);
    }
    
    @Operation(summary = "Marcar todas como lidas", description = "Marca todas as notificações do usuário atual como lidas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificações marcadas como lidas"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para modificar notificações")
    })
    @PatchMapping("/mark-all-read")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Integer> markAllAsRead() {
        String currentUserId = getCurrentUserId();
        
        int count = notificationService.markAllAsRead(currentUserId);
        return ResponseEntity.ok(count);
    }
    
    @Operation(summary = "Excluir notificação", description = "Remove uma notificação específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Notificação excluída com sucesso"),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para excluir a notificação")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Void> deleteNotification(
            @PathVariable("id") @Parameter(description = "ID da notificação") String notificationId) {
        
        notificationService.deleteNotification(notificationId);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Contar não lidas", description = "Retorna o número de notificações não lidas do usuário atual")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contagem realizada com sucesso"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar notificações")
    })
    @GetMapping("/count-unread")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Long> countUnreadNotifications() {
        String currentUserId = getCurrentUserId();
        
        long count = notificationService.countUnreadNotifications(currentUserId);
        return ResponseEntity.ok(count);
    }
}
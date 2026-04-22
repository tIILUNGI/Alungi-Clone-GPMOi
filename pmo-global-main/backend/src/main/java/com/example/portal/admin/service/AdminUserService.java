package com.example.portal.admin.service;

import com.example.portal.admin.dto.*;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.user.UserRole;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;

/**
 * Service para gerenciamento administrativo de usuários
 */
public interface AdminUserService {

    /**
     * Busca usuários com paginação e filtros
     * 
     * @param query Busca por nome ou email
     * @param role Filtro por role
     * @param from Data inicial de criação
     * @param to Data final de criação
     * @param pageable Configuração de paginação
     * @return Página de usuários
     */
    PageResponse<UserResponse> getUsersPaged(String query, UserRole role, Instant from, Instant to, Pageable pageable);

    /**
     * Lista todos os usuários ativos (para estatísticas)
     * 
     * @return Lista de todos os usuários
     */
    List<UserResponse> getAllUsers();

    /**
     * Bloqueia ou desbloqueia um usuário
     * 
     * @param userId ID do usuário
     * @param locked True para bloquear, false para desbloquear
     * @return Dados atualizados do usuário
     */
    UserResponse lockUser(String userId, Boolean locked);

    /**
     * Cria um novo usuário administrador
     * 
     * @param request Dados do novo admin
     * @return Dados do usuário criado
     */
    UserResponse createAdmin(CreateAdminRequest request);

    /**
     * Obtém estatísticas dos usuários
     * 
     * @return Estatísticas dos usuários
     */
    UserManagementStatsResponse getUserStats();

    /**
     * Exclui um usuário (soft delete)
     * 
     * @param userId ID do usuário
     */
    void deleteUser(String userId);

    /**
     * Restaura um usuário excluído
     * 
     * @param userId ID do usuário
     * @return Dados do usuário restaurado
     */
    UserResponse restoreUser(String userId);

    /**
     * Obtém detalhes de um usuário específico
     * 
     * @param userId ID do usuário
     * @return Dados detalhados do usuário
     */
    UserResponse getUserDetails(String userId);
}
package com.example.portal.membership.service;

import com.example.portal.membership.dto.MembershipDtos.*;
import com.example.portal.common.dto.PageResponse;
import org.springframework.data.domain.Pageable;

/**
 * Interface para o serviço de gerenciamento de memberships
 */
public interface MembershipService {

    /**
     * Obtém o status de membership do usuário atual
     */
    MyMembershipResponse getMyMembership(String userId);

    /**
     * Solicita um novo plano de membership (cria com status PENDING)
     */
    MembershipResponse requestMembership(String userId, MembershipRequest request);

    /**
     * Cancela uma solicitação de membership pendente
     */
    MembershipResponse cancelMembershipRequest(String userId);

    /**
     * Obtém os planos de membership disponíveis
     */
    java.util.List<MembershipPlanResponse> getAvailablePlans();

    // ===== Admin operations =====

    /**
     * Obtém detalhes de um membership específico
     */
    MembershipResponse getMembershipById(String membershipId);

    /**
     * Aprova ou rejeita um membership
     */
    MembershipResponse processMembershipAction(String membershipId, String adminUserId, MembershipAdminAction action);

    /**
     * Lista todos os memberships com paginação
     */
    PageResponse<MembershipSummaryResponse> getAllMemberships(String search, String status, Pageable pageable);

    /**
     * Obtém estatísticas de memberships
     */
    MembershipStatsResponse getMembershipStats();

    /**
     * Expira memberships vencidos (chamado pelo job agendado)
     */
    int expireOverdueMemberships();
}

package com.example.portal.membership.repository;

import com.example.portal.membership.Membership;
import com.example.portal.membership.MembershipStatus;
import com.example.portal.membership.MembershipType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, String> {

    /**
     * Busca o membership mais recente de um usuário (ativo ou pendente)
     */
    @Query("SELECT m FROM Membership m WHERE m.user.id = :userId AND m.status IN :statuses ORDER BY m.createdAt DESC")
    List<Membership> findByUserIdAndStatusIn(@Param("userId") String userId, @Param("statuses") List<MembershipStatus> statuses);

    /**
     * Busca o membership ativo atual do usuário
     */
    @Query("SELECT m FROM Membership m WHERE m.user.id = :userId AND m.status = 'ACTIVE' AND m.endDate > :now ORDER BY m.createdAt DESC")
    Optional<Membership> findActiveByUserId(@Param("userId") String userId, @Param("now") Instant now);

    /**
     * Busca membership pendente do usuário
     */
    @Query("SELECT m FROM Membership m WHERE m.user.id = :userId AND m.status = 'PENDING' ORDER BY m.createdAt DESC")
    Optional<Membership> findPendingByUserId(@Param("userId") String userId);

    /**
     * Verifica se o usuário tem membership ativo ou pendente
     */
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END FROM Membership m WHERE m.user.id = :userId AND m.status IN ('ACTIVE', 'PENDING')")
    boolean hasActiveOrPendingMembership(@Param("userId") String userId);

    /**
     * Lista todos os memberships com paginação
     */
    Page<Membership> findAll(Pageable pageable);

    /**
     * Lista memberships por status com paginação
     */
    Page<Membership> findByStatus(MembershipStatus status, Pageable pageable);

    /**
     * Lista memberships por tipo com paginação
     */
    Page<Membership> findByType(MembershipType type, Pageable pageable);

    /**
     * Busca memberships que expiraram (para job de expiração)
     */
    @Query("SELECT m FROM Membership m WHERE m.status = 'ACTIVE' AND m.endDate < :now")
    List<Membership> findExpiredMemberships(@Param("now") Instant now);

    /**
     * Busca memberships prestes a expirar (para notificações)
     */
    @Query("SELECT m FROM Membership m WHERE m.status = 'ACTIVE' AND m.endDate BETWEEN :now AND :threshold")
    List<Membership> findExpiringMemberships(@Param("now") Instant now, @Param("threshold") Instant threshold);

    /**
     * Conta memberships por status
     */
    long countByStatus(MembershipStatus status);

    /**
     * Conta memberships por tipo e status
     */
    long countByTypeAndStatus(MembershipType type, MembershipStatus status);

    /**
     * Conta memberships por tipo e lista de status
     */
    long countByTypeAndStatusIn(MembershipType type, List<MembershipStatus> statuses);

    /**
     * Pesquisa memberships por termo (nome ou email do usuário)
     */
    @Query("SELECT m FROM Membership m WHERE " +
           "(LOWER(m.user.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(m.user.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(m.companyName) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Membership> searchMemberships(@Param("search") String search, Pageable pageable);

    /**
     * Pesquisa memberships por termo e status
     */
    @Query("SELECT m FROM Membership m WHERE m.status = :status AND " +
           "(LOWER(m.user.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(m.user.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(m.companyName) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Membership> searchMembershipsByStatus(@Param("search") String search, @Param("status") MembershipStatus status, Pageable pageable);
}

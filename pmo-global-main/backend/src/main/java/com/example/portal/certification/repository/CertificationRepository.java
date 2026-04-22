package com.example.portal.certification.repository;

import com.example.portal.certification.Certification;
import com.example.portal.certification.CertificationLevel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de CRUD e consultas personalizadas em certificações
 */
@Repository
public interface CertificationRepository extends JpaRepository<Certification, String>,
       JpaSpecificationExecutor<Certification> {
    
    /**
     * Busca uma certificação pelo código único
     */
       Optional<Certification> findByCode(String code);

       Optional<Certification> findByCodeIgnoreCase(String code);
    
    /**
     * Lista todas as certificações ativas
     */
    List<Certification> findByActiveTrue();
    
    /**
     * Lista todas as certificações ativas visíveis publicamente
     */
    List<Certification> findByActiveTrueAndPubliclyVisibleTrue();
    
    /**
     * Lista todas as certificações ativas visíveis publicamente com paginação
     */
    Page<Certification> findByActiveTrueAndPubliclyVisibleTrue(Pageable pageable);
    
    /**
     * Lista certificações ativas em destaque
     */
    List<Certification> findByActiveTrueAndFeaturedTrue();
    
    /**
     * Lista certificações ativas em destaque com paginação
     */
    Page<Certification> findByActiveTrueAndFeaturedTrue(Pageable pageable);
    
    /**
     * Lista certificações ativas por nível
     */
    Page<Certification> findByActiveTrueAndLevel(CertificationLevel level, Pageable pageable);

       /**
        * Conta certificações ativas
        */
       long countByActiveTrue();

       /**
        * Conta certificações inativas
        */
       long countByActiveFalse();
    
    /**
     * Busca certificações por termo de pesquisa no título ou descrição
     */
    @Query("SELECT c FROM Certification c WHERE c.active = true AND c.publiclyVisible = true " +
           "AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<Certification> searchByTitleOrDescription(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    /**
     * Busca certificações por nível e termo de pesquisa
     */
    @Query("SELECT c FROM Certification c WHERE c.active = true AND c.publiclyVisible = true " +
           "AND c.level = :level " +
           "AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<Certification> searchByLevelAndTitleOrDescription(
            @Param("level") CertificationLevel level, 
            @Param("searchTerm") String searchTerm, 
            Pageable pageable);
            
    /**
     * Conta certificações ativas por nível
     */
    long countByActiveTrueAndLevel(CertificationLevel level);
    
    /**
     * Verifica se existe alguma certificação com o código fornecido
     */
    boolean existsByCode(String code);

    /**
     * Verifica se o usuário tem candidatura ativa para uma certificação
     * Considera ativa: PENDING_APPROVAL, APPROVED, AWAITING_PAYMENT, PAYMENT_CONFIRMED, ASSIGNED
     * NÃO considera ativa: REJECTED, COMPLETED (permite nova candidatura)
     */
    @Query("SELECT CASE WHEN COUNT(ea) > 0 THEN true ELSE false END " +
           "FROM ExamAssignment ea " +
           "WHERE ea.user.id = :userId " +
           "AND ea.certification.id = :certificationId " +
           "AND ea.status IN ('PENDING_APPROVAL', 'APPROVED', 'AWAITING_PAYMENT', 'PAYMENT_CONFIRMED', 'ASSIGNED')")
    boolean hasUserActiveApplication(@Param("userId") String userId, @Param("certificationId") String certificationId);

    /**
     * Calcula a média das notas de aprovação
     */
    @Query("SELECT AVG(c.passingScore) FROM Certification c")
    Double findAveragePassingScore();
}
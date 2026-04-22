package com.example.portal.question.repository;

import com.example.portal.certification.Certification;
import com.example.portal.question.Question;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Set;
import java.util.Optional;

/**
 * Repositório para operações de CRUD e consultas personalizadas em questões
 */
@Repository
public interface QuestionRepository extends JpaRepository<Question, String>, JpaSpecificationExecutor<Question> {

        /**
         * Busca todas as questões garantindo o carregamento da certificação para evitar lazy loading
         */
        @Override
        @EntityGraph(attributePaths = "certification")
        @NonNull
        Page<Question> findAll(@NonNull Pageable pageable);

        /**
         * Busca uma questão por id carregando a certificação associada
         */
        @Override
        @EntityGraph(attributePaths = "certification")
        @NonNull
        Optional<Question> findById(@NonNull String id);
    
    /**
     * Busca questões por certificação
     */
        @EntityGraph(attributePaths = "certification")
    List<Question> findByCertification(Certification certification);
    
    /**
     * Busca questões ativas por certificação
     */
        @EntityGraph(attributePaths = "certification")
    List<Question> findByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Busca questões ativas por certificação com paginação
     */
        @EntityGraph(attributePaths = "certification")
    Page<Question> findByCertificationAndActiveTrue(Certification certification, Pageable pageable);
    
    /**
     * Busca questões por certificação, domínio e status ativo
     */
    List<Question> findByCertificationAndDomainAndActiveTrue(
            Certification certification, 
            String domain);
    
    /**
     * Busca questões por certificação, dificuldade e status ativo
     */
    List<Question> findByCertificationAndDifficultyAndActiveTrue(
            Certification certification, 
            QuestionDifficulty difficulty);
    
    /**
     * Busca questões por certificação, tipo e status ativo
     */
    List<Question> findByCertificationAndTypeAndActiveTrue(
            Certification certification, 
            QuestionType type);
    
    /**
     * Busca questões por certificação, domínio, dificuldade e status ativo
     */
    List<Question> findByCertificationAndDomainAndDifficultyAndActiveTrue(
            Certification certification, 
            String domain, 
            QuestionDifficulty difficulty);
            
    /**
     * Busca questões aleatórias por certificação, domínio e status ativo
     */
    @Query(value = "SELECT q FROM Question q WHERE q.certification = :certification " +
           "AND q.domain = :domain AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomByCertificationAndDomain(
            @Param("certification") Certification certification, 
            @Param("domain") String domain, 
            Pageable pageable);
            
    /**
     * Busca questões aleatórias por certificação, dificuldade e status ativo
     */
    @Query(value = "SELECT q FROM Question q WHERE q.certification = :certification " +
           "AND q.difficulty = :difficulty AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomByCertificationAndDifficulty(
            @Param("certification") Certification certification, 
            @Param("difficulty") QuestionDifficulty difficulty, 
            Pageable pageable);
            
    /**
     * Busca questões aleatórias por certificação e status ativo
     */
    @Query(value = "SELECT q FROM Question q WHERE q.certification = :certification " +
           "AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomByCertification(
            @Param("certification") Certification certification, 
            Pageable pageable);
    
    /**
     * Conta questões por certificação e status ativo
     */
    long countByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Conta questões por certificação, domínio e status ativo
     */
    long countByCertificationAndDomainAndActiveTrue(Certification certification, String domain);
    
    /**
     * Conta questões por certificação, dificuldade e status ativo
     */
    long countByCertificationAndDifficultyAndActiveTrue(Certification certification, QuestionDifficulty difficulty);
    
    /**
     * Busca questões por tags
     */
    @Query("SELECT q FROM Question q JOIN q.tags t WHERE t IN :tags AND q.active = true")
    List<Question> findByTagsIn(@Param("tags") Set<String> tags);
    
    /**
     * Busca questões por termo de pesquisa no conteúdo
     */
    @Query("SELECT q FROM Question q WHERE q.active = true " +
           "AND LOWER(q.content) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Question> searchByContent(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    /**
     * Busca questões ativas aleatórias para uma certificação e domínio específicos
     */
    @Query("SELECT q FROM Question q WHERE q.certification.id = :certificationId " +
           "AND q.domain = :domain AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomActiveQuestionsByCertificationAndDomain(
            @Param("certificationId") String certificationId,
            @Param("domain") String domain,
            Pageable pageable);

    /**
     * Busca questões ativas aleatórias para uma certificação, domínio e dificuldade específicos
     */
    @Query("SELECT q FROM Question q WHERE q.certification.id = :certificationId " +
           "AND q.domain = :domain AND q.difficulty = :difficulty AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomActiveQuestionsByCertificationAndDomainAndDifficulty(
            @Param("certificationId") String certificationId,
            @Param("domain") String domain,
            @Param("difficulty") QuestionDifficulty difficulty,
            Pageable pageable);

    /**
     * Busca questões ativas aleatórias para uma certificação e dificuldade específica
     */
    @Query("SELECT q FROM Question q WHERE q.certification.id = :certificationId " +
           "AND q.difficulty = :difficulty AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomActiveQuestionsByCertificationAndDifficulty(
            @Param("certificationId") String certificationId,
            @Param("difficulty") QuestionDifficulty difficulty,
            Pageable pageable);
    
    /**
     * Busca questões ativas aleatórias para uma certificação
     */
    @Query("SELECT q FROM Question q WHERE q.certification.id = :certificationId " +
           "AND q.active = true ORDER BY FUNCTION('RAND')")
    List<Question> findRandomActiveQuestionsByCertification(
            @Param("certificationId") String certificationId,
            Pageable pageable);

    boolean existsByCertification_IdAndContentIgnoreCase(String certificationId, String content);

    /**
     * Conta questões ativas agrupando por domínio da certificação
     */
    @Query("SELECT q.domain, COUNT(q) FROM Question q WHERE q.certification.id = :certificationId " +
            "AND q.active = true GROUP BY q.domain")
    List<Object[]> countActiveByCertificationGroupedByDomain(@Param("certificationId") String certificationId);

    /**
     * Conta questões ativas agrupando por dificuldade
     */
    @Query("SELECT q.difficulty, COUNT(q) FROM Question q WHERE q.certification.id = :certificationId " +
            "AND q.active = true GROUP BY q.difficulty")
    List<Object[]> countActiveByCertificationGroupedByDifficulty(@Param("certificationId") String certificationId);

    /**
     * Conta questões ativas por certificação, domínio e dificuldade
     */
    long countByCertificationAndDomainAndDifficultyAndActiveTrue(
            Certification certification, 
            String domain, 
            QuestionDifficulty difficulty);
}
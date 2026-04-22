package com.example.portal.exam.repository;

import com.example.portal.exam.AttemptStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * Implementação de métodos personalizados para o repositório de tentativas
 * @deprecated Use AttemptRepositoryCustomImpl instead
 */
@Deprecated
public class AttemptRepositoryImpl implements AttemptRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public long countPassedAttemptsByDateBetween(LocalDate startDate, LocalDate endDate) {
        Query query = entityManager.createQuery(
                "SELECT COUNT(a) FROM Attempt a " +
                "WHERE DATE(a.completedAt) BETWEEN :startDate AND :endDate " +
                "AND a.passed = true AND a.status = 'GRADED'");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return (Long) query.getSingleResult();
    }

    @Override
    public long countFailedAttemptsByDateBetween(LocalDate startDate, LocalDate endDate) {
        Query query = entityManager.createQuery(
                "SELECT COUNT(a) FROM Attempt a " +
                "WHERE DATE(a.completedAt) BETWEEN :startDate AND :endDate " +
                "AND a.passed = false AND a.status = 'GRADED'");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return (Long) query.getSingleResult();
    }

    @Override
    public double calculateAverageScoreByDateBetween(LocalDate startDate, LocalDate endDate) {
        Query query = entityManager.createQuery(
                "SELECT AVG(a.score) FROM Attempt a " +
                "WHERE DATE(a.completedAt) BETWEEN :startDate AND :endDate " +
                "AND a.status = 'GRADED'");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        Double result = (Double) query.getSingleResult();
        return result != null ? result : 0.0;
    }

    @Override
    public Map<String, Double> calculatePassRateByDomain() {
        // Implementação simplificada - em um cenário real, seria necessário
        // analisar as respostas por domínio para calcular taxas de aprovação específicas
        Map<String, Double> result = new HashMap<>();
        
        // Query para buscar todos os domínios únicos
        Query domainsQuery = entityManager.createQuery(
                "SELECT DISTINCT cd.name FROM CertificationDomain cd");
        @SuppressWarnings("unchecked")
        List<String> domains = domainsQuery.getResultList();
        
        // Para cada domínio, definimos uma taxa de aprovação fictícia por enquanto
        for (String domain : domains) {
            result.put(domain, 0.0);
        }
        
        return result;
    }
    
    @Override
    public long countDistinctUsersByStatusAndPassed(AttemptStatus status, boolean passed) {
        Query query = entityManager.createQuery(
                "SELECT COUNT(DISTINCT a.user.id) FROM Attempt a " +
                "WHERE a.status = :status AND a.passed = :passed");
        query.setParameter("status", status);
        query.setParameter("passed", passed);
        return (Long) query.getSingleResult();
    }
}
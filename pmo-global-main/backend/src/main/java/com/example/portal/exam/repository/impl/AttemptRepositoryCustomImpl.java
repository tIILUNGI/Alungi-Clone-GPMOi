package com.example.portal.exam.repository.impl;

import com.example.portal.exam.repository.AttemptRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementação personalizada do repositório de tentativas
 */
@Slf4j
public class AttemptRepositoryCustomImpl implements AttemptRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public long countDistinctUsersByStatusAndPassed(com.example.portal.exam.AttemptStatus status, boolean passed) {
        Query query = entityManager.createQuery(
                "SELECT COUNT(DISTINCT a.user.id) FROM Attempt a WHERE a.status = :status AND a.passed = :passed");
        query.setParameter("status", status);
        query.setParameter("passed", passed);
        return (long) query.getSingleResult();
    }

    @Override
    public long countPassedAttemptsByDateBetween(LocalDate startDate, LocalDate endDate) {
    Query query = entityManager.createQuery(
        "SELECT COUNT(a) FROM Attempt a WHERE a.passed = true " +
        "AND a.status = 'GRADED' AND COALESCE(a.completedAt, a.endTime) BETWEEN :startDate AND :endDate");
        query.setParameter("startDate", startDate.atStartOfDay());
        query.setParameter("endDate", endDate.plusDays(1).atStartOfDay().minusNanos(1));
        return (long) query.getSingleResult();
    }

    @Override
    public long countFailedAttemptsByDateBetween(LocalDate startDate, LocalDate endDate) {
    Query query = entityManager.createQuery(
        "SELECT COUNT(a) FROM Attempt a WHERE a.passed = false " +
        "AND a.status = 'GRADED' AND COALESCE(a.completedAt, a.endTime) BETWEEN :startDate AND :endDate");
        query.setParameter("startDate", startDate.atStartOfDay());
        query.setParameter("endDate", endDate.plusDays(1).atStartOfDay().minusNanos(1));
        return (long) query.getSingleResult();
    }

    @Override
    public double calculateAverageScoreByDateBetween(LocalDate startDate, LocalDate endDate) {
    Query query = entityManager.createQuery(
        "SELECT AVG(a.score) FROM Attempt a WHERE a.status = 'GRADED' " +
        "AND COALESCE(a.completedAt, a.endTime) BETWEEN :startDate AND :endDate");
        query.setParameter("startDate", startDate.atStartOfDay());
        query.setParameter("endDate", endDate.plusDays(1).atStartOfDay().minusNanos(1));
        Double result = (Double) query.getSingleResult();
        return result != null ? result : 0.0;
    }

    @Override
    public Map<String, Double> calculatePassRateByDomain() {
        Map<String, Double> passRateByDomain = new HashMap<>();
        
        // Primeiro, obtenha o número total de tentativas por domínio
        Query totalQuery = entityManager.createQuery(
                "SELECT q.domain, COUNT(aq) FROM AttemptQuestion aq " +
                "JOIN aq.question q JOIN aq.attempt a " +
                "WHERE a.status = 'COMPLETED' AND q.domain IS NOT NULL " +
                "GROUP BY q.domain");
        
        Map<String, Long> totalByDomain = new HashMap<>();
        @SuppressWarnings("unchecked")
        List<Object[]> totalResults = totalQuery.getResultList();
        for (Object[] result : totalResults) {
            String domain = (String) result[0];
            Long count = (Long) result[1];
            totalByDomain.put(domain, count);
        }
        
        // Agora, obtenha o número de acertos por domínio
        Query correctQuery = entityManager.createQuery(
                "SELECT q.domain, COUNT(aq) FROM AttemptQuestion aq " +
                "JOIN aq.question q JOIN aq.attempt a " +
                "WHERE a.status = 'COMPLETED' AND q.domain IS NOT NULL " +
                "AND aq.correct = true GROUP BY q.domain");
        
        @SuppressWarnings("unchecked")
        List<Object[]> correctResults = correctQuery.getResultList();
        for (Object[] result : correctResults) {
            String domain = (String) result[0];
            Long correct = (Long) result[1];
            Long total = totalByDomain.get(domain);
            
            if (total != null && total > 0) {
                double passRate = (double) correct / total * 100;
                passRateByDomain.put(domain, passRate);
            }
        }
        
        return passRateByDomain;
    }
}
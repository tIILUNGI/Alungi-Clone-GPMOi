package com.example.portal.certificate.repository.impl;

import com.example.portal.certificate.repository.CertificateRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementação personalizada do repositório de certificados
 */
@Slf4j
public class CertificateRepositoryCustomImpl implements CertificateRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public long countByIssueDateBetween(LocalDate startDate, LocalDate endDate) {
        Query query = entityManager.createQuery(
                "SELECT COUNT(c) FROM Certificate c WHERE c.issueDate BETWEEN :startDate AND :endDate");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return (long) query.getSingleResult();
    }
    
    @Override
    public long countActiveCertificates() {
        Query query = entityManager.createQuery(
                "SELECT COUNT(c) FROM Certificate c WHERE c.status = 'ACTIVE'");
        return (long) query.getSingleResult();
    }
    
    @Override
    public long countExpiredCertificates() {
        Query query = entityManager.createQuery(
                "SELECT COUNT(c) FROM Certificate c WHERE c.status = 'EXPIRED'");
        return (long) query.getSingleResult();
    }
    
    @Override
    public long countRevokedCertificates() {
        Query query = entityManager.createQuery(
                "SELECT COUNT(c) FROM Certificate c WHERE c.status = 'REVOKED'");
        return (long) query.getSingleResult();
    }

    @Override
    public Map<LocalDate, Long> countCertificatesByIssueDateBetween(LocalDate startDate, LocalDate endDate) {
        Map<LocalDate, Long> certificatesByDate = new HashMap<>();
        
        Query query = entityManager.createQuery(
                "SELECT c.issueDate, COUNT(c) FROM Certificate c " +
                "WHERE c.issueDate IS NOT NULL AND c.issueDate BETWEEN :startDate AND :endDate " +
                "GROUP BY c.issueDate ORDER BY c.issueDate");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            LocalDate date = (LocalDate) result[0];
            Long count = (Long) result[1];
            certificatesByDate.put(date, count);
        }
        
        return certificatesByDate;
    }
    
    @Override
    public Map<String, Long> countCertificatesByMonthBetween(LocalDate startDate, LocalDate endDate) {
        Map<String, Long> certificatesByMonth = new HashMap<>();
        
        Query query = entityManager.createNativeQuery(
                "SELECT DATE_FORMAT(issue_date, '%Y-%m') as month, COUNT(*) as count " +
                "FROM certificates " +
                "WHERE issue_date BETWEEN :startDate AND :endDate " +
                "GROUP BY month ORDER BY month");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String month = (String) result[0];
            Long count = ((Number) result[1]).longValue();
            certificatesByMonth.put(month, count);
        }
        
        return certificatesByMonth;
    }
    
    @Override
    public Map<String, Long> countCertificatesByCertification() {
        Map<String, Long> certificatesByCertification = new HashMap<>();
        
        Query query = entityManager.createQuery(
                "SELECT c.certification.title, COUNT(c) FROM Certificate c " +
                "GROUP BY c.certification.title ORDER BY COUNT(c) DESC");
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String certificationName = (String) result[0];
            Long count = (Long) result[1];
            certificatesByCertification.put(certificationName, count);
        }
        
        return certificatesByCertification;
    }
    
    @Override
    public Map<String, Long> countCertificatesByLevel() {
        Map<String, Long> certificatesByLevel = new HashMap<>();
        
        Query query = entityManager.createQuery(
                "SELECT c.certification.level, COUNT(c) FROM Certificate c " +
                "GROUP BY c.certification.level ORDER BY COUNT(c) DESC");
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String level = result[0] != null ? result[0].toString() : "UNKNOWN";
            Long count = (Long) result[1];
            certificatesByLevel.put(level, count);
        }
        
        return certificatesByLevel;
    }
}
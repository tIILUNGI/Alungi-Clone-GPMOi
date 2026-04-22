package com.example.portal.exam.repository.impl;

import com.example.portal.exam.ExamAssignment;
import com.example.portal.exam.dto.ExamApplicationSearchRequest;
import com.example.portal.exam.repository.ExamAssignmentRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

/**
 * Implementação personalizada do repositório de atribuições de exame
 */
@Slf4j
@Repository
public class ExamAssignmentRepositoryCustomImpl implements ExamAssignmentRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public Page<ExamAssignment> findByMultipleCriteria(ExamApplicationSearchRequest request, Pageable pageable) {
        log.debug("Executando busca com múltiplos critérios: {}", request);
        
        // Constrói query dinâmica baseada nos critérios
        StringBuilder jpql = new StringBuilder();
        jpql.append("SELECT DISTINCT a FROM ExamAssignment a ");
        jpql.append("LEFT JOIN FETCH a.user u ");
        jpql.append("LEFT JOIN FETCH a.certification c ");
        jpql.append("LEFT JOIN FETCH a.session s ");
        jpql.append("LEFT JOIN FETCH s.certification sc ");
        jpql.append("WHERE 1=1 ");
        
        // Adiciona condições baseadas nos filtros
        if (request.getUserId() != null && !request.getUserId().trim().isEmpty()) {
            jpql.append("AND u.id = :userId ");
        }
        
        if (request.getCertificationId() != null && !request.getCertificationId().trim().isEmpty()) {
            jpql.append("AND c.id = :certificationId ");
        }
        
        if (request.getStatus() != null) {
            jpql.append("AND a.status = :status ");
        }
        
        if (request.getPaymentStatus() != null) {
            jpql.append("AND a.paymentStatus = :paymentStatus ");
        }
        
        if (request.getApplicationType() != null) {
            jpql.append("AND a.applicationType = :applicationType ");
        }
        
        // Adiciona ordenação
        String sortBy = request.getSortBy() != null ? request.getSortBy() : "createdAt";
        String sortDirection = request.getSortDirection() != null && 
                              request.getSortDirection().equalsIgnoreCase("asc") ? "ASC" : "DESC";
        jpql.append("ORDER BY a.").append(sortBy).append(" ").append(sortDirection);
        
        // Query para dados
        TypedQuery<ExamAssignment> dataQuery = entityManager.createQuery(jpql.toString(), ExamAssignment.class);
        
        // Query para contagem
        StringBuilder countJpql = new StringBuilder();
        countJpql.append("SELECT COUNT(DISTINCT a) FROM ExamAssignment a ");
        countJpql.append("LEFT JOIN a.user u ");
        countJpql.append("LEFT JOIN a.certification c ");
        countJpql.append("LEFT JOIN a.session s ");
        countJpql.append("WHERE 1=1 ");
        
        // Repete as mesmas condições para a query de contagem
        if (request.getUserId() != null && !request.getUserId().trim().isEmpty()) {
            countJpql.append("AND u.id = :userId ");
        }
        
        if (request.getCertificationId() != null && !request.getCertificationId().trim().isEmpty()) {
            countJpql.append("AND c.id = :certificationId ");
        }
        
        if (request.getStatus() != null) {
            countJpql.append("AND a.status = :status ");
        }
        
        if (request.getPaymentStatus() != null) {
            countJpql.append("AND a.paymentStatus = :paymentStatus ");
        }
        
        if (request.getApplicationType() != null) {
            countJpql.append("AND a.applicationType = :applicationType ");
        }
        
        TypedQuery<Long> countQuery = entityManager.createQuery(countJpql.toString(), Long.class);
        
        // Define os parâmetros para ambas as queries
        if (request.getUserId() != null && !request.getUserId().trim().isEmpty()) {
            dataQuery.setParameter("userId", request.getUserId());
            countQuery.setParameter("userId", request.getUserId());
        }
        
        if (request.getCertificationId() != null && !request.getCertificationId().trim().isEmpty()) {
            dataQuery.setParameter("certificationId", request.getCertificationId());
            countQuery.setParameter("certificationId", request.getCertificationId());
        }
        
        if (request.getStatus() != null) {
            dataQuery.setParameter("status", request.getStatus());
            countQuery.setParameter("status", request.getStatus());
        }
        
        if (request.getPaymentStatus() != null) {
            dataQuery.setParameter("paymentStatus", request.getPaymentStatus());
            countQuery.setParameter("paymentStatus", request.getPaymentStatus());
        }
        
        if (request.getApplicationType() != null) {
            dataQuery.setParameter("applicationType", request.getApplicationType());
            countQuery.setParameter("applicationType", request.getApplicationType());
        }
        
        // Executa query de contagem
        Long totalElements = countQuery.getSingleResult();
        
        // Configura paginação e executa query de dados
        dataQuery.setFirstResult((int) pageable.getOffset());
        dataQuery.setMaxResults(pageable.getPageSize());
        
        List<ExamAssignment> content = dataQuery.getResultList();
        
        log.debug("Busca retornou {} resultados de {} total", content.size(), totalElements);
        
        return new PageImpl<>(content, pageable, totalElements);
    }
    
    @Override
    public long countPendingApplications() {
        Query query = entityManager.createQuery(
                "SELECT COUNT(ea) FROM ExamAssignment ea WHERE ea.status = 'PENDING'");
        return (long) query.getSingleResult();
    }

    @Override
    public long countPendingPayments() {
        Query query = entityManager.createQuery(
                "SELECT COUNT(ea) FROM ExamAssignment ea WHERE ea.paymentStatus = 'PENDING'");
        return (long) query.getSingleResult();
    }

    @Override
    public BigDecimal calculatePendingPaymentsAmount() {
        Query query = entityManager.createQuery(
                "SELECT SUM(ea.price) FROM ExamAssignment ea WHERE ea.paymentStatus = 'PENDING'");
        BigDecimal result = (BigDecimal) query.getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal calculateTotalRevenue() {
        Query query = entityManager.createQuery(
                "SELECT SUM(ea.price) FROM ExamAssignment ea WHERE ea.paymentStatus IN ('PAID', 'CONFIRMED')");
        BigDecimal result = (BigDecimal) query.getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal calculateRevenueByDateBetween(LocalDate startDate, LocalDate endDate) {
        Query query = entityManager.createQuery(
                "SELECT SUM(ea.price) FROM ExamAssignment ea WHERE ea.paymentStatus IN ('PAID', 'CONFIRMED') " +
                "AND ea.paymentDate BETWEEN :startDate AND :endDate");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        BigDecimal result = (BigDecimal) query.getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public Map<LocalDate, BigDecimal> calculateRevenueByDateMap(LocalDate startDate, LocalDate endDate) {
        Map<LocalDate, BigDecimal> revenueByDate = new HashMap<>();
        
        Query query = entityManager.createQuery(
                "SELECT ea.paymentDate, SUM(ea.price) FROM ExamAssignment ea " +
                "WHERE ea.paymentStatus IN ('PAID', 'CONFIRMED') AND ea.paymentDate IS NOT NULL " +
                "AND ea.paymentDate BETWEEN :startDate AND :endDate " +
                "GROUP BY ea.paymentDate ORDER BY ea.paymentDate");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            LocalDate date = (LocalDate) result[0];
            BigDecimal revenue = (BigDecimal) result[1];
            revenueByDate.put(date, revenue);
        }
        
        return revenueByDate;
    }

    @Override
    public Map<String, BigDecimal> calculateRevenueByMonthBetween(LocalDate startDate, LocalDate endDate) {
        Map<String, BigDecimal> revenueByMonth = new HashMap<>();
        
        Query query = entityManager.createNativeQuery(
                "SELECT DATE_FORMAT(payment_date, '%Y-%m') as month, SUM(price) as revenue " +
                "FROM exam_assignments " +
                "WHERE payment_status IN ('PAID', 'CONFIRMED') AND payment_date BETWEEN :startDate AND :endDate " +
                "GROUP BY month ORDER BY month");
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String month = (String) result[0];
            BigDecimal revenue = new BigDecimal(((Number) result[1]).toString());
            revenueByMonth.put(month, revenue);
        }
        
        return revenueByMonth;
    }

    @Override
    public Map<String, BigDecimal> calculateRevenueByCertification() {
        Map<String, BigDecimal> revenueByCertification = new HashMap<>();
        
        Query query = entityManager.createQuery(
                "SELECT c.title, SUM(ea.price) FROM ExamAssignment ea " +
                "JOIN ea.session s JOIN s.template t JOIN t.certification c " +
                "WHERE ea.paymentStatus IN ('PAID', 'CONFIRMED') " +
                "GROUP BY c.title ORDER BY SUM(ea.price) DESC");
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String certificationName = (String) result[0];
            BigDecimal revenue = (BigDecimal) result[1];
            revenueByCertification.put(certificationName, revenue);
        }
        
        return revenueByCertification;
    }

    @Override
    public Map<String, BigDecimal> calculateRevenueByPaymentMethod() {
        Map<String, BigDecimal> revenueByPaymentMethod = new HashMap<>();
        
        Query query = entityManager.createQuery(
                "SELECT ea.paymentMethod, SUM(ea.price) FROM ExamAssignment ea " +
                "WHERE ea.paymentStatus IN ('PAID', 'CONFIRMED') " +
                "GROUP BY ea.paymentMethod");
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String paymentMethod = result[0] != null ? result[0].toString() : "UNKNOWN";
            BigDecimal revenue = (BigDecimal) result[1];
            revenueByPaymentMethod.put(paymentMethod, revenue);
        }
        
        return revenueByPaymentMethod;
    }
}
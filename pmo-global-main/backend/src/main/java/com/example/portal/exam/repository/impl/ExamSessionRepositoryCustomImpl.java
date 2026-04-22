package com.example.portal.exam.repository.impl;

import com.example.portal.exam.ExamSession;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.repository.ExamSessionRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Implementação personalizada do repositório de sessões de exame
 */
@Slf4j
@Repository
public class ExamSessionRepositoryCustomImpl implements ExamSessionRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public long countByDateBetween(LocalDate startDate, LocalDate endDate) {
        Query query = entityManager.createQuery(
            "SELECT COUNT(es) FROM ExamSession es WHERE es.scheduledDate BETWEEN :startDate AND :endDate");
        OffsetDateTime start = startDate.atStartOfDay().atOffset(ZoneOffset.UTC);
        OffsetDateTime end = endDate.plusDays(1).atStartOfDay().minusNanos(1).atOffset(ZoneOffset.UTC);
        query.setParameter("startDate", start);
        query.setParameter("endDate", end);
        return (long) query.getSingleResult();
    }

    @Override
    public Map<LocalDate, Long> countExamsByDateBetween(LocalDate startDate, LocalDate endDate) {
        Map<LocalDate, Long> examsByDate = new HashMap<>();
        
        Query query = entityManager.createQuery(
            "SELECT FUNCTION('DATE', es.scheduledDate), COUNT(es) FROM ExamSession es " +
            "WHERE es.scheduledDate IS NOT NULL AND es.scheduledDate BETWEEN :startDate AND :endDate " +
            "GROUP BY FUNCTION('DATE', es.scheduledDate) ORDER BY FUNCTION('DATE', es.scheduledDate)");
        OffsetDateTime start = startDate.atStartOfDay().atOffset(ZoneOffset.UTC);
        OffsetDateTime end = endDate.plusDays(1).atStartOfDay().minusNanos(1).atOffset(ZoneOffset.UTC);
        query.setParameter("startDate", start);
        query.setParameter("endDate", end);
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            Object rawDate = result[0];
            LocalDate date = null;
            if (rawDate instanceof LocalDate localDate) {
                date = localDate;
            } else if (rawDate instanceof LocalDateTime localDateTime) {
                date = localDateTime.toLocalDate();
            } else if (rawDate instanceof OffsetDateTime offsetDateTime) {
                date = offsetDateTime.toLocalDate();
            } else if (rawDate instanceof Date sqlDate) {
                date = sqlDate.toLocalDate();
            } else if (rawDate != null) {
                log.warn("Não foi possível converter o valor {} retornado pela consulta para LocalDate", rawDate);
            }

            if (date == null) {
                continue;
            }

            Long count = (Long) result[1];
            examsByDate.put(date, count);
        }
        
        return examsByDate;
    }

    @Override
    public Map<String, Long> countExamsByCertification() {
        Map<String, Long> examsByCertification = new HashMap<>();
        
        // Query usando a certificação direta da sessão (não do template)
        Query query = entityManager.createQuery(
                "SELECT c.title, COUNT(es) FROM ExamSession es " +
                "JOIN es.certification c " +
                "GROUP BY c.id, c.title ORDER BY COUNT(es) DESC");
        
        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();
        for (Object[] result : results) {
            String certificationName = (String) result[0];
            Long count = (Long) result[1];
            examsByCertification.put(certificationName, count);
        }
        
        return examsByCertification;
    }

    @Override
    public Page<ExamSession> searchSessions(ExamSessionStatus status, String certificationId, String search, Pageable pageable) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        CriteriaQuery<ExamSession> queryCriteria = cb.createQuery(ExamSession.class);
        Root<ExamSession> root = queryCriteria.from(ExamSession.class);
        root.fetch("certification", JoinType.LEFT);
        root.fetch("template", JoinType.LEFT);
        queryCriteria.distinct(true);

        List<Predicate> predicates = buildPredicates(cb, root, status, certificationId, search);
        if (!predicates.isEmpty()) {
            queryCriteria.where(cb.and(predicates.toArray(Predicate[]::new)));
        }

        applySorting(cb, queryCriteria, root, pageable.getSort());

        TypedQuery<ExamSession> typedQuery = entityManager.createQuery(queryCriteria);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());
        List<ExamSession> sessions = typedQuery.getResultList();

        CriteriaQuery<Long> countCriteria = cb.createQuery(Long.class);
        Root<ExamSession> countRoot = countCriteria.from(ExamSession.class);
        List<Predicate> countPredicates = buildPredicates(cb, countRoot, status, certificationId, search);
        if (!countPredicates.isEmpty()) {
            countCriteria.where(cb.and(countPredicates.toArray(Predicate[]::new)));
        }
        countCriteria.select(cb.countDistinct(countRoot));

        long total = entityManager.createQuery(countCriteria).getSingleResult();

        return new PageImpl<>(sessions, pageable, total);
    }

    private List<Predicate> buildPredicates(CriteriaBuilder cb,
                                            Root<ExamSession> root,
                                            ExamSessionStatus status,
                                            String certificationId,
                                            String search) {
        List<Predicate> predicates = new ArrayList<>();

        if (status != null) {
            predicates.add(cb.equal(root.get("status"), status));
        }

        if (certificationId != null && !certificationId.isBlank()) {
            predicates.add(cb.equal(root.get("certification").get("id"), certificationId));
        }

        if (search != null && !search.isBlank()) {
            String likeValue = "%" + search.trim().toLowerCase(Locale.ROOT) + "%";
            Expression<String> nameExpression = cb.lower(root.get("name"));
            Expression<String> descriptionExpression = cb.lower(root.get("description"));
            Expression<String> certificationCodeExpression = cb.lower(root.get("certification").get("code"));
            Expression<String> certificationTitleExpression = cb.lower(root.get("certification").get("title"));

            predicates.add(cb.or(
                    cb.like(nameExpression, likeValue),
                    cb.like(descriptionExpression, likeValue),
                    cb.like(certificationCodeExpression, likeValue),
                    cb.like(certificationTitleExpression, likeValue)
            ));
        }

        return predicates;
    }

    private void applySorting(CriteriaBuilder cb,
                              CriteriaQuery<ExamSession> queryCriteria,
                              Root<ExamSession> root,
                              Sort sort) {
        if (sort == null || !sort.isSorted()) {
            queryCriteria.orderBy(cb.desc(root.get("scheduledDate")));
            return;
        }

        List<Order> orders = new ArrayList<>();
        for (Sort.Order order : sort) {
            Path<?> path = resolvePath(root, order.getProperty());
            if (path == null) {
                continue;
            }
            orders.add(order.isAscending() ? cb.asc(path) : cb.desc(path));
        }

        if (orders.isEmpty()) {
            queryCriteria.orderBy(cb.desc(root.get("scheduledDate")));
        } else {
            queryCriteria.orderBy(orders);
        }
    }

    private Path<?> resolvePath(Root<ExamSession> root, String property) {
        if (property == null || property.isBlank()) {
            return null;
        }

        if (property.contains(".")) {
            String[] segments = property.split("\\.");
            Path<?> path = root;
            for (String segment : segments) {
                path = path.get(segment);
            }
            return path;
        }

        return switch (property) {
            case "certification" -> root.get("certification").get("title");
            case "createdAt", "scheduledDate", "status", "name" -> root.get(property);
            default -> null;
        };
    }
}
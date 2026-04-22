package com.example.portal.question.repository;

import com.example.portal.question.Question;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionType;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.SetJoin;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.Set;

/**
 * Especificações utilitárias para filtrar entidades Question em consultas dinâmicas
 */
public final class QuestionSpecifications {

    private QuestionSpecifications() {
    }

    public static Specification<Question> hasCertification(String certificationId) {
        return (root, query, builder) -> {
            if (!StringUtils.hasText(certificationId)) {
                return null;
            }
            return builder.equal(root.get("certification").get("id"), certificationId);
        };
    }

    public static Specification<Question> containsText(String term) {
        return (root, query, builder) -> {
            if (!StringUtils.hasText(term)) {
                return null;
            }
            String likePattern = "%" + term.trim().toLowerCase() + "%";
            return builder.like(builder.lower(root.get("content")), likePattern);
        };
    }

    public static Specification<Question> hasDifficulty(QuestionDifficulty difficulty) {
        return (root, query, builder) -> difficulty == null ? null : builder.equal(root.get("difficulty"), difficulty);
    }

    public static Specification<Question> hasDomain(String domain) {
        return (root, query, builder) -> {
            if (!StringUtils.hasText(domain)) {
                return null;
            }
            return builder.equal(root.get("domain"), domain);
        };
    }

    public static Specification<Question> hasType(QuestionType type) {
        return (root, query, builder) -> type == null ? null : builder.equal(root.get("type"), type);
    }

    public static Specification<Question> hasAnyTag(Set<String> tags) {
        return (root, query, builder) -> {
            if (tags == null || tags.isEmpty()) {
                return null;
            }
            if (query != null) {
                query.distinct(true);
            }
            SetJoin<Question, String> tagsJoin = root.joinSet("tags", JoinType.INNER);
            return tagsJoin.in(tags);
        };
    }

    public static Specification<Question> isActive(boolean active) {
        return (root, query, builder) -> builder.equal(root.get("active"), active);
    }

    public static Specification<Question> hasAnyTagAssigned() {
        return (root, query, builder) -> builder.isNotEmpty(root.get("tags"));
    }
}

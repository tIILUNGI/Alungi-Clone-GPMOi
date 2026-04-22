package com.example.portal.insight.repository;

import com.example.portal.insight.NewsletterSubscription;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewsletterSubscriptionRepository extends JpaRepository<NewsletterSubscription, String> {

    Optional<NewsletterSubscription> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<NewsletterSubscription> findByActiveTrue(Pageable pageable);

    List<NewsletterSubscription> findByActiveTrue();

    long countByActiveTrue();
}

package com.example.portal.insight.repository;

import com.example.portal.insight.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, String> {

    Optional<Author> findByName(String name);

    boolean existsByName(String name);

    long countByInsightsIsNotEmpty();
}

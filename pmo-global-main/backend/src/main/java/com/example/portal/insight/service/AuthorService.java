package com.example.portal.insight.service;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.insight.Author;
import com.example.portal.insight.dto.AuthorRequest;
import com.example.portal.insight.dto.AuthorResponse;
import com.example.portal.insight.mapper.InsightMapper;
import com.example.portal.insight.repository.AuthorRepository;
import com.example.portal.insight.repository.InsightRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final InsightRepository insightRepository;

    @Transactional(readOnly = true)
    public PageResponse<AuthorResponse> listAuthors(Pageable pageable) {
        Page<Author> page = authorRepository.findAll(pageable);
        Page<AuthorResponse> mapped = page.map(author -> {
            AuthorResponse response = InsightMapper.toAuthorResponse(author);
            response.setInsightCount(insightRepository.countByAuthorId(author.getId()));
            return response;
        });
        return new PageResponse<>(mapped);
    }

    @Transactional(readOnly = true)
    public List<AuthorResponse> listAllAuthors() {
        return authorRepository.findAll().stream()
                .map(author -> {
                    AuthorResponse response = InsightMapper.toAuthorResponse(author);
                    response.setInsightCount(insightRepository.countByAuthorId(author.getId()));
                    return response;
                })
                .toList();
    }

    @Transactional(readOnly = true)
    public AuthorResponse getAuthorById(String id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Autor não encontrado"));
        AuthorResponse response = InsightMapper.toAuthorResponse(author);
        response.setInsightCount(insightRepository.countByAuthorId(author.getId()));
        return response;
    }

    public AuthorResponse createAuthor(AuthorRequest request) {
        Author author = Author.builder()
                .name(request.getName())
                .role(request.getRole())
                .avatar(request.getAvatar())
                .bio(request.getBio())
                .build();

        Author saved = authorRepository.save(author);
        log.info("Autor criado: {} (ID: {})", saved.getName(), saved.getId());
        return InsightMapper.toAuthorResponse(saved);
    }

    public AuthorResponse updateAuthor(String id, AuthorRequest request) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Autor não encontrado"));

        author.setName(request.getName());
        author.setRole(request.getRole());
        author.setAvatar(request.getAvatar());
        author.setBio(request.getBio());

        Author saved = authorRepository.save(author);
        log.info("Autor atualizado: {} (ID: {})", saved.getName(), saved.getId());
        AuthorResponse response = InsightMapper.toAuthorResponse(saved);
        response.setInsightCount(insightRepository.countByAuthorId(id));
        return response;
    }

    public void deleteAuthor(String id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Autor não encontrado"));

        long insightCount = insightRepository.countByAuthorId(id);
        if (insightCount > 0) {
            throw new BadRequestException("Não é possível eliminar um autor com " + insightCount + " insights associados");
        }

        log.info("Eliminando autor: {} (ID: {})", author.getName(), id);
        authorRepository.delete(author);
    }
}

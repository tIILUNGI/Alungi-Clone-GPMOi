package com.example.portal.insight.api.admin;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.insight.dto.AuthorRequest;
import com.example.portal.insight.dto.AuthorResponse;
import com.example.portal.insight.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/authors")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - Authors", description = "Administrative management of insight authors")
public class AuthorAdminController {

    private final AuthorService authorService;

    @GetMapping
    @Operation(summary = "List all authors")
    public List<AuthorResponse> listAuthors() {
        return authorService.listAllAuthors();
    }

    @GetMapping("/paged")
    @Operation(summary = "List authors with pagination")
    public PageResponse<AuthorResponse> listAuthorsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));
        return authorService.listAuthors(pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get author detail")
    public AuthorResponse getAuthor(@PathVariable String id) {
        return authorService.getAuthorById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new author")
    public AuthorResponse createAuthor(@Valid @RequestBody AuthorRequest request) {
        return authorService.createAuthor(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing author")
    public AuthorResponse updateAuthor(@PathVariable String id, @Valid @RequestBody AuthorRequest request) {
        return authorService.updateAuthor(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an author")
    public void deleteAuthor(@PathVariable String id) {
        authorService.deleteAuthor(id);
    }
}

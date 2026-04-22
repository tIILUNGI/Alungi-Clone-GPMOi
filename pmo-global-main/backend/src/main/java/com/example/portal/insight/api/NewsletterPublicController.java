package com.example.portal.insight.api;

import com.example.portal.common.dto.ApiResponse;
import com.example.portal.insight.dto.NewsletterSubscribeRequest;
import com.example.portal.insight.service.NewsletterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/newsletter")
@RequiredArgsConstructor
@Tag(name = "Newsletter (Public)", description = "Newsletter subscription endpoints")
public class NewsletterPublicController {

    private final NewsletterService newsletterService;

    @PostMapping("/subscribe")
    @Operation(summary = "Subscribe to the newsletter")
    public ResponseEntity<ApiResponse> subscribe(@Valid @RequestBody NewsletterSubscribeRequest request) {
        newsletterService.subscribe(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.builder().success(true).message("Successfully subscribed.").build());
    }
}

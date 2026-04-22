package com.example.portal.insight.api.admin;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.insight.dto.NewsletterSubscriberResponse;
import com.example.portal.insight.service.NewsletterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/newsletter")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - Newsletter", description = "Administrative management of newsletter subscriptions")
public class NewsletterAdminController {

    private final NewsletterService newsletterService;

    @GetMapping("/subscribers")
    @Operation(summary = "List newsletter subscribers with pagination")
    public PageResponse<NewsletterSubscriberResponse> listSubscribers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "subscribedAt"));
        return newsletterService.listSubscribers(pageable);
    }

    @GetMapping("/subscribers/export")
    @Operation(summary = "Export active subscribers as CSV")
    public ResponseEntity<String> exportSubscribers() {
        List<NewsletterSubscriberResponse> subscribers = newsletterService.exportSubscribers();
        StringBuilder csv = new StringBuilder("email,subscribed_at,active\n");
        for (NewsletterSubscriberResponse s : subscribers) {
            csv.append(String.format("%s,%s,%s\n", s.getEmail(), s.getSubscribedAt(), s.isActive()));
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=newsletter_subscribers.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csv.toString());
    }

    @DeleteMapping("/subscribers/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deactivate a newsletter subscriber")
    public void removeSubscriber(@PathVariable String id) {
        newsletterService.removeSubscriber(id);
    }
}

package com.example.portal.insight.service;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.insight.NewsletterSubscription;
import com.example.portal.insight.dto.NewsletterSubscribeRequest;
import com.example.portal.insight.dto.NewsletterSubscriberResponse;
import com.example.portal.insight.repository.NewsletterSubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class NewsletterService {

    private final NewsletterSubscriptionRepository subscriptionRepository;

    public void subscribe(NewsletterSubscribeRequest request) {
        String email = request.getEmail().toLowerCase().trim();
        Optional<NewsletterSubscription> existing = subscriptionRepository.findByEmail(email);

        if (existing.isPresent()) {
            if (existing.get().isActive()) {
                throw new BadRequestException("Email already subscribed.");
            }
            // Reactivate
            existing.get().setActive(true);
            subscriptionRepository.save(existing.get());
            log.info("Newsletter subscription reactivated: {}", email);
            return;
        }

        NewsletterSubscription subscription = NewsletterSubscription.builder()
                .email(email)
                .active(true)
                .build();
        subscriptionRepository.save(subscription);
        log.info("Newsletter subscription created: {}", email);
    }

    @Transactional(readOnly = true)
    public PageResponse<NewsletterSubscriberResponse> listSubscribers(Pageable pageable) {
        Page<NewsletterSubscription> page = subscriptionRepository.findAll(pageable);
        Page<NewsletterSubscriberResponse> mapped = page.map(this::toResponse);
        return new PageResponse<>(mapped);
    }

    @Transactional(readOnly = true)
    public List<NewsletterSubscriberResponse> exportSubscribers() {
        return subscriptionRepository.findByActiveTrue().stream()
                .map(this::toResponse)
                .toList();
    }

    public void removeSubscriber(String id) {
        NewsletterSubscription subscription = subscriptionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Subscriber not found"));
        subscription.setActive(false);
        subscriptionRepository.save(subscription);
        log.info("Newsletter subscriber deactivated: {}", subscription.getEmail());
    }

    @Transactional(readOnly = true)
    public long getActiveCount() {
        return subscriptionRepository.countByActiveTrue();
    }

    private NewsletterSubscriberResponse toResponse(NewsletterSubscription subscription) {
        return NewsletterSubscriberResponse.builder()
                .id(subscription.getId())
                .email(subscription.getEmail())
                .subscribedAt(subscription.getSubscribedAt())
                .active(subscription.isActive())
                .build();
    }
}

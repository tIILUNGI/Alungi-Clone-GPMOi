package com.example.portal.partner.service;

import com.example.portal.exception.NotFoundException;
import com.example.portal.partner.PartnerApplication;
import com.example.portal.partner.PartnershipBenefit;
import com.example.portal.partner.dto.PartnerApplicationRequest;
import com.example.portal.partner.dto.PartnerApplicationResponse;
import com.example.portal.partner.dto.PartnerApplicationSummaryResponse;
import com.example.portal.partner.repository.PartnerApplicationRepository;
import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.repository.UserRepository;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.Instant;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PartnerApplicationService {

    private final PartnerApplicationRepository repository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    private static final DateTimeFormatter SUBMISSION_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss 'UTC'")
            .withZone(ZoneId.of("UTC"));

    public PartnerApplicationResponse submitApplication(PartnerApplicationRequest request) {
        PartnerApplication entity = PartnerApplication.builder()
                .legalOrganizationName(request.legalOrganizationName())
                .tradingName(request.tradingName())
                .countryOfRegistration(request.countryOfRegistration())
                .yearEstablished(request.yearEstablished())
                .organizationType(request.organizationType())
                .website(request.website())
                .headquartersAddress(request.headquartersAddress())
                .phoneNumber(request.phoneNumber())
                .generalEmailContact(request.generalEmailContact())
                .primaryContactName(request.primaryContactName())
                .primaryContactTitle(request.primaryContactTitle())
                .primaryContactPhone(request.primaryContactPhone())
                .primaryContactEmail(request.primaryContactEmail())
                .partnershipCategory(request.partnershipCategory())
                .partnershipRationale(request.partnershipRationale())
                .benefits(new LinkedHashSet<>(request.benefits()))
                .authorizedRepresentativeName(request.authorizedRepresentativeName())
                .authorizedRepresentativeTitle(request.authorizedRepresentativeTitle())
                .acknowledgedTerms(request.acknowledgedTerms())
                .build();

        PartnerApplication saved = repository.save(entity);
        notifyAdministrators(saved);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PartnerApplicationSummaryResponse> listApplications() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "submittedAt")).stream()
                .map(this::toSummary)
                .toList();
    }

    @Transactional(readOnly = true)
    public PartnerApplicationResponse getApplication(String id) {
        PartnerApplication application = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Partner application not found"));
        return toResponse(application);
    }

    private PartnerApplicationResponse toResponse(PartnerApplication entity) {
        return new PartnerApplicationResponse(
                entity.getId(),
                entity.getLegalOrganizationName(),
                entity.getTradingName(),
                entity.getCountryOfRegistration(),
                entity.getYearEstablished(),
                entity.getOrganizationType(),
                entity.getWebsite(),
                entity.getHeadquartersAddress(),
                entity.getPhoneNumber(),
                entity.getGeneralEmailContact(),
                entity.getPrimaryContactName(),
                entity.getPrimaryContactTitle(),
                entity.getPrimaryContactPhone(),
                entity.getPrimaryContactEmail(),
                entity.getPartnershipCategory(),
                entity.getPartnershipRationale(),
                entity.getBenefits(),
                entity.getAuthorizedRepresentativeName(),
                entity.getAuthorizedRepresentativeTitle(),
                entity.isAcknowledgedTerms(),
                entity.getSubmittedAt(),
                entity.getUpdatedAt()
        );
    }

    private PartnerApplicationSummaryResponse toSummary(PartnerApplication entity) {
        return new PartnerApplicationSummaryResponse(
                entity.getId(),
                entity.getLegalOrganizationName(),
                entity.getTradingName(),
                entity.getCountryOfRegistration(),
                entity.getPartnershipCategory(),
                entity.getPrimaryContactName(),
                entity.getPrimaryContactEmail(),
                entity.getPrimaryContactPhone(),
                entity.getSubmittedAt()
        );
    }

    private void notifyAdministrators(PartnerApplication application) {
        List<User> admins = userRepository.findByRoleAndDeletedFalse(UserRole.ADMIN);
        if (admins.isEmpty()) {
            log.warn("partner.application.notification.skipped.no_admins applicationId={}", application.getId());
            return;
        }

        String subjectFragment = safeSubjectFragment(application.getLegalOrganizationName());
        String title = "New Partner Application - " + subjectFragment;
        String content = buildAdminNotificationMessage(application);

        admins.forEach(admin -> notificationService.sendNotification(
            admin.getId(),
            title,
            content,
            NotificationType.APPLICATION_STATUS,
            "/admin/partners/" + application.getId(),
            "View Application",
            "PARTNER_APPLICATION",
            application.getId()
        ));

        log.info("partner.application.notification.sent applicationId={} recipients={}", application.getId(), admins.size());
    }

    private String buildAdminNotificationMessage(PartnerApplication application) {
        String submittedAt = SUBMISSION_FORMATTER.format(application.getSubmittedAt() != null ? application.getSubmittedAt() : Instant.now());

        StringBuilder builder = new StringBuilder();
        builder.append("A new partner application was submitted via the public form.\n\n");
        Map<String, String> details = new LinkedHashMap<>();
        details.put("Legal organization name", formatValue(application.getLegalOrganizationName()));
        details.put("Trading name", formatOptional(application.getTradingName()));
        details.put("Country of registration", formatValue(application.getCountryOfRegistration()));
        details.put("Year established", application.getYearEstablished() != null ? application.getYearEstablished().toString() : "Not provided");
        details.put("Organization type", formatEnum(application.getOrganizationType()));
        details.put("Website", formatOptional(application.getWebsite()));
        details.put("Headquarters address", formatOptional(application.getHeadquartersAddress()));
        details.put("General email", formatOptional(application.getGeneralEmailContact()));
        details.put("Phone number", formatOptional(application.getPhoneNumber()));
        details.put("Primary contact name", formatValue(application.getPrimaryContactName()));
        details.put("Primary contact title", formatOptional(application.getPrimaryContactTitle()));
        details.put("Primary contact phone", formatOptional(application.getPrimaryContactPhone()));
        details.put("Primary contact email", formatValue(application.getPrimaryContactEmail()));
        details.put("Partnership category", formatEnum(application.getPartnershipCategory()));
        details.put("Partner benefits of interest", formatBenefits(application.getBenefits()));
        details.put("Partnership rationale", formatMultiline(application.getPartnershipRationale()));
        details.put("Authorized representative name", formatValue(application.getAuthorizedRepresentativeName()));
        details.put("Authorized representative title", formatValue(application.getAuthorizedRepresentativeTitle()));
        details.put("Terms acknowledged", application.isAcknowledgedTerms() ? "Yes" : "No");
        details.put("Submitted at", submittedAt);

        details.forEach((label, value) -> builder.append(label).append(": ").append(value).append("\n"));

        builder.append("\nSign in to the admin portal to review and assign the application.");
        return builder.toString();
    }

    private String formatOptional(String value) {
        return formatValue(value);
    }

    private String formatValue(String value) {
        return StringUtils.hasText(value) ? value.trim() : "Not provided";
    }

    private String formatEnum(Enum<?> value) {
        if (value == null) {
            return "Not provided";
        }
        return Arrays.stream(value.name().toLowerCase().split("_"))
                .filter(StringUtils::hasText)
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(Collectors.joining(" "));
    }

    private String formatBenefits(Set<PartnershipBenefit> benefits) {
        if (benefits == null || benefits.isEmpty()) {
            return "Not provided";
        }
        return benefits.stream()
                .map(this::formatEnum)
                .collect(Collectors.joining(", "));
    }

    private String formatMultiline(String value) {
        return formatValue(value);
    }

    private String safeSubjectFragment(String value) {
        String cleaned = StringUtils.hasText(value) ? value.trim() : "Partner";
        return cleaned.length() > 60 ? cleaned.substring(0, 60) : cleaned;
    }
}

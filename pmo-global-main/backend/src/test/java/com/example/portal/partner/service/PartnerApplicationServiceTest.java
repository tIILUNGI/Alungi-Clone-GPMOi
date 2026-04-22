package com.example.portal.partner.service;

import com.example.portal.exception.NotFoundException;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.partner.OrganizationType;
import com.example.portal.partner.PartnerApplication;
import com.example.portal.partner.PartnershipBenefit;
import com.example.portal.partner.PartnershipCategory;
import com.example.portal.partner.dto.PartnerApplicationRequest;
import com.example.portal.partner.repository.PartnerApplicationRepository;
import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PartnerApplicationServiceTest {

    @Mock
    private PartnerApplicationRepository repository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private PartnerApplicationService service;

    @Test
    @DisplayName("submitApplication should persist and return response")
    void submitApplicationPersists() {
        PartnerApplicationRequest request = sampleRequest();
        PartnerApplication saved = sampleEntity();
        when(repository.save(any(PartnerApplication.class))).thenReturn(saved);
        when(userRepository.findByRoleAndDeletedFalse(UserRole.ADMIN)).thenReturn(List.of(sampleAdminUser()));

        var response = service.submitApplication(request);

        verify(repository).save(any(PartnerApplication.class));
        assertThat(response.id()).isEqualTo(saved.getId());
        assertThat(response.legalOrganizationName()).isEqualTo(saved.getLegalOrganizationName());
        assertThat(response.benefits()).containsExactlyElementsOf(saved.getBenefits());

        ArgumentCaptor<String> titleCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> contentCaptor = ArgumentCaptor.forClass(String.class);
        verify(notificationService).sendNotification(
            eq("admin-1"),
            titleCaptor.capture(),
            contentCaptor.capture(),
            eq(NotificationType.APPLICATION_STATUS),
            eq("/admin/partners/" + saved.getId()),
            eq("View Application"),
            eq("PARTNER_APPLICATION"),
            eq(saved.getId())
        );
        assertThat(titleCaptor.getValue()).contains("New Partner Application");
        assertThat(contentCaptor.getValue()).contains("A new partner application was submitted");
    }

    @Test
    @DisplayName("submitApplication should skip notifications when no admins exist")
    void submitApplicationSkipsNotificationsWithoutAdmins() {
        PartnerApplicationRequest request = sampleRequest();
        PartnerApplication saved = sampleEntity();
        when(repository.save(any(PartnerApplication.class))).thenReturn(saved);
        when(userRepository.findByRoleAndDeletedFalse(UserRole.ADMIN)).thenReturn(List.of());

        service.submitApplication(request);

        verify(notificationService, never()).sendNotification(any(), any(), any(), any(), any(), any(), any(), any());
    }

    @Test
    @DisplayName("listApplications should return ordered summary list")
    void listApplicationsReturnsSummary() {
        PartnerApplication entity = sampleEntity();
        when(repository.findAll(Sort.by(Sort.Direction.DESC, "submittedAt"))).thenReturn(List.of(entity));

        var result = service.listApplications();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).legalOrganizationName()).isEqualTo(entity.getLegalOrganizationName());
    }

    @Test
    @DisplayName("getApplication should throw when not found")
    void getApplicationNotFound() {
        when(repository.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getApplication("missing"))
                .isInstanceOf(NotFoundException.class);
    }

    private PartnerApplicationRequest sampleRequest() {
        return new PartnerApplicationRequest(
                "Legal Name",
                "Brand",
                "Portugal",
                2012,
                OrganizationType.TRAINING_PROVIDER,
                "https://example.org",
                "Address",
                "+351 21 000 0000",
                "info@example.org",
                "Ana Silva",
                "Director",
                "+351 91 222 3333",
                "ana.silva@example.org",
                PartnershipCategory.ACCREDITED_TRAINING_AND_EXAM_PARTNER,
                "We intend to expand certifications across our network.",
                Set.of(PartnershipBenefit.CERTIFICATION_DISCOUNTS),
                "Carlos Silva",
                "CEO",
                true
        );
    }

    private PartnerApplication sampleEntity() {
        return PartnerApplication.builder()
                .id("app-123")
                .legalOrganizationName("Legal Name")
                .tradingName("Brand")
                .countryOfRegistration("Portugal")
                .yearEstablished(2012)
                .organizationType(OrganizationType.TRAINING_PROVIDER)
                .website("https://example.org")
                .headquartersAddress("Address")
                .phoneNumber("+351 21 000 0000")
                .generalEmailContact("info@example.org")
                .primaryContactName("Ana Silva")
                .primaryContactTitle("Director")
                .primaryContactPhone("+351 91 222 3333")
                .primaryContactEmail("ana.silva@example.org")
                .partnershipCategory(PartnershipCategory.ACCREDITED_TRAINING_AND_EXAM_PARTNER)
                .partnershipRationale("We intend to expand certifications across our network.")
                .benefits(Set.of(PartnershipBenefit.CERTIFICATION_DISCOUNTS))
                .authorizedRepresentativeName("Carlos Silva")
                .authorizedRepresentativeTitle("CEO")
                .acknowledgedTerms(true)
                .submittedAt(Instant.parse("2025-01-01T10:15:30Z"))
                .updatedAt(Instant.parse("2025-01-01T10:15:30Z"))
                .build();
    }

    private User sampleAdminUser() {
        return User.builder()
                .id("admin-1")
                .name("Admin User")
                .email("admin@example.org")
                .password("secret")
                .role(UserRole.ADMIN)
                .build();
    }
}

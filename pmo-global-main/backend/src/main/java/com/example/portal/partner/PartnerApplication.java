package com.example.portal.partner;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "partner_applications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "legal_name", nullable = false, length = 200)
    private String legalOrganizationName;

    @Column(name = "trading_name", length = 200)
    private String tradingName;

    @Column(name = "registration_country", nullable = false, length = 120)
    private String countryOfRegistration;

    @Column(name = "year_established")
    private Integer yearEstablished;

    @Enumerated(EnumType.STRING)
    @Column(name = "organization_type", nullable = false, length = 60)
    private OrganizationType organizationType;

    @Column(name = "website", length = 255)
    private String website;

    @Column(name = "hq_address", length = 500)
    private String headquartersAddress;

    @Column(name = "phone_number", length = 60)
    private String phoneNumber;

    @Column(name = "general_email", length = 180)
    private String generalEmailContact;

    @Column(name = "primary_contact_name", nullable = false, length = 150)
    private String primaryContactName;

    @Column(name = "primary_contact_title", length = 120)
    private String primaryContactTitle;

    @Column(name = "primary_contact_phone", length = 60)
    private String primaryContactPhone;

    @Column(name = "primary_contact_email", nullable = false, length = 180)
    private String primaryContactEmail;

    @Enumerated(EnumType.STRING)
    @Column(name = "partnership_category", nullable = false, length = 80)
    private PartnershipCategory partnershipCategory;

    @Lob
    @Column(name = "partnership_rationale", nullable = false)
    private String partnershipRationale;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "partner_application_benefits", joinColumns = @JoinColumn(name = "application_id"))
    @Column(name = "benefit", nullable = false, length = 100)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Set<PartnershipBenefit> benefits = new LinkedHashSet<>();

    @Column(name = "authorized_representative_name", nullable = false, length = 150)
    private String authorizedRepresentativeName;

    @Column(name = "authorized_representative_title", nullable = false, length = 120)
    private String authorizedRepresentativeTitle;

    @Column(name = "acknowledged_terms", nullable = false)
    private boolean acknowledgedTerms;

    @Column(name = "submitted_at", nullable = false, updatable = false)
    private Instant submittedAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @PrePersist
    void onCreate() {
        this.submittedAt = Instant.now();
        this.updatedAt = this.submittedAt;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }
}

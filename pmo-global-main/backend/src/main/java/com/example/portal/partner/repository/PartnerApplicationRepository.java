package com.example.portal.partner.repository;

import com.example.portal.partner.PartnerApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerApplicationRepository extends JpaRepository<PartnerApplication, String> {
}

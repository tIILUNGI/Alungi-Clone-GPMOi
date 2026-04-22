# Certification Entity Repository Analysis

## Overview
This document contains a comprehensive list of all repository interfaces that reference the Certification entity in the backend codebase. It includes the full import paths and methods required to delete all records where `certification_id` matches.

---

## 1. Material Repository
**File Path:** `com.example.portal.material.repository.MaterialRepository`

**Import Path:**
```java
import com.example.portal.material.repository.MaterialRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)
- Methods that access it:
  - `findByCertification(Certification certification)`
  - `findByCertificationAndActiveTrue(Certification certification)`
  - `findByCertificationAndActiveTrueOrderByDisplayOrderAsc(Certification certification)`
  - `findByCertificationAndActiveTrueAndPublicAccessTrue(Certification certification)`
  - `findByCertificationAndMaterialTypeAndActiveTrue(Certification certification, MaterialType materialType)`
  - `findByCertificationAndModuleAndActiveTrue(Certification certification, String module)`
  - `findByCertificationAndRequiresExamApplicationFalseAndActiveTrue(Certification certification)`
  - `findByCertificationAndRequiresTrainingFalseAndActiveTrue(Certification certification)`

**Deletion Method:**
```java
// Method 1: By Certification object
Long deleteCountBymatRequest: Use Spring Data JPA's deleteBy methods
List<Material> materials = materialRepository.findByCertification(certification);
materialRepository.deleteAll(materials);

// Method 2: Using custom delete (preferred for performance)
// Add custom method to MaterialRepositoryCustom interface:
// Long deleteByCertificationId(String certificationId);
```

---

## 2. Question Repository
**File Path:** `com.example.portal.question.repository.QuestionRepository`

**Import Path:**
```java
import com.example.portal.question.repository.QuestionRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)
- Methods that access it:
  - `findByCertification(Certification certification)`
  - `findByCertificationAndActiveTrue(Certification certification)`
  - `findByCertificationAndActiveTrue(Certification certification, Pageable pageable)`
  - `findByCertificationAndDomainAndActiveTrue(Certification certification, String domain)`
  - `findByCertificationAndDifficultyAndActiveTrue(Certification certification, QuestionDifficulty difficulty)`
  - `findByCertificationAndTypeAndActiveTrue(Certification certification, QuestionType type)`
  - `findByCertificationAndDomainAndDifficultyAndActiveTrue(Certification certification, String domain, QuestionDifficulty difficulty)`
  - `findRandomByCertificationAndDomain(Certification certification, String domain, Pageable pageable)`

**Deletion Method:**
```java
List<Question> questions = questionRepository.findByCertification(certification);
questionRepository.deleteAll(questions);
```

---

## 3. ExamTemplate Repository
**File Path:** `com.example.portal.exam.repository.ExamTemplateRepository`

**Import Path:**
```java
import com.example.portal.exam.repository.ExamTemplateRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)
- Methods that access it:
  - `findByCertificationAndActiveTrue(Certification certification)`
  - `findByCertificationAndVersionNumberAndActiveTrue(Certification certification, String versionNumber)`
  - `findLatestActiveByCertification(Certification certification)` - @Query with JOIN FETCH
  - `countByCertificationAndActiveTrue(Certification certification)`
  - `existsByCertificationAndActiveTrue(Certification certification)`
  - `findActiveByCertificationId(String certificationId)` - @Query with JOIN FETCH

**Deletion Method:**
```java
List<ExamTemplate> templates = examTemplateRepository.findByCertificationAndActiveTrue(certification);
examTemplateRepository.deleteAll(templates);

// For all templates regardless of active status:
List<ExamTemplate> allTemplates = examTemplateRepository.findAll().stream()
    .filter(t -> t.getCertification().equals(certification))
    .collect(Collectors.toList());
examTemplateRepository.deleteAll(allTemplates);
```

---

## 4. ExamSession Repository
**File Path:** `com.example.portal.exam.repository.ExamSessionRepository`

**Import Path:**
```java
import com.example.portal.exam.repository.ExamSessionRepository;
```

**Certification References:**
- Direct Property: `certification` (Certification entity)
- Indirect Property: `template.certification` (ExamTemplate -> Certification)

**Methods that access certification directly:**
  - `findByCertificationAndStatus(Certification certification, ExamSessionStatus status)`
  - `findByCertificationWithRelations(Certification certification, Pageable pageable)` - @Query with JOIN FETCH
  - `findByCertification(Certification certification, Pageable pageable)`
  - `countByCertificationAndStatus(Certification certification, ExamSessionStatus status)`

**Methods that access via template.certification:**
  - `countByTemplateCertificationId(String certificationId)` - @Query with t.template.certification.id

**Deletion Method:**
```java
// Delete sessions directly associated with certification
List<ExamSession> sessions = examSessionRepository.findByCertification(certification, Pageable.unpaged());
examSessionRepository.deleteAll(sessions);

// Delete sessions via template certification association (if needed)
@Query("DELETE FROM ExamSession s WHERE s.template.certification.id = :certificationId")
void deleteByTemplateCertificationId(@Param("certificationId") String certificationId);
```

---

## 5. ExamAssignment Repository
**File Path:** `com.example.portal.exam.repository.ExamAssignmentRepository`

**Import Path:**
```java
import com.example.portal.exam.repository.ExamAssignmentRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity) - Direct assignment property
- Indirect: Via `session.certification`

**Methods that access certification:**
  - Uses certification in fetch joins:
    - `findAllWithUserAndCertification(Pageable pageable)` - @Query with LEFT JOIN FETCH
    - `findByStatusWithUserAndCertification(ExamAssignmentStatus status, Pageable pageable)` - @Query
    - `findByUserWithUserAndCertification(User user, Pageable pageable)` - @Query

**Deletion Method:**
```java
// Find all assignments with specific certification
@Query("SELECT a FROM ExamAssignment a WHERE a.certification = :certification")
List<ExamAssignment> findByCertification(@Param("certification") Certification certification);

// Delete via custom method
List<ExamAssignment> assignments = examAssignmentRepository.findByCertification(certification);
examAssignmentRepository.deleteAll(assignments);
```

---

## 6. Attempt Repository
**File Path:** `com.example.portal.exam.repository.AttemptRepository`

**Import Path:**
```java
import com.example.portal.exam.repository.AttemptRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)

**Methods that access certification:**
  - `findByUserAndCertification(User user, Certification certification)`
  - `findByUserAndCertificationAndAttemptType(User user, Certification certification, AttemptType attemptType)`
  - `findByCertification(Certification certification, Pageable pageable)`

**Deletion Method:**
```java
// Delete all attempts for a certification
Page<Attempt> attempts = attemptRepository.findByCertification(certification, Pageable.unpaged());
attemptRepository.deleteAll(attempts.getContent());

// Or using custom method
@Query("DELETE FROM Attempt a WHERE a.certification = :certification")
void deleteByCertification(@Param("certification") Certification certification);
```

---

## 7. ElearningCourse Repository
**File Path:** `com.example.portal.elearning.repository.ElearningCourseRepository`

**Import Path:**
```java
import com.example.portal.elearning.repository.ElearningCourseRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)

**Methods that access certification:**
  - `findByCertificationId(String certificationId)` - @Query
  - `findByCertificationIdAndStatus(String certificationId, ElearningCourseStatus status)` - @Query
  - `existsByCertificationIdAndStatus(String certificationId, ElearningCourseStatus status)`
  - `countByCertificationId(String certificationId)`

**Deletion Method:**
```java
// Using certification ID directly
List<ElearningCourse> courses = elearningCourseRepository.findByCertificationId(certificationId);
elearningCourseRepository.deleteAll(courses);

// Or add custom method
@Query("DELETE FROM ElearningCourse c WHERE c.certification.id = :certificationId")
void deleteByCertificationId(@Param("certificationId") String certificationId);
```

---

## 8. Certificate Repository
**File Path:** `com.example.portal.certificate.repository.CertificateRepository`

**Import Path:**
```java
import com.example.portal.certificate.repository.CertificateRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)

**Methods that access certification:**
  - `findByCertification(Certification certification)`
  - `findByCertificationAndStatus(Certification certification, CertificateStatus status)`
  - `findByCertification(Certification certification, Pageable pageable)` - Paginated

**Deletion Method:**
```java
// Delete all certificates for a certification
List<Certificate> certificates = certificateRepository.findByCertification(certification);
certificateRepository.deleteAll(certificates);

// Or using custom method
@Query("DELETE FROM Certificate c WHERE c.certification = :certification")
void deleteByCertification(@Param("certification") Certification certification);
```

---

## 9. CertificateTemplate Repository
**File Path:** `com.example.portal.certificate.repository.CertificateTemplateRepository`

**Import Path:**
```java
import com.example.portal.certificate.repository.CertificateTemplateRepository;
```

**Certification Reference:**
- Property: `certification` (Certification entity)

**Methods that access certification:**
  - `findByCertification(Certification certification)` - @EntityGraph
  - `findByCertificationAndActiveTrue(Certification certification)` - @EntityGraph
  - `findByCertificationAndNameAndActiveTrue(Certification certification, String name)`
  - `findLatestActiveByCertification(Certification certification)` - @Query
  - `countByCertificationAndActiveTrue(Certification certification)`
  - `existsByCertificationAndActiveTrue(Certification certification)`
  - `findFirstByCertificationAndActiveTrueOrderByCreatedAtDesc(Certification certification)` - @EntityGraph

**Deletion Method:**
```java
// Delete all templates for a certification
List<CertificateTemplate> templates = certificateTemplateRepository.findByCertification(certification);
certificateTemplateRepository.deleteAll(templates);

// Or using custom method
@Query("DELETE FROM CertificateTemplate t WHERE t.certification = :certification")
void deleteByCertification(@Param("certification") Certification certification);
```

---

## Summary Table

| Entity | Repository | Import Path | Deletion Method | Notes |
|--------|-----------|-------------|-----------------|-------|
| Material | MaterialRepository | com.example.portal.material.repository | deleteAll(findByCertification(cert)) | 8 certification-related methods |
| Question | QuestionRepository | com.example.portal.question.repository | deleteAll(findByCertification(cert)) | 7 certification-related methods |
| ExamTemplate | ExamTemplateRepository | com.example.portal.exam.repository | deleteAll(findAll()) filtered | 6 certification-related methods |
| ExamSession | ExamSessionRepository | com.example.portal.exam.repository | deleteAll(findByCertification(cert)) | Direct + indirect via template |
| ExamAssignment | ExamAssignmentRepository | com.example.portal.exam.repository | deleteAll(findByCertification(cert)) | Requires custom finder |
| Attempt | AttemptRepository | com.example.portal.exam.repository | deleteAll(findByCertification(cert)) | 3 certification-related methods |
| ElearningCourse | ElearningCourseRepository | com.example.portal.elearning.repository | deleteAll(findByCertificationId(id)) | Uses certificationId parameter |
| Certificate | CertificateRepository | com.example.portal.certificate.repository | deleteAll(findByCertification(cert)) | 3 certification-related methods |
| CertificateTemplate | CertificateTemplateRepository | com.example.portal.certificate.repository | deleteAll(findByCertification(cert)) | 7 certification-related methods |

---

## Recommended Deletion Order

To maintain referential integrity, follow this deletion order:

1. **Attempt** - Delete exam attempts (depends on certification)
2. **ExamAssignment** - Delete exam assignments (may reference attempts)
3. **ExamSession** - Delete exam sessions (may reference assignments)
4. **ExamTemplate** - Delete exam templates (may reference sessions)
5. **Certificate** - Delete issued certificates (depends on certification)
6. **CertificateTemplate** - Delete certificate templates (depends on certification)
7. **ElearningCourse** - Delete e-learning courses (depends on certification)
8. **Question** - Delete questions (depends on certification)
9. **Material** - Delete materials (depends on certification)
10. **Certification** - Delete certification entity itself

---

## Cascade Configuration Notes

Check the Certification entity and related entity mappings for:
- `@OneToMany(cascade = CascadeType.DELETE)`
- `@OneToMany(cascade = CascadeType.ALL)`
- `orphanRemoval = true`

If cascade is properly configured, deleting the Certification entity may automatically delete related entities.

---

## Performance Considerations

- For large datasets, consider using batch operations
- Use custom `@Query` methods with DELETE statements instead of fetching and deleting
- Consider implementing soft deletes (active flag) instead of hard deletes for audit trails
- Add transaction management with appropriate isolation levels


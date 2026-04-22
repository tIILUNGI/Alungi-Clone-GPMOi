package com.example.portal.user.repository;

import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    
    // Basic queries with soft delete support
    @Query("SELECT u FROM User u WHERE u.deleted = false AND u.email = :email")
    Optional<User> findByEmailAndDeletedFalse(@Param("email") String email);
    
    @Query("SELECT u FROM User u WHERE u.deleted = false AND u.email = :email")
    Optional<User> findByEmail(@Param("email") String email);
    
    @Query("SELECT u FROM User u WHERE u.deleted = false AND u.id = :id")
    Optional<User> findByIdAndDeletedFalse(@Param("id") String id);
    
    @Query("SELECT u FROM User u WHERE u.deleted = true AND u.id = :id")
    Optional<User> findByIdAndDeletedTrue(@Param("id") String id);
    
    @Query("SELECT u FROM User u WHERE u.deleted = false")
    Page<User> findAllByDeletedFalse(Pageable pageable);
    
    @Query("SELECT u FROM User u WHERE u.deleted = true")
    Page<User> findAllByDeletedTrue(Pageable pageable);
    
    @Query("SELECT u FROM User u WHERE u.deleted = false AND u.role = :role")
    List<User> findByRoleAndDeletedFalse(@Param("role") UserRole role);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false")
    long countByDeletedFalse();
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = true")
    long countByDeletedTrue();
    
    // Override default methods to respect soft delete
    @Override
    @Query("SELECT u FROM User u WHERE u.deleted = false")
    @NonNull
    List<User> findAll();
    
    @Override
    @Query("SELECT u FROM User u WHERE u.deleted = false")
    @NonNull
    Page<User> findAll(@NonNull Pageable pageable);
    
    @Override
    @Query("SELECT u FROM User u WHERE u.deleted = false AND u.id = :id")
    @NonNull
    Optional<User> findById(@NonNull @Param("id") String id);
    
    // Count methods with soft delete support
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.role = :role")
    long countByRole(@Param("role") UserRole role);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.locked = true")
    long countByLockedTrue();
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.locked = false")
    long countByLockedFalse();
    
    // Enhanced search with soft delete support
    @Query("SELECT u FROM User u WHERE u.deleted = false AND (:q IS NULL OR lower(u.name) LIKE lower(concat('%',:q,'%')) OR lower(u.email) LIKE lower(concat('%',:q,'%'))) AND (:role IS NULL OR u.role = :role) AND (:from IS NULL OR u.createdAt >= :from) AND (:to IS NULL OR u.createdAt <= :to)")
    Page<User> search(@Param("q") String q, @Param("role") UserRole role, @Param("from") Instant from, @Param("to") Instant to, Pageable pageable);
    
    // Soft delete operation
    @Modifying
    @Query("UPDATE User u SET u.deleted = true, u.deletedAt = :deletedAt WHERE u.id = :id")
    int softDeleteById(@Param("id") String id, @Param("deletedAt") Instant deletedAt);
    
    // Find deleted users (for admin purposes)
    @Query("SELECT u FROM User u WHERE u.deleted = true")
    Page<User> findDeleted(Pageable pageable);
    
    // Restore soft deleted user
    @Modifying
    @Query("UPDATE User u SET u.deleted = false, u.deletedAt = null WHERE u.id = :id")
    int restoreById(@Param("id") String id);
    
    // Check if email exists (including deleted users)
    @Query("SELECT COUNT(u) > 0 FROM User u WHERE u.email = :email")
    boolean existsByEmailIncludingDeleted(@Param("email") String email);
    
    // Find active users created in the last N days
    @Query("SELECT u FROM User u WHERE u.deleted = false AND u.createdAt >= :since")
    Page<User> findActiveUsersCreatedSince(@Param("since") Instant since, Pageable pageable);
    
    // Count active users
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.locked = false")
    long countActiveUsers();
    
    // Count verified users
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.emailVerified = true")
    long countVerifiedUsers();
    
    // Count admin users
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.role = com.example.portal.user.UserRole.ADMIN")
    long countAdminUsers();
    
    // Count users registered between dates
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = false AND u.createdAt BETWEEN :startDate AND :endDate")
    long countByRegistrationDateBetween(@Param("startDate") java.time.Instant startDate, @Param("endDate") java.time.Instant endDate);
    
    // Count users by country - retorna como List de arrays para evitar problemas de mapeamento
    @Query("SELECT COALESCE(up.country, 'Unknown'), COUNT(u) FROM User u LEFT JOIN u.profile up WHERE u.deleted = false GROUP BY COALESCE(up.country, 'Unknown')")
    java.util.List<Object[]> countUsersByCountry();
    
    // Count registrations by date between range - retorna como List de arrays para evitar problemas de mapeamento
    @Query("SELECT DATE(u.createdAt) as registrationDate, COUNT(u) as userCount FROM User u WHERE u.deleted = false AND u.createdAt IS NOT NULL AND u.createdAt BETWEEN :startDate AND :endDate GROUP BY DATE(u.createdAt) ORDER BY DATE(u.createdAt)")
    java.util.List<Object[]> findRegistrationsByDateBetween(@Param("startDate") java.time.Instant startDate, @Param("endDate") java.time.Instant endDate);
}

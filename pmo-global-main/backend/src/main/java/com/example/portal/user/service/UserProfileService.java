package com.example.portal.user.service;

import com.example.portal.user.UserProfile;
import com.example.portal.user.User;
import com.example.portal.user.dto.UserProfileDtos.*;
import com.example.portal.user.repository.UserProfileRepository;
import com.example.portal.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserProfileService {
    
    private final UserProfileRepository profileRepo;
    private final UserRepository userRepo;
    
    @Value("${app.upload.avatar-dir:uploads/avatars}")
    private String avatarUploadDir;
    
    @Value("${app.upload.max-avatar-size:5242880}") // 5MB default
    private long maxAvatarSize;
    
    @Value("${app.upload.base-url:http://localhost:8080}")
    private String baseUrl;
    
    private static final List<String> ALLOWED_AVATAR_TYPES = Arrays.asList(
        "image/jpeg", "image/jpg", "image/png", "image/webp"
    );
    
    @Transactional
    public UserProfileResponse getUserProfile(String userId) {
        return profileRepo.findByUser_Id(userId)
            .map(profile -> {
                // Recalcular completude com a nova lógica (100%)
                boolean newCompleted = calculateProfileCompletion(profile);
                // Atualizar se estiver diferente do valor no banco
                if (profile.getProfileCompleted() == null || profile.getProfileCompleted() != newCompleted) {
                    profile.setProfileCompleted(newCompleted);
                    profileRepo.save(profile);
                }
                return toDto(profile);
            })
            .orElse(createEmptyProfile(userId));
    }
    
    @Transactional
    public UserProfileResponse updateUserProfile(String userId, UpdateUserProfileRequest request) {
        // Find existing profile or create new one within the same transaction
        UserProfile profile = profileRepo.findByUser_Id(userId)
            .orElse(null);
        
        if (profile == null) {
            // Create new profile if it doesn't exist
            profile = createNewProfile(userId);
        }
        
        // Update all fields (name is handled in User entity)
        profile.setDateOfBirth(request.dateOfBirth());
        profile.setPhone(request.phone());
        profile.setLinkedin(request.linkedin());
        profile.setPersonalWebsite(request.personalWebsite());
        profile.setAddress(request.address());
        profile.setCity(request.city());
        profile.setState(request.state());
        profile.setCountry(request.country());
        profile.setPostalCode(request.postalCode());
        profile.setCurrentJobTitle(request.currentJobTitle());
        profile.setCurrentCompany(request.currentCompany());
        profile.setIndustry(request.industry());
        profile.setYearsOfExperience(request.yearsOfExperience());
        profile.setEducation(request.education());
        profile.setPmoExperience(request.pmoExperience());
        profile.setCurrentPMORole(request.currentPMORole());
        profile.setAreasOfInterest(request.areasOfInterest());
        profile.setTargetCertifications(request.targetCertifications());
        profile.setMotivationForCertification(request.motivationForCertification());
        
        // Calculate profile completion
        profile.setProfileCompleted(calculateProfileCompletion(profile));
        
        UserProfile saved = profileRepo.save(profile);
        return toDto(saved);
    }
    
    private UserProfile createNewProfile(String userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> 
            new RuntimeException("User not found: " + userId));
        
        log.info("Creating new profile for user: {}", userId);
        
        // Create new profile with proper user relationship (ID will be auto-generated)
        UserProfile newProfile = new UserProfile();
        newProfile.setUser(user);      // Set the user relationship
        newProfile.setProfileCompleted(false);
        
        // Use save to persist the new profile
        UserProfile saved = profileRepo.save(newProfile);
        log.info("New profile created with ID: {}", saved.getId());
        return saved;
    }
    
    private boolean calculateProfileCompletion(UserProfile profile) {
        // Perfil completo se tiver pelo menos 80% dos campos essenciais preenchidos
        // Isso permite que o utilizador prossiga com 8 dos 10 campos obrigatórios
        return calculateProfileCompletionPercentage(profile) >= 80;
    }
    
    private int calculateProfileCompletionPercentage(UserProfile profile) {
        // Campos essenciais para candidatura de certificação
        int filledCount = 0;
        int totalRequired = 10; // Campos obrigatórios para certificação
        
        // Informações básicas (sempre presentes)
        if (isNotEmpty(profile.getUser().getName())) filledCount++;
        
        // Informações pessoais obrigatórias para certificação
        if (profile.getDateOfBirth() != null) filledCount++; // Data de nascimento
        if (isNotEmpty(profile.getPhone())) filledCount++; // Telefone
        
        // Endereço obrigatório para envio de certificado físico
        if (isNotEmpty(profile.getAddress())) filledCount++; // Endereço
        if (isNotEmpty(profile.getCity())) filledCount++; // Cidade
        if (isNotEmpty(profile.getState())) filledCount++; // Estado
        if (isNotEmpty(profile.getCountry())) filledCount++; // País
        
        // Informações profissionais obrigatórias
        if (isNotEmpty(profile.getCurrentJobTitle())) filledCount++; // Cargo atual
        if (isNotEmpty(profile.getCurrentCompany())) filledCount++; // Empresa atual
        if (profile.getYearsOfExperience() != null) filledCount++; // Anos de experiência
        
        return Math.round((filledCount * 100.0f) / totalRequired);
    }
    
    private boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    private UserProfileResponse createEmptyProfile(String userId) {
        // Get user name for empty profile
        var user = userRepo.findById(userId).orElseThrow();
        
        // Calcular porcentagem de completude (com novo cálculo de 10 campos)
        int completionPercentage = 0;
        if (isNotEmpty(user.getName())) completionPercentage += 10; // 1/10 * 100 = 10%
        
        return new UserProfileResponse(
            userId, 
            user.getName(), 
            user.getAvatarUrl(), 
            null, // dateOfBirth
            null, // phone
            null, // linkedin
            null, // personalWebsite
            null, // address
            null, // city
            null, // state
            null, // country
            null, // postalCode
            null, // currentJobTitle
            null, // currentCompany
            null, // industry
            null, // yearsOfExperience
            null, // education
            null, // pmoExperience
            null, // currentPMORole
            null, // areasOfInterest
            null, // targetCertifications
            null, // motivationForCertification
            false, // profileCompleted
            completionPercentage, // completion percentage
            null // lastUpdated
        );
    }
    
    @Transactional
    public String uploadAvatar(String userId, MultipartFile file) {
        validateAvatarFile(file);
        
        try {
            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(avatarUploadDir);
            if (!uploadPath.isAbsolute()) {
                uploadPath = Paths.get(System.getProperty("user.dir")).resolve(avatarUploadDir);
            }
            
            // Ensure all parent directories exist
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
                log.info("Created avatar upload directory: {}", uploadPath.toAbsolutePath());
            }
            
            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null && originalFilename.contains(".") 
                ? originalFilename.substring(originalFilename.lastIndexOf("."))
                : ".jpg";
            String filename = userId + "_" + UUID.randomUUID().toString() + extension;
            Path filePath = uploadPath.resolve(filename);
            
            // Save file
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            log.info("Avatar saved successfully: {} to {}", filename, uploadPath.toAbsolutePath());
            
            // Update user avatar URL
            User user = userRepo.findById(userId).orElseThrow(() -> 
                new RuntimeException("User not found"));
            
            // Delete old avatar if exists
            if (user.getAvatarUrl() != null && !user.getAvatarUrl().isEmpty()) {
                deleteAvatarFile(user.getAvatarUrl());
            }
            
            // Build full avatar URL using the API endpoint
            String avatarUrl = baseUrl + "/api/uploads/avatars/" + filename;
            user.setAvatarUrl(avatarUrl);
            userRepo.save(user);
            
            log.info("Avatar uploaded successfully for user: {} with URL: {}", userId, avatarUrl);
            return avatarUrl;
            
        } catch (IOException e) {
            log.error("Failed to upload avatar for user: {}", userId, e);
            throw new RuntimeException("Failed to upload avatar", e);
        }
    }
    
    @Transactional
    public void removeAvatar(String userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> 
            new RuntimeException("User not found"));
            
        if (user.getAvatarUrl() != null && !user.getAvatarUrl().isEmpty()) {
            deleteAvatarFile(user.getAvatarUrl());
            user.setAvatarUrl(null);
            userRepo.save(user);
            log.info("Avatar removed for user: {}", userId);
        }
    }
    
    private void validateAvatarFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Avatar file cannot be empty");
        }
        
        if (file.getSize() > maxAvatarSize) {
            throw new IllegalArgumentException("Avatar file size cannot exceed " + (maxAvatarSize / 1024 / 1024) + "MB");
        }
        
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_AVATAR_TYPES.contains(contentType.toLowerCase())) {
            throw new IllegalArgumentException("Invalid avatar file type. Allowed types: JPEG, PNG, WebP");
        }
    }
    
    private void deleteAvatarFile(String avatarUrl) {
        try {
            // Check if avatarUrl is just a filename or contains path
            String filename = avatarUrl.contains("/") 
                ? avatarUrl.substring(avatarUrl.lastIndexOf("/") + 1)
                : avatarUrl;
                
            Path uploadPath = Paths.get(avatarUploadDir);
            if (!uploadPath.isAbsolute()) {
                uploadPath = Paths.get(System.getProperty("user.dir")).resolve(avatarUploadDir);
            }
            
            Path filePath = uploadPath.resolve(filename);
            
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                log.debug("Deleted avatar file: {} from path: {}", filename, filePath);
            }
        } catch (IOException e) {
            log.warn("Failed to delete avatar file: {}", avatarUrl, e);
        }
    }
    
    private UserProfileResponse toDto(UserProfile profile) {
        return new UserProfileResponse(
            profile.getId(),
            profile.getUser().getName(), // Get full name from User entity
            profile.getUser().getAvatarUrl(), // Get avatar URL from User entity
            profile.getDateOfBirth(),
            profile.getPhone(),
            profile.getLinkedin(),
            profile.getPersonalWebsite(),
            profile.getAddress(),
            profile.getCity(),
            profile.getState(),
            profile.getCountry(),
            profile.getPostalCode(),
            profile.getCurrentJobTitle(),
            profile.getCurrentCompany(),
            profile.getIndustry(),
            profile.getYearsOfExperience(),
            profile.getEducation(),
            profile.getPmoExperience(),
            profile.getCurrentPMORole(),
            profile.getAreasOfInterest(),
            profile.getTargetCertifications(),
            profile.getMotivationForCertification(),
            profile.getProfileCompleted(),
            calculateProfileCompletionPercentage(profile), // NEW: completion percentage
            profile.getLastUpdated()
        );
    }
}
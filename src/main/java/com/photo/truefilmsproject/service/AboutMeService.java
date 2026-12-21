package com.photo.truefilmsproject.service;

import com.photo.truefilmsproject.dto.AboutMeRequest;
import com.photo.truefilmsproject.dto.AboutMeResponse;
import com.photo.truefilmsproject.entity.AboutMeProfile;
import com.photo.truefilmsproject.repository.AboutMeProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AboutMeService {

    private final AboutMeProfileRepository repository;
    private final FileStorageService fileStorageService;

    public AboutMeService(AboutMeProfileRepository repository, FileStorageService fileStorageService) {
        this.repository = repository;
        this.fileStorageService = fileStorageService;
    }

    @Transactional
    public AboutMeResponse getOrCreateProfile() {
        AboutMeProfile profile = repository.findAll().stream()
                .findFirst()
                .orElseGet(() -> repository.save(new AboutMeProfile()));
        return mapToResponse(profile);
    }

    @Transactional
    public AboutMeResponse updateProfile(AboutMeRequest request) {
        AboutMeProfile profile = repository.findAll().stream()
                .findFirst()
                .orElseGet(AboutMeProfile::new);

        if (request.heroImageUrl() != null) {
            profile.setHeroImageUrl(request.heroImageUrl());
        }
        profile.setTitle(request.title());
        profile.setSubtitle(request.subtitle() != null ? request.subtitle() : "");
        profile.setDescription(request.description() != null ? request.description() : "");

        if (request.profileImageUrl() != null) {
            profile.setProfileImageUrl(request.profileImageUrl());
        }

        AboutMeProfile saved = repository.save(profile);
        return mapToResponse(saved);
    }

    @Transactional
    public AboutMeResponse uploadSlotImage(String slot, MultipartFile file) {
        String imageUrl = fileStorageService.storeAboutMeImage(slot, file);
        AboutMeProfile profile = repository.findAll().stream()
                .findFirst()
                .orElseGet(AboutMeProfile::new);

        switch (slot) {
            case "hero" -> profile.setHeroImageUrl(imageUrl);
            case "profile" -> profile.setProfileImageUrl(imageUrl);
            default -> throw new IllegalArgumentException("Slot no válido: " + slot);
        }

        AboutMeProfile saved = repository.save(profile);
        return mapToResponse(saved);
    }

    private AboutMeResponse mapToResponse(AboutMeProfile profile) {
        return new AboutMeResponse(
                profile.getId(),
                profile.getHeroImageUrl(),
                profile.getTitle(),
                profile.getSubtitle(),
                profile.getDescription(),
                profile.getProfileImageUrl()
        );
    }
}
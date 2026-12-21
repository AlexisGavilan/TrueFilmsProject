package com.photo.truefilmsproject.dto;

import jakarta.validation.constraints.NotBlank;

public record AboutMeRequest(
        String heroImageUrl,
        @NotBlank(message = "El título es obligatorio") String title,
        String subtitle,
        String description,
        String profileImageUrl
) {}
package com.photo.truefilmsproject.dto;

public record AboutMeResponse(
        Long id,
        String heroImageUrl,
        String title,
        String subtitle,
        String description,
        String profileImageUrl
) {}
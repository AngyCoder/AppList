package com.example.applist.data.mapper

import com.example.applist.data.dto.AppDetailsDto
import com.example.applist.domain.model.AppDetails

// Маппер для преобразования DTO в доменную модель AppDetails
class AppDetailsMapper(
    private val categoryMapper: CategoryMapper
) {

    // Преобразует DTO в доменную модель
    fun map(dto: AppDetailsDto): AppDetails {
        return AppDetails(
            id = dto.id,
            name = dto.name,
            developer = dto.developer,
            category = categoryMapper.map(dto.category),
            ageRating = dto.ageRating,
            size = dto.size,
            iconResId = dto.iconResId,
            screenshotResIds = dto.screenshotResIds,
            description = dto.description
        )
    }
}
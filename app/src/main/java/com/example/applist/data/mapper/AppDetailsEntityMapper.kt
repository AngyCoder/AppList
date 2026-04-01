package com.example.applist.data.mapper

import com.example.applist.data.local.AppDetailsEntity
import com.example.applist.domain.model.AppDetails
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppDetailsEntityMapper @Inject constructor() {

    // Преобразует доменную модель в Entity для БД
    fun toEntity(domain: AppDetails): AppDetailsEntity {
        return AppDetailsEntity(
            id = domain.id,
            name = domain.name,
            description = domain.description,
            category = domain.category,
            developer = domain.developer,
            ageRating = domain.ageRating,
            size = domain.size,
            iconUrl = domain.iconUrl,
            screenshots = null,  // TODO: конвертировать список скриншотов в JSON
            lastUpdated = System.currentTimeMillis()
        )
    }

    // Преобразует Entity из БД в доменную модель
    fun toDomain(entity: AppDetailsEntity): AppDetails {
        return AppDetails(
            id = entity.id,
            name = entity.name,
            description = entity.description,
            category = entity.category,
            developer = entity.developer,
            ageRating = entity.ageRating,
            size = entity.size,
            iconUrl = entity.iconUrl,
            screenshotResIds = emptyList()  // TODO: конвертировать JSON в список
        )
    }
}
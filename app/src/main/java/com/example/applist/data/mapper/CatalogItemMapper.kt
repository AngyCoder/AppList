package com.example.applist.data.mapper

import com.example.applist.data.dto.CatalogItemDto
import com.example.applist.domain.model.App
import javax.inject.Inject
import javax.inject.Singleton

// Маппер для преобразования CatalogItemDto в доменную модель App
@Singleton
class CatalogItemMapper @Inject constructor() {

    // Преобразует DTO в доменную модель App
    fun map(dto: CatalogItemDto): App {
        return App(
            id = dto.id,
            name = dto.name,
            description = dto.description,
            category = dto.category,
            iconUrl = dto.iconUrl
        )
    }

    // Преобразует список DTO в список доменных моделей
    fun mapList(dtos: List<CatalogItemDto>): List<App> {
        return dtos.map { map(it) }
    }
}
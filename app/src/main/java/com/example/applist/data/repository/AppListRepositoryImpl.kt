package com.example.applist.data.repository

import com.example.applist.data.api.CatalogApi
import com.example.applist.data.mapper.CatalogItemMapper
import com.example.applist.domain.model.App
import com.example.applist.domain.repository.AppListRepository
import javax.inject.Inject
import javax.inject.Singleton

// Реализация репозитория для списка приложений
@Singleton
class AppListRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val mapper: CatalogItemMapper
) : AppListRepository {

    override suspend fun getApps(): List<App> {
        // 1. Запрос к API
        val dtos = api.getCatalog()
        // 2. Маппинг DTO -> Domain
        return mapper.mapList(dtos)
    }
}
package com.example.applist.data.repository

import com.example.applist.data.api.AppApi
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository

// Реализация репозитория
class AppRepositoryImpl(
    private val api: AppApi,
    private val mapper: AppDetailsMapper
) : AppRepository {

    override suspend fun getAppDetails(appId: Int): AppDetails {
        // 1. Получаем DTO из API
        val dto = api.getAppDetails(appId)

        // 2. Конвертируем DTO в доменную модель через маппер
        return mapper.map(dto)
    }
}
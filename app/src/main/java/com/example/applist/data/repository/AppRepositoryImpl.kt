package com.example.applist.data.repository

import com.example.applist.data.api.AppApi
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import javax.inject.Inject
import javax.inject.Singleton

// Реализация репозитория для деталей приложения
@Singleton
class AppRepositoryImpl @Inject constructor(
    private val api: AppApi,
    private val mapper: AppDetailsMapper
) : AppRepository {

    override suspend fun getAppDetails(appId: Int): AppDetails {
        // Получаем DTO из API
        val dto = api.getAppDetails(appId)
        // Конвертируем DTO в доменную модель через маппер
        return mapper.map(dto)
    }
}
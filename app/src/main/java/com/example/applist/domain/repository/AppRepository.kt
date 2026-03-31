package com.example.applist.domain.repository

import com.example.applist.domain.model.AppDetails

// Интерфейс репозитория для работы с деталями приложений
interface AppRepository {

    // Получение деталей приложения по ID
    suspend fun getAppDetails(appId: Int): AppDetails
}
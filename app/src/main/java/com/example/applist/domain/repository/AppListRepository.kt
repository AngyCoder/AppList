package com.example.applist.domain.repository

import com.example.applist.domain.model.App

// Интерфейс репозитория для списка приложений
interface AppListRepository {

    // Получение списка всех приложений
    suspend fun getApps(): List<App>
}
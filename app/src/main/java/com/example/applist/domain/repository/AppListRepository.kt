package com.example.applist.domain.repository

import com.example.applist.domain.model.App
import kotlinx.coroutines.flow.Flow

// Интерфейс репозитория для списка приложений
interface AppListRepository {

    // Получение списка всех приложений
    suspend fun getApps(): List<App>
    fun observeWishlistApps(): Flow<List<App>>
    suspend fun toggleWishlistStatus(appId: String, isInWishlist: Boolean)
}
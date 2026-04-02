package com.example.applist.domain.repository

import com.example.applist.domain.model.AppDetails
import kotlinx.coroutines.flow.Flow

interface AppRepository {

    // Подписка на изменения данных приложения
    fun observeAppDetails(appId: String): Flow<AppDetails>

    // Переключение статуса вишлиста
    suspend fun toggleWishlist(appId: String)
}
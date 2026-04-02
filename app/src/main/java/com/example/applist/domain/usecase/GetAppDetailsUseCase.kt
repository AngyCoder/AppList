package com.example.applist.domain.usecase

import android.util.Log
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// UseCase для получения деталей приложения.
class GetAppDetailsUseCase @Inject constructor(
    private val repository: AppRepository
) {

    // Получить Flow с деталями приложения.
    operator fun invoke(appId: String): Flow<AppDetails> {
        Log.d("GetAppDetailsUseCase", "invoke called with id: $appId")
        return repository.observeAppDetails(appId)
    }

    // Переключить статус избранного.
    suspend fun toggleWishlist(appId: String) {
        Log.d("GetAppDetailsUseCase", "toggleWishlist called with id: $appId")
        repository.toggleWishlist(appId)
    }
}
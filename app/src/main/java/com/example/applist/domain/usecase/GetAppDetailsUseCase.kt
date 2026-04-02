package com.example.applist.domain.usecase

import android.util.Log
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

private const val TAG = "GetAppDetailsUseCase"

class GetAppDetailsUseCase @Inject constructor(
    private val repository: AppRepository
) {

    operator fun invoke(appId: String): Flow<AppDetails> {
        Log.d(TAG, "invoke called with id: $appId")
        return repository.observeAppDetails(appId)
    }

    suspend fun toggleWishlist(appId: String) {
        Log.d(TAG, "toggleWishlist called with id: $appId")
        repository.toggleWishlist(appId)
    }
}
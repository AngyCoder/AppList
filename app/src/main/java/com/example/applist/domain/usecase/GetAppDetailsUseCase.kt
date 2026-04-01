package com.example.applist.domain.usecase

import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAppDetailsUseCase @Inject constructor(
    private val repository: AppRepository
) {

    suspend operator fun invoke(appId: String): Flow<AppDetails> {
        return repository.getAppDetails(appId)
    }
}
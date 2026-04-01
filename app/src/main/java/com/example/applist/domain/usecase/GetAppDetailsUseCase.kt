package com.example.applist.domain.usecase

import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import com.example.applist.domain.repository.AppRepository
import javax.inject.Inject

class GetAppDetailsUseCase @Inject constructor(
    private val repository: AppRepository
) {

    suspend operator fun invoke(appId: String): AppDetails {
        return repository.getAppDetails(appId)
    }
}
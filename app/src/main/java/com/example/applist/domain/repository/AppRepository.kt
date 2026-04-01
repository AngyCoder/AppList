package com.example.applist.domain.repository

import com.example.applist.domain.model.AppDetails
import kotlinx.coroutines.flow.Flow

interface AppRepository {
    suspend fun getAppDetails(appId: String): Flow<AppDetails>
}
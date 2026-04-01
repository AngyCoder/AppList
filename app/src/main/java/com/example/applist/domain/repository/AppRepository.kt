package com.example.applist.domain.repository

import com.example.applist.domain.model.AppDetails

interface AppRepository {
    suspend fun getAppDetails(appId: String): AppDetails
}
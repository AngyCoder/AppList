package com.example.applist.data.repository

import com.example.applist.data.api.CatalogApi
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.repository.AppRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val mapper: AppDetailsMapper
) : AppRepository {

    override suspend fun getAppDetails(appId: String): AppDetails {
        val dto = api.getAppDetails(appId)
        return mapper.map(dto)
    }
}
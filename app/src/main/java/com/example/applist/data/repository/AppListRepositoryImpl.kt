package com.example.applist.data.repository

import com.example.applist.data.api.CatalogApi
import com.example.applist.data.mapper.CatalogItemMapper
import com.example.applist.domain.model.App
import com.example.applist.domain.repository.AppListRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppListRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val mapper: CatalogItemMapper
) : AppListRepository {

    override suspend fun getApps(): List<App> {
        val dtos = api.getCatalog()
        return mapper.mapList(dtos)
    }
}
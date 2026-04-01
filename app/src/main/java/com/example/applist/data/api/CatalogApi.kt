package com.example.applist.data.api

import com.example.applist.data.dto.AppDetailsDto
import com.example.applist.data.dto.CatalogItemDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CatalogApi {

    //GET запрос для получения списка всех приложений
    @GET("catalog")
    suspend fun getCatalog(): List<CatalogItemDto>

    //GET запрос для получения деталей конкретного приложения
    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto
}
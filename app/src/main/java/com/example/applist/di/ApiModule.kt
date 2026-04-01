package com.example.applist.di

import com.example.applist.data.api.CatalogApi
import com.example.applist.data.api.RetrofitClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    @Singleton
    fun provideCatalogApi(): CatalogApi {
        return RetrofitClient.catalogApi
    }
}
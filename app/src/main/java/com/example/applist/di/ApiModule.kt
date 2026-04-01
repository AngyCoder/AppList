package com.example.applist.di

import com.example.applist.data.api.AppApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

// Предоставляем AppApi (эмуляция бэкенда)
    @Provides
    @Singleton
    fun provideAppApi(): AppApi {
        return AppApi()
    }
}
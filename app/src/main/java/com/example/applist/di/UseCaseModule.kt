package com.example.applist.di

import com.example.applist.domain.repository.AppRepository
import com.example.applist.domain.usecase.GetAppDetailsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {


    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(
        appRepository: AppRepository
    ): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(appRepository)
    }
}
package com.example.applist.di

import com.example.applist.data.mapper.AppDetailsEntityMapper
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.data.mapper.CatalogItemMapper
import com.example.applist.data.mapper.CategoryMapper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MapperModule {

    @Provides
    @Singleton
    fun provideCategoryMapper(): CategoryMapper {
        return CategoryMapper()
    }

    @Provides
    @Singleton
    fun provideCatalogItemMapper(): CatalogItemMapper {
        return CatalogItemMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(
        categoryMapper: CategoryMapper  // ← добавляем зависимость
    ): AppDetailsMapper {
        return AppDetailsMapper(categoryMapper)
    }

    @Provides
    @Singleton
    fun provideAppDetailsEntityMapper(): AppDetailsEntityMapper {
        return AppDetailsEntityMapper()
    }
}
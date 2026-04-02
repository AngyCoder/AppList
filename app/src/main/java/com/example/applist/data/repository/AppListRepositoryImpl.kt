package com.example.applist.data.repository

import android.util.Log
import com.example.applist.data.api.CatalogApi
import com.example.applist.data.local.AppDetailsDao
import com.example.applist.data.mapper.AppDetailsEntityMapper
import com.example.applist.data.mapper.CatalogItemMapper
import com.example.applist.domain.model.App
import com.example.applist.domain.repository.AppListRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "AppListRepository"

@Singleton
class AppListRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val dao: AppDetailsDao,
    private val catalogMapper: CatalogItemMapper,
    private val entityMapper: AppDetailsEntityMapper
) : AppListRepository {

    override suspend fun getApps(): List<App> {
        Log.d(TAG, "getApps called")
        val dtos = api.getCatalog()
        return catalogMapper.mapList(dtos)
    }

    override fun observeWishlistApps(): Flow<List<App>> {
        Log.d(TAG, "observeWishlistApps called")
        return dao.getAllWishlistApps().map { entities ->
            entities.map { entity ->
                App(
                    id = entity.id,
                    name = entity.name,
                    description = entity.description,
                    category = mapCategoryToRussian(entity.category.name),
                    iconUrl = entity.iconUrl
                )
            }
        }
    }

    // Функция конвертации категории
    private fun mapCategoryToRussian(category: String): String {
        return when (category) {
            "APP" -> "Приложение"
            "GAME" -> "Игры"
            "PRODUCTIVITY" -> "Производительность"
            "SOCIAL" -> "Социальные сети"
            "EDUCATION" -> "Образование"
            "ENTERTAINMENT" -> "Развлечения"
            "MUSIC" -> "Музыка"
            "VIDEO" -> "Видео"
            "PHOTOGRAPHY" -> "Фото и видео"
            "HEALTH" -> "Здоровье и фитнес"
            "SPORTS" -> "Спорт"
            "NEWS" -> "Новости"
            "BOOKS" -> "Книги и справочники"
            "BUSINESS" -> "Бизнес"
            "FINANCE" -> "Финансы"
            "TRAVEL" -> "Путешествия"
            "MAPS" -> "Навигация"
            "FOOD" -> "Еда и напитки"
            "SHOPPING" -> "Шопинг"
            "UTILITIES" -> "Утилиты"
            "LIFESTYLE" -> "Образ жизни"
            "WEATHER" -> "Погода"
            else -> category
        }
    }

    override suspend fun toggleWishlistStatus(appId: String, isInWishlist: Boolean) {
        Log.d(TAG, "toggleWishlistStatus called for id: $appId, status: $isInWishlist")
        dao.updateWishlistStatus(appId, isInWishlist)
    }
}
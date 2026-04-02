package com.example.applist.data.mapper

import com.example.applist.data.dto.AppDetailsDto
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppDetailsMapper @Inject constructor() {

    fun map(dto: AppDetailsDto): AppDetails {
        return AppDetails(
            id = dto.id,
            name = dto.name,
            description = dto.description,
            category = mapCategory(dto.category),
            developer = getDeveloperForApp(dto.id),
            ageRating = getAgeRatingForApp(dto.id),
            size = getSizeForApp(dto.id),
            iconUrl = dto.iconUrl,
            screenshotResIds = getScreenshotsForApp(dto.id),
            isInWishlist = false
        )
    }

    // Маппинг строковой категории из API в enum Category
    private fun mapCategory(categoryStr: String): Category {
        return when (categoryStr) {
            "Производительность" -> Category.PRODUCTIVITY
            "Здоровье и фитнес" -> Category.HEALTH
            "Фото и видео" -> Category.PHOTOGRAPHY
            "Еда и напитки" -> Category.FOOD
            "Образование" -> Category.EDUCATION
            "Образ жизни" -> Category.LIFESTYLE
            "Шопинг" -> Category.SHOPPING
            "Новости" -> Category.NEWS
            "Музыка" -> Category.MUSIC
            "Игры" -> Category.GAME
            "Финансы" -> Category.FINANCE
            "Утилиты" -> Category.UTILITIES
            "Навигация" -> Category.MAPS
            "Общение" -> Category.SOCIAL
            "Бизнес" -> Category.BUSINESS
            "Погода" -> Category.WEATHER
            "Развлечения" -> Category.ENTERTAINMENT
            "Книги и справочники" -> Category.BOOKS
            else -> Category.APP
        }
    }

    private fun getDeveloperForApp(appId: String): String {
        return when (appId) {
            "fa2e31b8-1234-4cf7-9914-108a170a1b01" -> "QuickNote Team"
            "82ea6f63-2b2a-43e1-b54c-ec62e6e27229" -> "Calmalist Studio"
            "c6f64035-c432-4aad-a550-a1dac2d3b047" -> "FitRiver Inc"
            "d22b7cda-2d36-4ebd-bfa3-be58770fa455" -> "TaskLoop Devs"
            "f830e414-42a9-4fe6-af16-555a85f6f6c2" -> "Pixtrix Labs"
            "ba31ce5d-b214-46e9-bf7c-35e99e70af14" -> "TinyChef Kitchen"
            "204a939c-39fb-4c9d-bed9-daeeba8a465e" -> "GymMate Fitness"
            "1ec98719-1d86-4cdc-b99d-11c6c23d981e" -> "FlowCard Learning"
            "d8180b87-56de-4737-b5ca-953d8c15ec80" -> "DreamSafe Sleep"
            "572a8cc3-662e-47b8-9f69-b8f5454415c4" -> "MoodPin Wellness"
            "152b90b4-4632-4acd-b8fd-7ae71bee95e7" -> "Shoply Shopping"
            "86e9355c-1ff0-4920-8cba-7bb2ea177625" -> "FeedJoy News"
            else -> "Разработчик"
        }
    }

    private fun getAgeRatingForApp(appId: String): Int {
        return when (appId) {
            "fa2e31b8-1234-4cf7-9914-108a170a1b01" -> 6
            "82ea6f63-2b2a-43e1-b54c-ec62e6e27229" -> 6
            "c6f64035-c432-4aad-a550-a1dac2d3b047" -> 12
            "d22b7cda-2d36-4ebd-bfa3-be58770fa455" -> 6
            "f830e414-42a9-4fe6-af16-555a85f6f6c2" -> 12
            "ba31ce5d-b214-46e9-bf7c-35e99e70af14" -> 6
            "204a939c-39fb-4c9d-bed9-daeeba8a465e" -> 12
            "1ec98719-1d86-4cdc-b99d-11c6c23d981e" -> 6
            "d8180b87-56de-4737-b5ca-953d8c15ec80" -> 6
            "572a8cc3-662e-47b8-9f69-b8f5454415c4" -> 12
            "152b90b4-4632-4acd-b8fd-7ae71bee95e7" -> 6
            "86e9355c-1ff0-4920-8cba-7bb2ea177625" -> 12
            else -> 12
        }
    }

    private fun getSizeForApp(appId: String): Float {
        return when (appId) {
            "fa2e31b8-1234-4cf7-9914-108a170a1b01" -> 45.2f
            "82ea6f63-2b2a-43e1-b54c-ec62e6e27229" -> 32.8f
            "c6f64035-c432-4aad-a550-a1dac2d3b047" -> 78.5f
            "d22b7cda-2d36-4ebd-bfa3-be58770fa455" -> 28.3f
            "f830e414-42a9-4fe6-af16-555a85f6f6c2" -> 92.1f
            "ba31ce5d-b214-46e9-bf7c-35e99e70af14" -> 56.7f
            "204a939c-39fb-4c9d-bed9-daeeba8a465e" -> 67.4f
            "1ec98719-1d86-4cdc-b99d-11c6c23d981e" -> 41.2f
            "d8180b87-56de-4737-b5ca-953d8c15ec80" -> 38.9f
            "572a8cc3-662e-47b8-9f69-b8f5454415c4" -> 23.5f
            "152b90b4-4632-4acd-b8fd-7ae71bee95e7" -> 49.8f
            "86e9355c-1ff0-4920-8cba-7bb2ea177625" -> 35.6f
            else -> 50f
        }
    }

    private fun getScreenshotsForApp(appId: String): List<Int> {
        // Временные заглушки для скриншотов
        return when (appId) {
            "fa2e31b8-1234-4cf7-9914-108a170a1b01" -> listOf(android.R.drawable.ic_menu_gallery, android.R.drawable.ic_menu_camera)
            else -> listOf(android.R.drawable.ic_menu_gallery, android.R.drawable.ic_menu_camera)
        }
    }
}
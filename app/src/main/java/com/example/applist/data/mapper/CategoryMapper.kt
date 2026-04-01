package com.example.applist.data.mapper

import com.example.applist.domain.model.Category
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryMapper @Inject constructor() {

    fun map(categoryStr: String): Category {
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
}
package com.example.applist.data.mapper

import com.example.applist.domain.model.Category

// Маппер для преобразования строковой категории из DTO в доменную enum Category
class CategoryMapper {

    // Преобразует строку из DTO в enum Category
    fun map(categoryStr: String): Category {
        return when (categoryStr) {
            "APP" -> Category.APP
            "GAME" -> Category.GAME
            "PRODUCTIVITY" -> Category.PRODUCTIVITY
            "SOCIAL" -> Category.SOCIAL
            "EDUCATION" -> Category.EDUCATION
            "ENTERTAINMENT" -> Category.ENTERTAINMENT
            "MUSIC" -> Category.MUSIC
            "VIDEO" -> Category.VIDEO
            "PHOTOGRAPHY" -> Category.PHOTOGRAPHY
            "HEALTH" -> Category.HEALTH
            "SPORTS" -> Category.SPORTS
            "NEWS" -> Category.NEWS
            "BOOKS" -> Category.BOOKS
            "BUSINESS" -> Category.BUSINESS
            "FINANCE" -> Category.FINANCE
            "TRAVEL" -> Category.TRAVEL
            "MAPS" -> Category.MAPS
            "FOOD" -> Category.FOOD
            "SHOPPING" -> Category.SHOPPING
            "UTILITIES" -> Category.UTILITIES
            else -> throw IllegalArgumentException("Unknown category: $categoryStr")
        }
    }
}
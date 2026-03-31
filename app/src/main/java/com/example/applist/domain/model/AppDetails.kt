package com.example.applist.domain.model

import androidx.annotation.DrawableRes

// Доменная модель деталей приложения.
data class AppDetails(
    val id: String,
    val name: String,
    val developer: String,
    val category: Category,
    val ageRating: Int,
    val size: Float,
    @DrawableRes val iconResId: Int,
    @DrawableRes val screenshotResIds: List<Int>,
    val description: String
)

// Категории приложений (доменная модель).
enum class Category {
    APP, GAME, PRODUCTIVITY, SOCIAL, EDUCATION, ENTERTAINMENT,
    MUSIC, VIDEO, PHOTOGRAPHY, HEALTH, SPORTS, NEWS, BOOKS,
    BUSINESS, FINANCE, TRAVEL, MAPS, FOOD, SHOPPING, UTILITIES
}
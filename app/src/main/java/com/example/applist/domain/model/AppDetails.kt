package com.example.applist.domain.model

import androidx.annotation.DrawableRes

// Доменная модель деталей приложения
data class AppDetails(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val developer: String,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,  // вместо iconResId используем URL
    @DrawableRes val screenshotResIds: List<Int> = emptyList()  // пока заглушка
)

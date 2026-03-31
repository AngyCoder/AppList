package com.example.applist.data.dto

import androidx.annotation.DrawableRes

// DTO модель для данных с бэкенда (эмуляция)
data class AppDetailsDto(
    val id: String,
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: Int,
    val size: Float,
    @DrawableRes val iconResId: Int,
    @DrawableRes val screenshotResIds: List<Int>,
    val description: String
)
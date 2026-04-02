package com.example.applist.domain.model

import androidx.annotation.DrawableRes


data class AppDetails(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val developer: String,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    @DrawableRes val screenshotResIds: List<Int> = emptyList(),
    val isInWishlist: Boolean = false
)
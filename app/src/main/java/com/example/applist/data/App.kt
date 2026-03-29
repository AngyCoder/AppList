package com.example.applist.data

import androidx.annotation.DrawableRes

// Модель данных для одного приложения в списке.
data class App(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    @DrawableRes val iconResId: Int
)
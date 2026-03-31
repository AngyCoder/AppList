package com.example.applist.domain.model

import androidx.annotation.DrawableRes

// Доменная модель приложения для списка
data class App(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    @DrawableRes val iconResId: Int
)
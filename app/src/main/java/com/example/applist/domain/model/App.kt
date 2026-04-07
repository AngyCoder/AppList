package com.example.applist.domain.model

//Доменная модель приложения для списка
data class App(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val iconUrl: String,
    val categoryEnum: Category? = null
)
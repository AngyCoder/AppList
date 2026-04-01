package com.example.applist.data.dto

import com.google.gson.annotations.SerializedName

// DTO для элемента каталога (списка приложений)
data class CatalogItemDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("name")
    val name: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("category")
    val category: String,

    @SerializedName("iconUrl")
    val iconUrl: String
)
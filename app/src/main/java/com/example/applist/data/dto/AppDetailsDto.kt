package com.example.applist.data.dto

import com.google.gson.annotations.SerializedName

// DTO для деталей приложения из API
data class AppDetailsDto(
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
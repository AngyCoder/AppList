package com.example.applist.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.applist.domain.model.Category

@Entity(tableName = "app_details")
data class AppDetailsEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val developer: String,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    val screenshots: String? = null,
    val lastUpdated: Long = System.currentTimeMillis(),
    val isInWishlist: Boolean = false
)
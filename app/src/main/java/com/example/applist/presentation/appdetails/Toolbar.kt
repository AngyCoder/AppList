package com.example.applist.presentation.appdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.applist.ui.theme.AppListTheme

@Composable
fun Toolbar(
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    onWishlistClick: () -> Unit,
    isInWishlist: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Кнопка "Назад"
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Default.ArrowBack,
                contentDescription = "Назад",
                tint = MaterialTheme.colorScheme.primary
            )
        }

        // Кнопки справа
        Row {
            // Кнопка вишлиста (сердечко)
            IconButton(onClick = onWishlistClick) {
                Icon(
                    imageVector = if (isInWishlist) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = if (isInWishlist) "Удалить из вишлиста" else "Добавить в вишлист",
                    tint = if (isInWishlist) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Кнопка "Поделиться"
            IconButton(onClick = onShareClick) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Поделиться",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview
@Composable
fun ToolbarPreview() {
    AppListTheme {
        Toolbar(
            onBackClick = {},
            onShareClick = {},
            onWishlistClick = {},
            isInWishlist = false
        )
    }
}

@Preview
@Composable
fun ToolbarWithWishlistPreview() {
    AppListTheme {
        Toolbar(
            onBackClick = {},
            onShareClick = {},
            onWishlistClick = {},
            isInWishlist = true
        )
    }
}
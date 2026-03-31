package com.example.applist.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applist.R
import com.example.applist.domain.model.App
import com.example.applist.ui.theme.AppListTheme

// Компонент одной карточки приложения в списке.
@Composable
fun AppListItem(
    app: App,
    onItemClick: (App) -> Unit,
    onIconClick: (App) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(app) }
            .padding(horizontal = 16.dp, vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Иконка — отдельно кликабельная
            Icon(
                painter = painterResource(id = app.iconResId),
                contentDescription = "Иконка приложения ${app.name}",
                modifier = Modifier
                    .size(64.dp)
                    .clickable { onIconClick(app) }
            )
            Spacer(modifier = Modifier.width(20.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = app.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = app.description,
                    fontSize = 15.sp,
                    lineHeight = 20.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = app.category,
                    fontSize = 14.sp,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

// Тестовые данные для превью
private val previewApp = App(
    id = 1,
    name = "СберБанк Онлайн – с Салютом",
    description = "Больше чем банк",
    category = "Финансы",
    iconResId = R.drawable.ic_sberbank
)

@Preview(showBackground = true)
@Composable
fun AppListItemPreview() {
    AppListTheme {
        AppListItem(
            app = previewApp,
            onItemClick = {},
            onIconClick = {}
        )
    }
}
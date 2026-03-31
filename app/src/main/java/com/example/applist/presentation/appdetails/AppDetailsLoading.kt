package com.example.applist.presentation.appdetails

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applist.ui.theme.AppListTheme

// Индикатор загрузки
@Composable
fun AppDetailsLoading(
    modifier: Modifier = Modifier,
    message: String = "Загрузка информации о приложении..."
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 14.sp,
                maxLines = 2,
                modifier = Modifier.padding(horizontal = 32.dp)
            )
        }
    }
}

@Preview
@Composable
private fun AppDetailsLoadingPreview() {
    AppListTheme {
        AppDetailsLoading(modifier = Modifier.fillMaxSize())
    }
}
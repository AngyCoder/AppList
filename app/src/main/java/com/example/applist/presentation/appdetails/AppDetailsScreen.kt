package com.example.applist.presentation.appdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applist.domain.appdetails.AppDetails
import com.example.applist.domain.appdetails.Category
import com.example.applist.ui.theme.AppListTheme
import com.example.applist.R


// Главный экран деталей приложения.

@Composable
fun AppDetailsScreen(
    appDetails: AppDetails,
    onBackClick: () -> Unit
) {
    var descriptionCollapsed by remember { mutableStateOf(true) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            Toolbar(
                onBackClick = onBackClick,
                onShareClick = {}
            )

            AppDetailsHeader(
                appDetails = appDetails,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            InstallButton(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            ScreenshotsList(
                screenshotResIds = appDetails.screenshotResIds,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp)
            )

            AppDescription(
                description = appDetails.description,
                collapsed = descriptionCollapsed,
                onReadMoreClick = { descriptionCollapsed = !descriptionCollapsed },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            androidx.compose.material3.HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )

            Developer(
                name = appDetails.developer,
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp)
            )
        }
    }
}

@Preview
@Composable
fun AppDetailsScreenPreview() {
    val appDetails = AppDetails(
        id = "1",
        name = "СберБанк Онлайн",
        developer = "Сбер",
        category = Category.FINANCE,
        ageRating = 18,
        size = 145.8f,
        iconResId = R.drawable.ic_launcher_foreground,
        screenshotResIds = listOf(
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground
        ),
        description = "Мобильный банк"
    )
    AppListTheme {
        AppDetailsScreen(
            appDetails = appDetails,
            onBackClick = {}
        )
    }
}
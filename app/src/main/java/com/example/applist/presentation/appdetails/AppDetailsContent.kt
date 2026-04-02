package com.example.applist.presentation.appdetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applist.R
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import com.example.applist.ui.theme.AppListTheme

@Composable
fun AppDetailsContent(
    content: AppDetailsState.Content,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    onWishlistClick: () -> Unit,
    onInstallClick: () -> Unit,
    onReadMoreClick: () -> Unit,
    onDeveloperClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appDetails = content.appDetails
    val descriptionCollapsed = content.descriptionCollapsed

    Column(modifier) {
        Toolbar(
            onBackClick = onBackClick,
            onShareClick = onShareClick,
            onWishlistClick = onWishlistClick,
            isInWishlist = appDetails.isInWishlist
        )

        Spacer(modifier = Modifier.height(8.dp))

        AppDetailsHeader(
            appDetails = appDetails,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        InstallButton(
            onClick = onInstallClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        ScreenshotsList(
            screenshotResIds = appDetails.screenshotResIds,
            contentPadding = PaddingValues(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        AppDescription(
            description = appDetails.description,
            collapsed = descriptionCollapsed,
            onReadMoreClick = onReadMoreClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.outlineVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Developer(
            name = appDetails.developer,
            onClick = onDeveloperClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp)
        )
    }
}

@Preview
@Composable
private fun Preview() {
    val appDetails = AppDetails(
        id = "1",
        name = "QuickNote",
        developer = "QuickSoft Inc.",
        category = Category.PRODUCTIVITY,
        ageRating = 3,
        size = 8f,
        iconUrl = "https://fastly.picsum.photos/id/237/200/200.jpg",
        screenshotResIds = listOf(R.drawable.ic_launcher_foreground),
        description = "Лёгкое приложение для заметок и напоминаний",
        isInWishlist = false
    )
    AppListTheme {
        AppDetailsContent(
            content = AppDetailsState.Content(
                appDetails = appDetails,
                descriptionCollapsed = true
            ),
            onReadMoreClick = {},
            onBackClick = {},
            onShareClick = {},
            onWishlistClick = {},
            onInstallClick = {},
            onDeveloperClick = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}
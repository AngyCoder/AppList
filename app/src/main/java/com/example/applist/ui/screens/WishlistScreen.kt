package com.example.applist.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.applist.domain.model.App
import com.example.applist.presentation.applist.AppListEvent
import com.example.applist.presentation.applist.AppListViewModel
import com.example.applist.ui.components.WishlistAppListItem
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun WishlistScreen(
    viewModel: AppListViewModel,
    onAppClick: (App) -> Unit
) {
    val wishlistApps by viewModel.wishlistApps.collectAsStateWithLifecycle(initialValue = emptyList())
    val snackbarHostState = remember { SnackbarHostState() }

    HandleWishlistEvents(
        events = viewModel.events,
        snackbarHostState = snackbarHostState
    )

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        if (wishlistApps.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Нет добавленных приложений",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = "Добавляйте приложения через сердечко в карточке",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 8.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                items(
                    items = wishlistApps,
                    key = { it.id }
                ) { app ->
                    WishlistAppListItem(
                        app = app,
                        onItemClick = onAppClick,
                        onRemoveFromWishlist = { clickedApp ->
                            viewModel.removeFromWishlist(clickedApp)  //удаляем из вишлиста
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun HandleWishlistEvents(
    events: SharedFlow<AppListEvent>,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        events.collect { event ->
            when (event) {
                is AppListEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }
                is AppListEvent.ShowSnackbarRes -> {
                    snackbarHostState.showSnackbar(context.getString(event.messageResId))
                }
            }
        }
    }
}
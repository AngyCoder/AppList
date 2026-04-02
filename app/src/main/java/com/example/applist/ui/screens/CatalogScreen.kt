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
import com.example.applist.presentation.applist.AppListState
import com.example.applist.presentation.applist.AppListViewModel
import com.example.applist.ui.components.AppListItem
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun CatalogScreen(
    viewModel: AppListViewModel,
    onAppClick: (App) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    HandleCatalogEvents(
        events = viewModel.events,
        snackbarHostState = snackbarHostState
    )

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        when (val currentState = state) {
            is AppListState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is AppListState.Error -> {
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
                            text = "Не удалось загрузить приложения",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Button(
                            onClick = { viewModel.onRetry() }
                        ) {
                            Text("Повторить")
                        }
                    }
                }
            }

            is AppListState.Content -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    items(
                        items = currentState.apps,
                        key = { it.id }
                    ) { app ->
                        AppListItem(
                            app = app,
                            onItemClick = { clickedApp ->
                                viewModel.onAppClick(clickedApp, onAppClick)
                            },
                            onIconClick = { clickedApp ->
                                viewModel.onAppIconClick(clickedApp)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HandleCatalogEvents(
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
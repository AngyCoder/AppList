package com.example.applist.presentation.appdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun AppDetailsScreen(
    viewModel: AppDetailsViewModel,
    onBackClick: () -> Unit,
    appId: String
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    HandleEvents(
        events = viewModel.events,
        snackbarHostState = snackbarHostState
    )

    Scaffold(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        when (val currentState = state) {
            is AppDetailsState.Loading -> {
                AppDetailsLoading(
                    modifier = Modifier.padding(paddingValues),
                    message = "Загрузка информации о приложении..."
                )
            }
            is AppDetailsState.Error -> {
                AppDetailsError(
                    onRefreshClick = { viewModel.onRetry() },
                    modifier = Modifier.padding(paddingValues)
                )
            }
            is AppDetailsState.Content -> {
                AppDetailsContent(
                    content = currentState,
                    onBackClick = onBackClick,
                    onShareClick = { viewModel.onShareClick() },
                    onWishlistClick = { viewModel.toggleWishlist() },
                    onInstallClick = { viewModel.onInstallClick() },
                    onReadMoreClick = { viewModel.toggleDescription() },
                    onDeveloperClick = { viewModel.onDeveloperClick() },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
        }
    }
}

@Composable
private fun HandleEvents(
    events: SharedFlow<AppDetailsEvent>,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        events.collect { event ->
            when (event) {
                is AppDetailsEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }
                is AppDetailsEvent.ShowSnackbarRes -> {
                    snackbarHostState.showSnackbar(context.getString(event.messageResId))
                }
            }
        }
    }
}
package com.example.applist.presentation.appdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun AppDetailsScreen(
    viewModel: AppDetailsViewModel,
    onBackClick: () -> Unit,
    appId: Int
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    // Загружаем данные при первом появлении экрана
    LaunchedEffect(appId) {
        viewModel.loadAppDetails(appId)
    }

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
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                ) {
                    Toolbar(
                        onBackClick = onBackClick,
                        onShareClick = { viewModel.onShareClick() }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    AppDetailsHeader(
                        appDetails = currentState.appDetails,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    InstallButton(
                        onClick = { viewModel.onInstallClick() },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    ScreenshotsList(
                        screenshotResIds = currentState.appDetails.screenshotResIds,
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    AppDescription(
                        description = currentState.appDetails.description,
                        collapsed = currentState.descriptionCollapsed,
                        onReadMoreClick = { viewModel.toggleDescription() },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Developer(
                        name = currentState.appDetails.developer,
                        onClick = { viewModel.onDeveloperClick() },
                        modifier = Modifier.fillMaxWidth().padding(start = 16.dp)
                    )
                }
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
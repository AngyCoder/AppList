package com.example.applist.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.applist.R
import com.example.applist.domain.model.App
import com.example.applist.presentation.applist.AppListEvent
import com.example.applist.presentation.applist.AppListState
import com.example.applist.presentation.applist.AppListViewModel
import com.example.applist.ui.components.AppListItem
import kotlinx.coroutines.flow.SharedFlow

// Экран со списком приложений (главный экран).
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppListScreen(
    viewModel: AppListViewModel = viewModel(),
    onAppClick: (App) -> Unit
) {
    // Наблюдаем за состоянием с учетом жизненного цикла
    val state by viewModel.state.collectAsStateWithLifecycle()

    // Состояние для Snackbar
    val snackbarHostState = remember { SnackbarHostState() }

    // Обработка событий
    HandleEvents(
        events = viewModel.events,
        snackbarHostState = snackbarHostState
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    // Логотип как кнопка с обработчиком
                    IconButton(
                        onClick = { viewModel.onLogoClick() }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo),
                            contentDescription = "Логотип AppList",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Меню",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2C71F4)
                )
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        // Отображаем UI в зависимости от состояния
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
                    contentPadding = paddingValues,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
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

// Обработчик событий из ViewModel.
@Composable
private fun HandleEvents(
    events: SharedFlow<AppListEvent>,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    // LaunchedEffect с Unit — выполняется один раз при композиции
    LaunchedEffect(Unit) {
        // Подписываемся на поток событий
        events.collect { event ->
            when (event) {
                is AppListEvent.ShowSnackbar -> {
                    // Показываем Snackbar
                    snackbarHostState.showSnackbar(event.message)
                }
                is AppListEvent.ShowSnackbarRes -> {
                    // Показываем Snackbar из ресурсов
                    snackbarHostState.showSnackbar(context.getString(event.messageResId))
                }
            }
        }
    }
}
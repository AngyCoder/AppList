package com.example.applist.presentation.applist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applist.R
import com.example.applist.data.App
import com.example.applist.data.DataSource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppListViewModel : ViewModel() {

    // ===== Состояние экрана =====
    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state.asStateFlow()

    // ===== События (одноразовые действия) =====
    private val _events = MutableSharedFlow<AppListEvent>()
    val events: SharedFlow<AppListEvent> = _events.asSharedFlow()

    init {
        loadApps()
    }

    // Загрузка списка приложений
    fun loadApps() {
        viewModelScope.launch {
            _state.update { AppListState.Loading }

            val result = runCatching {
                // Имитация загрузки из сети
                delay(500)
                DataSource.appList
            }

            result
                .onSuccess { apps ->
                    _state.update { AppListState.Content(apps) }
                }
                .onFailure { error ->
                    _state.update { AppListState.Error }
                    sendEvent(AppListEvent.ShowSnackbar("Ошибка загрузки: ${error.message}"))
                }
        }
    }

    // Обработка клика по элементу списка (переход на детали)
    fun onAppClick(app: App, onNavigate: (App) -> Unit) {
        onNavigate(app)
    }

    // Обработка клика по иконке приложения
    fun onAppIconClick(app: App) {
        sendEvent(AppListEvent.ShowSnackbar("Вы выбрали приложение: ${app.name}"))
    }

    // Обработка клика по логотипу
    fun onLogoClick() {
        sendEvent(AppListEvent.ShowSnackbar("Добро пожаловать в AppList!"))
    }

    // Повторная загрузка при ошибке
    fun onRetry() {
        loadApps()
    }

    // Отправка события
    private fun sendEvent(event: AppListEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
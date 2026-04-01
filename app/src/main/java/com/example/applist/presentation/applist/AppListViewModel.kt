package com.example.applist.presentation.applist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applist.domain.model.App
import com.example.applist.domain.repository.AppListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

// ViewModel для экрана списка приложений
@HiltViewModel
class AppListViewModel @Inject constructor(
    private val repository: AppListRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<AppListEvent>()
    val events: SharedFlow<AppListEvent> = _events.asSharedFlow()

    init {
        loadApps()
    }

    fun loadApps() {
        viewModelScope.launch {
            _state.update { AppListState.Loading }

            val result = runCatching {
                repository.getApps()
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

    fun onAppClick(app: App, onNavigate: (App) -> Unit) {
        onNavigate(app)
    }

    fun onAppIconClick(app: App) {
        sendEvent(AppListEvent.ShowSnackbar("Вы выбрали приложение: ${app.name}"))
    }

    fun onLogoClick() {
        sendEvent(AppListEvent.ShowSnackbar("Добро пожаловать в AppList!"))
    }

    fun onRetry() {
        loadApps()
    }

    private fun sendEvent(event: AppListEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
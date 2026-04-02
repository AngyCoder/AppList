package com.example.applist.presentation.applist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applist.domain.model.App
import com.example.applist.domain.repository.AppListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppListViewModel @Inject constructor(
    private val repository: AppListRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state.asStateFlow()

    private val _wishlistApps = MutableStateFlow<List<App>>(emptyList())
    val wishlistApps: StateFlow<List<App>> = _wishlistApps.asStateFlow()

    private val _events = MutableSharedFlow<AppListEvent>()
    val events: SharedFlow<AppListEvent> = _events.asSharedFlow()

    init {
        loadApps()
        observeWishlist()
    }

    private fun observeWishlist() {
        viewModelScope.launch {
            repository.observeWishlistApps()
                .catch { error ->
                    sendEvent(AppListEvent.ShowSnackbar("Ошибка загрузки вишлиста: ${error.message}"))
                }
                .collect { apps ->
                    _wishlistApps.value = apps
                }
        }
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

    fun onMenuClick() {
        sendEvent(AppListEvent.ShowSnackbar("Меню в разработке"))
    }

    fun onRetry() {
        loadApps()
    }

    // Удаление из вишлиста прямо из списка
    fun removeFromWishlist(app: App) {
        viewModelScope.launch {
            repository.toggleWishlistStatus(app.id, false)
            sendEvent(AppListEvent.ShowSnackbar("Удалено из избранного: ${app.name}"))
        }
    }

    private fun sendEvent(event: AppListEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
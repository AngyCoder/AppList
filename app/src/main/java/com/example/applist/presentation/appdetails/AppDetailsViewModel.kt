package com.example.applist.presentation.appdetails

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applist.domain.usecase.GetAppDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// ViewModel для экрана деталей приложения.
@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state: StateFlow<AppDetailsState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<AppDetailsEvent>()
    val events: SharedFlow<AppDetailsEvent> = _events.asSharedFlow()

    private var descriptionCollapsed = true

    //Получаем appId из навигации
    private val appId: String?
        get() = savedStateHandle.get<String>("appId")

    init {
        observeAppDetails()
    }

    // Подписываемся на Flow с деталями приложения.
    private fun observeAppDetails() {
        val id = appId
        if (id == null) {
            _state.update { AppDetailsState.Error }
            sendEvent(AppDetailsEvent.ShowSnackbar("Ошибка: ID приложения не передан"))
            return
        }

        viewModelScope.launch {
            getAppDetailsUseCase(id)
                .catch { error ->
                    Log.e("AppDetailsVM", "Error: ${error.message}", error)
                    _state.update { AppDetailsState.Error }
                    sendEvent(AppDetailsEvent.ShowSnackbar(error.message ?: "Ошибка загрузки"))
                }
                .collect { appDetails ->
                    _state.update {
                        AppDetailsState.Content(
                            appDetails = appDetails,
                            descriptionCollapsed = descriptionCollapsed
                        )
                    }
                }
        }
    }

    // Переключение статуса избранного.
    fun toggleWishlist() {
        val id = appId ?: return
        viewModelScope.launch {
            getAppDetailsUseCase.toggleWishlist(id)
            // После обновления БД, observeAppDetails автоматически получит новые данные
        }
    }

    // Переключение состояния описания
    fun toggleDescription() {
        descriptionCollapsed = !descriptionCollapsed
        val currentState = _state.value
        if (currentState is AppDetailsState.Content) {
            _state.update {
                currentState.copy(descriptionCollapsed = descriptionCollapsed)
            }
        }
    }

    fun onInstallClick() {
        sendEvent(AppDetailsEvent.ShowSnackbar("Установка пока не реализована"))
    }

    fun onDeveloperClick() {
        sendEvent(AppDetailsEvent.ShowSnackbar("Информация о разработчике"))
    }

    fun onShareClick() {
        sendEvent(AppDetailsEvent.ShowSnackbar("Функция скоро появится"))
    }

    fun onRetry() {
        observeAppDetails()
    }

    private fun sendEvent(event: AppDetailsEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
package com.example.applist.presentation.appdetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applist.domain.usecase.GetAppDetailsUseCase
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

    private val appId: String?
        get() = savedStateHandle.get<String>("appId")

    init {
        loadAppDetails()
    }

    fun loadAppDetails() {
        val id = appId
        if (id == null) {
            _state.update { AppDetailsState.Error }
            sendEvent(AppDetailsEvent.ShowSnackbar("Ошибка: ID приложения не передан"))
            return
        }

        viewModelScope.launch {
            _state.update { AppDetailsState.Loading }

            val result = runCatching {
                getAppDetailsUseCase(id)
            }

            result
                .onSuccess { appDetails ->
                    _state.update {
                        AppDetailsState.Content(
                            appDetails = appDetails,
                            descriptionCollapsed = descriptionCollapsed
                        )
                    }
                }
                .onFailure { error ->
                    _state.update { AppDetailsState.Error }
                    sendEvent(AppDetailsEvent.ShowSnackbar(error.message ?: "Ошибка загрузки"))
                }
        }
    }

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
        loadAppDetails()
    }

    private fun sendEvent(event: AppDetailsEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
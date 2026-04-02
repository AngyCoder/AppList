package com.example.applist.presentation.appdetails

import android.util.Log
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
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TAG = "AppDetailsVM"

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
        observeAppDetails()
    }

    private fun observeAppDetails() {
        val id = appId
        Log.d(TAG, "observeAppDetails called with id: $id")

        if (id == null) {
            Log.e(TAG, "appId is null!")
            _state.update { AppDetailsState.Error }
            sendEvent(AppDetailsEvent.ShowSnackbar("Ошибка: ID приложения не передан"))
            return
        }

        viewModelScope.launch {
            Log.d(TAG, "Starting flow collection for id: $id")
            getAppDetailsUseCase(id)
                .catch { error ->
                    Log.e(TAG, "Error in flow: ${error.message}", error)
                    _state.update { AppDetailsState.Error }
                    sendEvent(AppDetailsEvent.ShowSnackbar(error.message ?: "Ошибка загрузки"))
                }
                .collect { appDetails ->
                    Log.d(TAG, "Received appDetails: $appDetails")
                    _state.update {
                        AppDetailsState.Content(
                            appDetails = appDetails,
                            descriptionCollapsed = descriptionCollapsed
                        )
                    }
                }
        }
    }

    fun toggleWishlist() {
        val id = appId ?: return
        viewModelScope.launch {
            Log.d(TAG, "toggleWishlist called for id: $id")
            getAppDetailsUseCase.toggleWishlist(id)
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
        observeAppDetails()
    }

    private fun sendEvent(event: AppDetailsEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
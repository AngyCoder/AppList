package com.example.applist.presentation.appdetails

import androidx.annotation.StringRes

// События экрана деталей приложения.
sealed interface AppDetailsEvent {

    // Показать Snackbar с текстовым сообщением
    data class ShowSnackbar(val message: String) : AppDetailsEvent

    // Показать Snackbar с сообщением из ресурсов
    data class ShowSnackbarRes(@StringRes val messageResId: Int) : AppDetailsEvent
}
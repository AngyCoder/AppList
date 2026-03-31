package com.example.applist.presentation.applist

import androidx.annotation.StringRes
import com.example.applist.R

// События экрана списка приложений.
sealed interface AppListEvent {

    // Показать Snackbar с сообщением
    data class ShowSnackbar(val message: String) : AppListEvent

    // Показать Snackbar с сообщением из ресурсов
    data class ShowSnackbarRes(@StringRes val messageResId: Int) : AppListEvent
}
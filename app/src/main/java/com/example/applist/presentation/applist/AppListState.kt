package com.example.applist.presentation.applist

import androidx.compose.runtime.Immutable
import com.example.applist.domain.model.App

// Состояние экрана списка приложений.
@Immutable
sealed interface AppListState {

    // Состояние загрузки
    data object Loading : AppListState

    // Состояние ошибки
    data object Error : AppListState

    // Состояние с контентом
    data class Content(val apps: List<App>) : AppListState
}
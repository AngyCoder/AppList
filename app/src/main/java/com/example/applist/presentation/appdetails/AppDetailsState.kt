package com.example.applist.presentation.appdetails

import androidx.compose.runtime.Immutable
import com.example.applist.domain.model.AppDetails

@Immutable
sealed interface AppDetailsState {
    data object Loading : AppDetailsState
    data object Error : AppDetailsState
    data class Content(
        val appDetails: AppDetails,
        val descriptionCollapsed: Boolean
    ) : AppDetailsState
}
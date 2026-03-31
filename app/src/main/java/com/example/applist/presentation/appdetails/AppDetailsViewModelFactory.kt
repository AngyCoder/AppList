package com.example.applist.presentation.appdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.applist.domain.usecase.GetAppDetailsUseCase

// Factory для создания AppDetailsViewModel
class AppDetailsViewModelFactory(
    private val getAppDetailsUseCase: GetAppDetailsUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppDetailsViewModel::class.java)) {
            return AppDetailsViewModel(getAppDetailsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
package com.example.applist.domain.usecase

import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import com.example.applist.domain.repository.AppRepository

// Use case для получения деталей приложения
class GetAppDetailsUseCase(
    private val repository: AppRepository
) {

    suspend operator fun invoke(appId: Int): AppDetails {
        // Получаем данные из репозитория
        val appDetails = repository.getAppDetails(appId)

        // Пример бизнес-логики: запрещаем показывать игры
        if (appDetails.category == Category.GAME) {
            throw IllegalStateException("Игры временно недоступны")
        }

        // Другой пример бизнес-логики: проверка возрастного рейтинга
        if (appDetails.ageRating > 18) {
            throw IllegalStateException("Приложение доступно только пользователям старше 18 лет")
        }

        return appDetails
    }
}
package com.example.applist.data.api

import com.example.applist.R
import com.example.applist.data.dto.AppDetailsDto

// Эмуляция API бэкенда

class AppApi {

    // Получение деталей приложения по ID
    suspend fun getAppDetails(appId: Int): AppDetailsDto {
        // Эмулируем задержку сети
        kotlinx.coroutines.delay(500)

        // Возвращаем данные в зависимости от ID
        return when (appId) {
            1 -> AppDetailsDto(
                id = "1",
                name = "СберБанк Онлайн – с Салютом",
                developer = "Сбер",
                category = "FINANCE",
                ageRating = 18,
                size = 145.8f,
                iconResId = R.drawable.ic_sberbank,
                screenshotResIds = listOf(
                    R.drawable.sber_screenshot_1,
                    R.drawable.sber_screenshot_2,
                    R.drawable.sber_screenshot_3
                ),
                description = "СберБанк Онлайн — больше чем банк. Оплачивайте покупки, переводы, кредиты, вклады и другие услуги."
            )
            2 -> AppDetailsDto(
                id = "2",
                name = "Яндекс.Браузер — с Алисой",
                developer = "Яндекс",
                category = "UTILITIES",
                ageRating = 12,
                size = 89.3f,
                iconResId = R.drawable.ic_yandex_browser,
                screenshotResIds = listOf(
                    R.drawable.browser_screenshot_1,
                    R.drawable.browser_screenshot_2
                ),
                description = "Быстрый и безопасный браузер с Алисой. Защита от вирусов, встроенный VPN, умная лента."
            )
            3 -> AppDetailsDto(
                id = "3",
                name = "Почта Mail.ru",
                developer = "Mail.ru Group",
                category = "UTILITIES",
                ageRating = 12,
                size = 112.5f,
                iconResId = R.drawable.ic_mail,
                screenshotResIds = listOf(
                    R.drawable.mail_screenshot_1,
                    R.drawable.mail_screenshot_2
                ),
                description = "Почтовый клиент для любых ящиков. Быстрая работа, умная сортировка, встроенный календарь."
            )
            4 -> AppDetailsDto(
                id = "4",
                name = "Яндекс Навигатор",
                developer = "Яндекс",
                category = "MAPS",
                ageRating = 6,
                size = 156.2f,
                iconResId = R.drawable.ic_navigator,
                screenshotResIds = listOf(
                    R.drawable.navigator_screenshot_1,
                    R.drawable.navigator_screenshot_2,
                    R.drawable.navigator_screenshot_3
                ),
                description = "Парковки и заправки – по пути. Построение маршрутов с учетом пробок, камер и аварий."
            )
            5 -> AppDetailsDto(
                id = "5",
                name = "Мой МТС",
                developer = "МТС",
                category = "UTILITIES",
                ageRating = 12,
                size = 98.7f,
                iconResId = R.drawable.ic_mts,
                screenshotResIds = listOf(
                    R.drawable.mts_screenshot_1,
                    R.drawable.mts_screenshot_2
                ),
                description = "Мой МТС — центр экосистемы МТС. Управление услугами, балансом, бонусами и подписками."
            )
            6 -> AppDetailsDto(
                id = "6",
                name = "Яндекс — с Алисой",
                developer = "Яндекс",
                category = "UTILITIES",
                ageRating = 12,
                size = 67.4f,
                iconResId = R.drawable.ic_yandex,
                screenshotResIds = listOf(
                    R.drawable.yandex_screenshot_1,
                    R.drawable.yandex_screenshot_2
                ),
                description = "Яндекс — поиск всегда под рукой. Быстрый поиск, новости, погода, карты и голосовой помощник Алиса."
            )
            else -> throw IllegalArgumentException("App not found with id: $appId")
        }
    }
}
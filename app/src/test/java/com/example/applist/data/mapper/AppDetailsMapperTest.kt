package com.example.applist.data.mapper

import com.example.applist.data.dto.AppDetailsDto
import com.example.applist.domain.model.Category
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test

// Тесты для AppDetailsMapper. Проверяем преобразование DTO → AppDetails с хардкодными данными

class AppDetailsMapperTest {

    private lateinit var mapper: AppDetailsMapper

    @Before
    fun setUp() {
        mapper = AppDetailsMapper()
    }

    // ===== Тест 1: Корректное преобразование для QuickNote =====
    @Test
    fun `map QuickNote DTO EXPECT correct AppDetails`() {
        // Arrange
        val quickNoteId = "fa2e31b8-1234-4cf7-9914-108a170a1b01"
        val dto = AppDetailsDto(
            id = quickNoteId,
            name = "QuickNote",
            description = "Быстрые заметки",
            category = "Производительность",
            iconUrl = "https://example.com/quicknote.png"
        )

        // Act
        val result = mapper.map(dto)

        // Assert
        assertThat(result.id).isEqualTo(quickNoteId)
        assertThat(result.name).isEqualTo("QuickNote")
        assertThat(result.category).isEqualTo(Category.PRODUCTIVITY)
        assertThat(result.developer).isEqualTo("QuickNote Team")
        assertThat(result.ageRating).isEqualTo(6)
        assertThat(result.size).isEqualTo(45.2f)
        assertThat(result.isInWishlist).isFalse()
    }

    // ===== Тест 2: Корректное преобразование для Calmalist =====
    @Test
    fun `map Calmalist DTO EXPECT correct AppDetails`() {
        // Arrange
        val calmalistId = "82ea6f63-2b2a-43e1-b54c-ec62e6e27229"
        val dto = AppDetailsDto(
            id = calmalistId,
            name = "Calmalist",
            description = "Список дел",
            category = "Производительность",
            iconUrl = "https://example.com/calmalist.png"
        )

        // Act
        val result = mapper.map(dto)

        // Assert
        assertThat(result.id).isEqualTo(calmalistId)
        assertThat(result.name).isEqualTo("Calmalist")
        assertThat(result.developer).isEqualTo("Calmalist Studio")
        assertThat(result.ageRating).isEqualTo(6)
        assertThat(result.size).isEqualTo(32.8f)
    }


    // ===== Тест 3: Неизвестная категория → Category.APP (дефолт) =====
    @Test
    fun `map unknown category EXPECT default APP category`() {
        // Arrange
        val dto = AppDetailsDto(
            id = "test-id",
            name = "Unknown App",
            description = "Desc",
            category = "НесуществующаяКатегория",
            iconUrl = "url"
        )

        // Act
        val result = mapper.map(dto)

        // Assert
        assertThat(result.category).isEqualTo(Category.APP)
    }

    // ===== Тест 4: Проверка наличия скриншотов =====
    @Test
    fun `map any DTO EXPECT non-empty screenshot list`() {
        // Arrange
        val dto = AppDetailsDto(
            id = "any-id",
            name = "Any",
            description = "Desc",
            category = "Игры",
            iconUrl = "url"
        )

        // Act
        val result = mapper.map(dto)

        // Assert
        // Скриншоты не пустые, даже если это заглушки
        assertThat(result.screenshotResIds).isNotEmpty()
    }

    // ===== Тест 5: Проверка размера приложения для разных ID =====
    @Test
    fun `map different app ids EXPECT correct size based on ID`() {
        // Arrange & Act
        val quickNoteId = "fa2e31b8-1234-4cf7-9914-108a170a1b01"
        val calmalistId = "82ea6f63-2b2a-43e1-b54c-ec62e6e27229"
        val fitRiverId = "c6f64035-c432-4aad-a550-a1dac2d3b047"
        val unknownId = "unknown-id"

        val quickNoteDto = AppDetailsDto(quickNoteId, "QuickNote", "Desc", "Игры", "url")
        val calmalistDto = AppDetailsDto(calmalistId, "Calmalist", "Desc", "Игры", "url")
        val fitRiverDto = AppDetailsDto(fitRiverId, "FitRiver", "Desc", "Игры", "url")
        val unknownDto = AppDetailsDto(unknownId, "Unknown", "Desc", "Игры", "url")

        // Assert
        assertThat(mapper.map(quickNoteDto).size).isEqualTo(45.2f)
        assertThat(mapper.map(calmalistDto).size).isEqualTo(32.8f)
        assertThat(mapper.map(fitRiverDto).size).isEqualTo(78.5f)
        assertThat(mapper.map(unknownDto).size).isEqualTo(50f)
    }
}
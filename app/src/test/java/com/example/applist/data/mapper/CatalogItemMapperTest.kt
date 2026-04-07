package com.example.applist.data.mapper

import com.example.applist.data.dto.CatalogItemDto
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test

// Тесты для CatalogItemMapper. Проверяем, что DTO правильно преобразуется в доменную модель App

class CatalogItemMapperTest {

    private lateinit var mapper: CatalogItemMapper

    @Before
    fun setUp() {
        mapper = CatalogItemMapper()
    }

    // ===== Тест 1: Корректное преобразование одного DTO =====
    @Test
    fun `map single DTO EXPECT correct App model`() {
        // Arrange
        val dto = CatalogItemDto(
            id = "test-id-123",
            name = "QuickNote",
            description = "Приложение для заметок",
            category = "Производительность",
            iconUrl = "https://example.com/icon.png"
        )

        // Act
        val result = mapper.map(dto)

        // Assert
        assertThat(result.id).isEqualTo("test-id-123")
        assertThat(result.name).isEqualTo("QuickNote")
        assertThat(result.description).isEqualTo("Приложение для заметок")
        assertThat(result.category).isEqualTo("Производительность")
        assertThat(result.iconUrl).isEqualTo("https://example.com/icon.png")
        assertThat(result.categoryEnum).isNull()
    }

    // ===== Тест 2: Преобразование пустого списка =====
    @Test
    fun `map empty list EXPECT empty list`() {
        // Arrange
        val emptyList = emptyList<CatalogItemDto>()

        // Act
        val result = mapper.mapList(emptyList)

        // Assert
        assertThat(result).isEmpty()
    }

    // ===== Тест 3: Преобразование списка из нескольких DTO =====
    @Test
    fun `map multiple DTOs EXPECT correct size and order`() {
        // Arrange
        val dtos = listOf(
            CatalogItemDto("1", "App1", "Desc1", "Игры", "url1"),
            CatalogItemDto("2", "App2", "Desc2", "Музыка", "url2"),
            CatalogItemDto("3", "App3", "Desc3", "Видео", "url3")
        )

        // Act
        val result = mapper.mapList(dtos)

        // Assert
        assertThat(result).hasSize(3)
        assertThat(result[0].name).isEqualTo("App1")
        assertThat(result[1].name).isEqualTo("App2")
        assertThat(result[2].name).isEqualTo("App3")
    }

    // ===== Тест 4: Проверка что categoryEnum всегда null =====
    @Test
    fun `map DTO EXPECT categoryEnum is always null`() {
        // Arrange
        val dto = CatalogItemDto("1", "Test", "Desc", "Игры", "url")

        // Act
        val result = mapper.map(dto)

        // Assert
        // categoryEnum должен быть null для каталога
        assertThat(result.categoryEnum).isNull()
    }

    // ===== Тест 5: Проверка с минимальными данными =====
    @Test
    fun `map DTO with minimal data EXPECT no crashes`() {
        // Arrange
        val dto = CatalogItemDto(
            id = "minimal-id",
            name = "",
            description = "",
            category = "",
            iconUrl = ""
        )

        // Act
        val result = mapper.map(dto)

        // Assert
        assertThat(result.id).isEqualTo("minimal-id")
        assertThat(result.name).isEmpty()
        assertThat(result.description).isEmpty()
        assertThat(result.category).isEmpty()
        assertThat(result.iconUrl).isEmpty()
        // Тест не должен упасть, даже с пустыми строками
        assertThat(result.categoryEnum).isNull()
    }
}
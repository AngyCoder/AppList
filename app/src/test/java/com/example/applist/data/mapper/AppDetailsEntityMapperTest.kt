package com.example.applist.data.mapper

import com.example.applist.data.local.AppDetailsEntity
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test

// Тесты для AppDetailsEntityMapper. Проверяем двустороннее преобразование: Domain ↔ Entity

class AppDetailsEntityMapperTest {

    private lateinit var mapper: AppDetailsEntityMapper

    @Before
    fun setUp() {
        mapper = AppDetailsEntityMapper()
    }

    // ===== Тест 1: Domain → Entity (прямое преобразование) =====
    @Test
    fun `toEntity EXPECT correct Entity from Domain`() {
        // Arrange
        val domain = AppDetails(
            id = "test-id",
            name = "TestApp",
            description = "Test description",
            category = Category.GAME,
            developer = "Test Developer",
            ageRating = 12,
            size = 100.5f,
            iconUrl = "https://test.com/icon.png",
            screenshotResIds = listOf(1, 2, 3),
            isInWishlist = true
        )

        // Act
        val entity = mapper.toEntity(domain)

        // Assert
        assertThat(entity.id).isEqualTo(domain.id)
        assertThat(entity.name).isEqualTo(domain.name)
        assertThat(entity.description).isEqualTo(domain.description)
        assertThat(entity.category).isEqualTo(domain.category)
        assertThat(entity.developer).isEqualTo(domain.developer)
        assertThat(entity.ageRating).isEqualTo(domain.ageRating)
        assertThat(entity.size).isEqualTo(domain.size)
        assertThat(entity.iconUrl).isEqualTo(domain.iconUrl)
        assertThat(entity.isInWishlist).isEqualTo(domain.isInWishlist)
        // screenshots не маппится (null)
        assertThat(entity.screenshots).isNull()
    }

    // ===== Тест 2: Entity → Domain (обратное преобразование) =====
    @Test
    fun `toDomain EXPECT correct Domain from Entity`() {
        // Arrange
        val entity = AppDetailsEntity(
            id = "entity-id",
            name = "EntityApp",
            description = "Entity description",
            category = Category.MUSIC,
            developer = "Entity Dev",
            ageRating = 6,
            size = 50.0f,
            iconUrl = "https://entity.com/icon.png",
            screenshots = null,
            lastUpdated = 123456789L,
            isInWishlist = false
        )

        // Act
        val domain = mapper.toDomain(entity)

        // Assert
        assertThat(domain.id).isEqualTo(entity.id)
        assertThat(domain.name).isEqualTo(entity.name)
        assertThat(domain.description).isEqualTo(entity.description)
        assertThat(domain.category).isEqualTo(entity.category)
        assertThat(domain.developer).isEqualTo(entity.developer)
        assertThat(domain.ageRating).isEqualTo(entity.ageRating)
        assertThat(domain.size).isEqualTo(entity.size)
        assertThat(domain.iconUrl).isEqualTo(entity.iconUrl)
        assertThat(domain.isInWishlist).isEqualTo(entity.isInWishlist)
        // screenshotResIds пустой (заглушка)
        assertThat(domain.screenshotResIds).isEmpty()
    }

    // ===== Тест 3: Domain → Entity → Domain (круговая целостность) =====
    @Test
    fun `toEntity then toDomain EXPECT same data (except screenshots)`() {
        // Arrange
        val originalDomain = AppDetails(
            id = "circle-id",
            name = "CircleApp",
            description = "Circle description",
            category = Category.VIDEO,
            developer = "Circle Dev",
            ageRating = 18,
            size = 200.0f,
            iconUrl = "https://circle.com/icon.png",
            screenshotResIds = listOf(1, 2),
            isInWishlist = true
        )

        // Act
        val entity = mapper.toEntity(originalDomain)
        val resultDomain = mapper.toDomain(entity)

        // Assert
        assertThat(resultDomain.id).isEqualTo(originalDomain.id)
        assertThat(resultDomain.name).isEqualTo(originalDomain.name)
        assertThat(resultDomain.description).isEqualTo(originalDomain.description)
        assertThat(resultDomain.category).isEqualTo(originalDomain.category)
        assertThat(resultDomain.developer).isEqualTo(originalDomain.developer)
        assertThat(resultDomain.ageRating).isEqualTo(originalDomain.ageRating)
        assertThat(resultDomain.size).isEqualTo(originalDomain.size)
        assertThat(resultDomain.iconUrl).isEqualTo(originalDomain.iconUrl)
        assertThat(resultDomain.isInWishlist).isEqualTo(originalDomain.isInWishlist)
        // screenshots не восстанавливаются (заглушка)
    }

    // ===== Тест 4: Entity с isInWishlist = true =====
    @Test
    fun `toDomain with isInWishlist true EXPECT correct flag`() {
        // Arrange
        val entity = AppDetailsEntity(
            id = "wishlist-id",
            name = "WishlistApp",
            description = "Desc",
            category = Category.BOOKS,
            developer = "Dev",
            ageRating = 12,
            size = 10f,
            iconUrl = "url",
            isInWishlist = true
        )

        // Act
        val domain = mapper.toDomain(entity)

        // Assert
        assertThat(domain.isInWishlist).isTrue()
    }

    // ===== Тест 5: Минимальные данные не вызывают ошибок =====
    @Test
    fun `toEntity with minimal data EXPECT no crashes`() {
        // Arrange
        val domain = AppDetails(
            id = "minimal",
            name = "",
            description = "",
            category = Category.APP,
            developer = "",
            ageRating = 0,
            size = 0f,
            iconUrl = "",
            screenshotResIds = emptyList(),
            isInWishlist = false
        )

        // Act & Assert (просто проверяем что не упало)
        val entity = mapper.toEntity(domain)
        assertThat(entity.id).isEqualTo("minimal")
    }
}
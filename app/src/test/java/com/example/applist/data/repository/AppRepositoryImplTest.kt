package com.example.applist.data.repository

import android.util.Log
import com.example.applist.data.api.CatalogApi
import com.example.applist.data.dto.AppDetailsDto
import com.example.applist.data.local.AppDetailsDao
import com.example.applist.data.local.AppDetailsEntity
import com.example.applist.data.mapper.AppDetailsEntityMapper
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import com.google.common.truth.Truth.assertThat
import io.mockk.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class AppRepositoryImplTest {

    private lateinit var api: CatalogApi
    private lateinit var dao: AppDetailsDao
    private lateinit var mapper: AppDetailsMapper
    private lateinit var entityMapper: AppDetailsEntityMapper
    private lateinit var repository: AppRepositoryImpl

    @Before
    fun setUp() {
        api = mockk()
        dao = mockk()
        mapper = mockk()
        entityMapper = mockk()
        repository = AppRepositoryImpl(api, dao, mapper, entityMapper)

        mockkStatic(Log::class)
        every { Log.d(any(), any<String>()) } returns 0
        every { Log.e(any(), any<String>()) } returns 0
        every { Log.i(any(), any<String>()) } returns 0
        every { Log.w(any(), any<String>()) } returns 0
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    // ===== Тест 1: Данные есть в БД — возвращаем из кэша, сеть не трогаем =====
    @Test
    fun `observeAppDetails when in DB EXPECT return from DB and not call API`() = runTest {
        // Arrange
        val appId = "cached-id"
        val entity = AppDetailsEntity(
            id = appId, name = "Cached App", description = "From DB",
            category = Category.APP, developer = "Dev", ageRating = 3,
            size = 10f, iconUrl = "cached-url", isInWishlist = false
        )
        val domain = AppDetails(
            id = appId, name = "Cached App", description = "From DB",
            category = Category.APP, developer = "Dev", ageRating = 3,
            size = 10f, iconUrl = "cached-url", screenshotResIds = emptyList(),
            isInWishlist = false
        )

        coEvery { dao.getAppDetails(appId) } returns flowOf(entity)
        coEvery { entityMapper.toDomain(entity) } returns domain

        // Act
        val result = repository.observeAppDetails(appId).first()

        // Assert
        assertThat(result.name).isEqualTo("Cached App")

        // API не должна вызываться
        coVerify(exactly = 0) { api.getAppDetails(any()) }
    }

    // ===== Тест 2: Данных нет в БД — идём в сеть, сохраняем =====
    @Test
    fun `observeAppDetails when NOT in DB EXPECT fetch from API and save`() = runTest {
        // Arrange
        val appId = "network-id"
        val dto = AppDetailsDto(
            id = appId, name = "Network App", description = "From API",
            category = "Игры", iconUrl = "network-url"
        )
        val domain = AppDetails(
            id = appId, name = "Network App", description = "From API",
            category = Category.GAME, developer = "Default", ageRating = 12,
            size = 50f, iconUrl = "network-url", screenshotResIds = emptyList(),
            isInWishlist = false
        )
        val entity = AppDetailsEntity(
            id = appId, name = "Network App", description = "From API",
            category = Category.GAME, developer = "Default", ageRating = 12,
            size = 50f, iconUrl = "network-url", isInWishlist = false
        )

        coEvery { dao.getAppDetails(appId) } returns flowOf(null)
        coEvery { api.getAppDetails(appId) } returns dto
        coEvery { mapper.map(dto) } returns domain
        coEvery { entityMapper.toEntity(domain) } returns entity
        coEvery { dao.insertAppDetails(entity) } returns Unit

        // Act
        val result = repository.observeAppDetails(appId).first()

        // Assert
        assertThat(result.name).isEqualTo("Network App")

        coVerify(exactly = 1) { api.getAppDetails(appId) }
        coVerify(exactly = 1) { dao.insertAppDetails(entity) }
    }

    // ===== Тест 3: Переключение вишлиста — меняем статус =====
    @Test
    fun `toggleWishlist EXPECT update status in DB`() = runTest {
        // Arrange
        val appId = "toggle-id"
        val currentEntity = AppDetailsEntity(
            id = appId, name = "App", description = "Desc",
            category = Category.APP, developer = "Dev", ageRating = 3,
            size = 10f, iconUrl = "url", isInWishlist = false
        )

        coEvery { dao.getAppDetails(appId) } returns flowOf(currentEntity)
        coEvery { dao.updateWishlistStatus(appId, true) } returns Unit

        // Act
        repository.toggleWishlist(appId)

        // Assert
        coVerify(exactly = 1) { dao.updateWishlistStatus(appId, true) }
    }

    // ===== Тест 4: Повторный вызов observeAppDetails использует кэш =====
    @Test
    fun `observeAppDetails called multiple times EXPECT uses cache`() = runTest {
        // Arrange
        val appId = "multi-cache-id"
        val entity = AppDetailsEntity(
            id = appId, name = "Cached", description = "Desc",
            category = Category.APP, developer = "Dev", ageRating = 3,
            size = 10f, iconUrl = "url", isInWishlist = false
        )
        val domain = AppDetails(
            id = appId, name = "Cached", description = "Desc",
            category = Category.APP, developer = "Dev", ageRating = 3,
            size = 10f, iconUrl = "url", screenshotResIds = emptyList(),
            isInWishlist = false
        )

        coEvery { dao.getAppDetails(appId) } returns flowOf(entity)
        coEvery { entityMapper.toDomain(entity) } returns domain

        // Act
        val result1 = repository.observeAppDetails(appId).first()
        val result2 = repository.observeAppDetails(appId).first()

        // Assert
        assertThat(result1.name).isEqualTo("Cached")
        assertThat(result2.name).isEqualTo("Cached")

        // API не вызывалась
        coVerify(exactly = 0) { api.getAppDetails(any()) }
    }

    // ===== Тест 5: Ошибка в API обрабатывается корректно =====
    @Test
    fun `observeAppDetails when API fails EXPECT exception propagated`() = runTest {
        // Arrange
        val appId = "error-id"
        val exception = RuntimeException("Network error")

        coEvery { dao.getAppDetails(appId) } returns flowOf(null)
        coEvery { api.getAppDetails(appId) } throws exception

        // Act & Assert
        var caughtException: Throwable? = null
        try {
            repository.observeAppDetails(appId).first()
        } catch (e: Exception) {
            caughtException = e
        }

        assertThat(caughtException).isNotNull()
        assertThat(caughtException?.message).isEqualTo("Network error")
    }
}
package com.example.applist.data.repository

import com.example.applist.data.api.CatalogApi
import com.example.applist.data.dto.CatalogItemDto
import com.example.applist.data.local.AppDetailsDao
import com.example.applist.data.mapper.AppDetailsEntityMapper
import com.example.applist.data.mapper.CatalogItemMapper
import com.example.applist.domain.model.App
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class AppListRepositoryImplTest {

    private lateinit var api: CatalogApi
    private lateinit var dao: AppDetailsDao
    private lateinit var catalogMapper: CatalogItemMapper
    private lateinit var entityMapper: AppDetailsEntityMapper
    private lateinit var repository: AppListRepositoryImpl

    @Before
    fun setUp() {
        api = mockk()
        dao = mockk()
        catalogMapper = mockk()
        entityMapper = mockk()
        repository = AppListRepositoryImpl(api, dao, catalogMapper, entityMapper)
    }


    // ===== Тест 1: getApps() успешно получает список из API =====
    @Test
    fun `getApps EXPECT returns mapped list from API`() = runTest {
        // Arrange
        val dtos = listOf(
            CatalogItemDto("1", "App1", "Desc1", "Игры", "url1"),
            CatalogItemDto("2", "App2", "Desc2", "Музыка", "url2")
        )
        val expectedApps = listOf(
            App("1", "App1", "Desc1", "Игры", "url1"),
            App("2", "App2", "Desc2", "Музыка", "url2")
        )

        coEvery { api.getCatalog() } returns dtos
        coEvery { catalogMapper.mapList(dtos) } returns expectedApps

        // Act
        val result = repository.getApps()

        // Assert
        assertThat(result.size).isEqualTo(2)
        assertThat(result[0].name).isEqualTo("App1")
        assertThat(result[1].name).isEqualTo("App2")

        coVerify(exactly = 1) { api.getCatalog() }
    }

    // ===== Тест 2: Пустой список из API =====
    @Test
    fun `getApps when API returns empty list EXPECT empty list`() = runTest {
        // Arrange
        coEvery { api.getCatalog() } returns emptyList()
        coEvery { catalogMapper.mapList(emptyList()) } returns emptyList()

        // Act
        val result = repository.getApps()

        // Assert
        assertThat(result).isEmpty()
    }

    // ===== Тест 3: observeWishlistApps возвращает Flow с избранными =====
    @Test
    fun `observeWishlistApps EXPECT returns non-null Flow`() = runTest {
        // Arrange
        coEvery { dao.getAllWishlistApps() } returns flowOf(emptyList())

        // Act
        val result = repository.observeWishlistApps()

        // Assert
        assertThat(result).isNotNull()
    }

    // ===== Тест 4: Пустой вишлист =====
    @Test
    fun `observeWishlistApps when empty EXPECT empty list`() = runTest {
        // Arrange
        coEvery { dao.getAllWishlistApps() } returns flowOf(emptyList())

        // Act
        val result = repository.observeWishlistApps().first()

        // Assert
        assertThat(result).isEmpty()
    }

    // ===== Тест 5: toggleWishlistStatus вызывает DAO =====
    @Test
    fun `toggleWishlistStatus EXPECT calls DAO update`() = runTest {
        // Arrange
        val appId = "toggle-wishlist-id"
        coEvery { dao.updateWishlistStatus(appId, true) } returns Unit

        // Act
        repository.toggleWishlistStatus(appId, true)

        // Assert
        coVerify(exactly = 1) { dao.updateWishlistStatus(appId, true) }
    }

    // ===== Тест 6: toggleWishlistStatus с false =====
    @Test
    fun `toggleWishlistStatus with false EXPECT calls DAO with false`() = runTest {
        // Arrange
        val appId = "toggle-wishlist-id-2"
        coEvery { dao.updateWishlistStatus(appId, false) } returns Unit

        // Act
        repository.toggleWishlistStatus(appId, false)

        // Assert
        coVerify(exactly = 1) { dao.updateWishlistStatus(appId, false) }
    }
}
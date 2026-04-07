package com.example.applist.domain.usecase

import android.util.Log
import app.cash.turbine.test
import com.example.applist.domain.model.AppDetails
import com.example.applist.domain.model.Category
import com.example.applist.domain.repository.AppRepository
import com.google.common.truth.Truth.assertThat
import io.mockk.*
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class GetAppDetailsUseCaseTest {
    private lateinit var repository: AppRepository
    private lateinit var useCase: GetAppDetailsUseCase

    @Before
    fun setUp() {
        repository = mockk(relaxed = true)
        useCase = GetAppDetailsUseCase(repository)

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

    // ===== Тест 1: Успешное получение деталей =====
    @Test
    fun `invoke with existing appId EXPECT correct AppDetails`() = runTest {
        // Arrange
        val testAppId = "test-123"
        val expectedDetails = AppDetails(
            id = testAppId,
            name = "Test App",
            description = "Test Description",
            category = Category.GAME,
            developer = "Test Dev",
            ageRating = 12,
            size = 50f,
            iconUrl = "https://test.com/icon.png",
            screenshotResIds = emptyList(),
            isInWishlist = false
        )

        coEvery { repository.observeAppDetails(testAppId) } returns flowOf(expectedDetails)

        // Act & Assert
        useCase(testAppId).test {
            val result = awaitItem()
            assertThat(result.id).isEqualTo(testAppId)
            assertThat(result.name).isEqualTo("Test App")
            assertThat(result.developer).isEqualTo("Test Dev")
            awaitComplete()
        }
    }

    // ===== Тест 2: Переключение вишлиста вызывает метод репозитория =====
    @Test
    fun `toggleWishlist EXPECT repository method called`() = runTest {
        // Arrange
        val testAppId = "wishlist-test-456"
        coEvery { repository.toggleWishlist(testAppId) } returns Unit

        // Act
        useCase.toggleWishlist(testAppId)

        // Assert
        coVerify(exactly = 1) { repository.toggleWishlist(testAppId) }
    }

    // ===== Тест 3: Flow должен эмитить несколько значений =====
    @Test
    fun `invoke when details change EXPECT multiple emissions`() = runTest {
        // Arrange
        val testAppId = "multi-789"
        val firstDetails = AppDetails(
            id = testAppId, name = "First", description = "First desc",
            category = Category.APP, developer = "Dev1", ageRating = 3,
            size = 10f, iconUrl = "url1", isInWishlist = false
        )
        val secondDetails = firstDetails.copy(name = "Second", isInWishlist = true)

        coEvery { repository.observeAppDetails(testAppId) } returns flowOf(firstDetails, secondDetails)

        // Act & Assert
        useCase(testAppId).test {
            val first = awaitItem()
            assertThat(first.name).isEqualTo("First")
            assertThat(first.isInWishlist).isFalse()

            val second = awaitItem()
            assertThat(second.name).isEqualTo("Second")
            assertThat(second.isInWishlist).isTrue()

            awaitComplete()
        }
    }

    // ===== Тест 4: UseCase не должен менять данные =====
    @Test
    fun `invoke EXPECT same data as repository returns`() = runTest {
        // Arrange
        val testAppId = "no-change-id"
        val repositoryData = AppDetails(
            id = testAppId, name = "Original", description = "Original desc",
            category = Category.MUSIC, developer = "Original Dev", ageRating = 6,
            size = 20f, iconUrl = "original-url", isInWishlist = false
        )

        coEvery { repository.observeAppDetails(testAppId) } returns flowOf(repositoryData)

        // Act
        val result = useCase(testAppId)

        // Assert
        result.test {
            val emitted = awaitItem()
            assertThat(emitted).isEqualTo(repositoryData)
            awaitComplete()
        }
    }

    // ===== Тест 5: Разные appId возвращают разные данные =====
    @Test
    fun `invoke with different ids EXPECT different flows`() = runTest {
        // Arrange
        val appId1 = "app-1"
        val appId2 = "app-2"

        val details1 = AppDetails(
            id = appId1, name = "App One", description = "Desc1",
            category = Category.GAME, developer = "Dev1", ageRating = 12,
            size = 30f, iconUrl = "url1", isInWishlist = false
        )
        val details2 = AppDetails(
            id = appId2, name = "App Two", description = "Desc2",
            category = Category.VIDEO, developer = "Dev2", ageRating = 18,
            size = 80f, iconUrl = "url2", isInWishlist = true
        )

        coEvery { repository.observeAppDetails(appId1) } returns flowOf(details1)
        coEvery { repository.observeAppDetails(appId2) } returns flowOf(details2)

        // Act & Assert
        useCase(appId1).test {
            val result = awaitItem()
            assertThat(result.name).isEqualTo("App One")
            awaitComplete()
        }

        useCase(appId2).test {
            val result = awaitItem()
            assertThat(result.name).isEqualTo("App Two")
            awaitComplete()
        }
    }
}
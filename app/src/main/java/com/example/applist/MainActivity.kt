package com.example.applist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.applist.data.api.AppApi
import com.example.applist.data.mapper.AppDetailsMapper
import com.example.applist.data.mapper.CategoryMapper
import com.example.applist.data.repository.AppListRepositoryImpl
import com.example.applist.data.repository.AppRepositoryImpl
import com.example.applist.domain.model.App
import com.example.applist.domain.repository.AppListRepository
import com.example.applist.domain.repository.AppRepository
import com.example.applist.domain.usecase.GetAppDetailsUseCase
import com.example.applist.presentation.appdetails.AppDetailsScreen
import com.example.applist.presentation.appdetails.AppDetailsViewModel
import com.example.applist.presentation.appdetails.AppDetailsViewModelFactory
import com.example.applist.presentation.applist.AppListViewModel
import com.example.applist.presentation.applist.AppListViewModelFactory
import com.example.applist.ui.navigation.APP_DETAILS_ROUTE
import com.example.applist.ui.navigation.APP_LIST_ROUTE
import com.example.applist.ui.navigation.appDetailsRoute
import com.example.applist.ui.screens.AppListScreen
import com.example.applist.ui.theme.AppListTheme

class MainActivity : ComponentActivity() {

    // Создание зависимостей (в реальном проекте используется DI)

    private val categoryMapper = CategoryMapper()
    private val appDetailsMapper = AppDetailsMapper(categoryMapper)
    private val appApi = AppApi()
    private val appRepository: AppRepository = AppRepositoryImpl(appApi, appDetailsMapper)
    private val getAppDetailsUseCase = GetAppDetailsUseCase(appRepository)
    private val appListRepository: AppListRepository = AppListRepositoryImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppListTheme {
                AppNavigation()
            }
        }
    }

    @Composable
    fun AppNavigation() {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = APP_LIST_ROUTE
        ) {
            composable(route = APP_LIST_ROUTE) {
                // Создаем ViewModel с передачей репозитория
                val viewModel: AppListViewModel = viewModel(
                    factory = AppListViewModelFactory(appListRepository)
                )

                AppListScreen(
                    viewModel = viewModel,
                    onAppClick = { app ->
                        navController.navigate(appDetailsRoute(app.id))
                    }
                )
            }

            composable(route = APP_DETAILS_ROUTE) { backStackEntry ->
                val appId = backStackEntry.arguments?.getString("appId")?.toIntOrNull()

                if (appId != null) {
                    val viewModel: AppDetailsViewModel = viewModel(
                        factory = AppDetailsViewModelFactory(getAppDetailsUseCase)
                    )

                    AppDetailsScreen(
                        viewModel = viewModel,
                        onBackClick = { navController.popBackStack() },
                        appId = appId
                    )
                }
            }
        }
    }
}
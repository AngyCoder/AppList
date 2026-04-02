package com.example.applist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.applist.domain.model.App
import com.example.applist.presentation.appdetails.AppDetailsScreen
import com.example.applist.presentation.appdetails.AppDetailsViewModel
import com.example.applist.presentation.applist.AppListViewModel
import com.example.applist.ui.navigation.APP_DETAILS_ROUTE
import com.example.applist.ui.navigation.APP_LIST_ROUTE
import com.example.applist.ui.navigation.appDetailsRoute
import com.example.applist.ui.screens.AppListScreen
import com.example.applist.ui.theme.AppListTheme
import dagger.hilt.android.AndroidEntryPoint

private const val TAG = "MainActivity"

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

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
                val viewModel: AppListViewModel = hiltViewModel()
                AppListScreen(
                    viewModel = viewModel,
                    onAppClick = { app ->
                        Log.d(TAG, "App clicked: ${app.id} - ${app.name}")
                        navController.navigate(appDetailsRoute(app.id))
                    }
                )
            }

            composable(route = APP_DETAILS_ROUTE) { backStackEntry ->
                val appId = backStackEntry.arguments?.getString("appId")
                Log.d(TAG, "Navigation to details with appId: $appId")

                if (appId != null) {
                    val viewModel: AppDetailsViewModel = hiltViewModel()
                    AppDetailsScreen(
                        viewModel = viewModel,
                        onBackClick = { navController.popBackStack() },
                        appId = appId
                    )
                } else {
                    Log.e(TAG, "appId is null in navigation arguments!")
                }
            }
        }
    }
}
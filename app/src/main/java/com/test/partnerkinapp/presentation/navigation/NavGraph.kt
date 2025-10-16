package com.test.partnerkinapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.test.partnerkinapp.presentation.screens.conferences.ConferencesScreen
import com.test.partnerkinapp.presentation.screens.detail.ConferenceDetailScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Conferences.route
    ) {
        composable(route = Screen.Conferences.route) {
            ConferencesScreen(
                onNavigateToDetail = { conferenceId ->
                    navController.navigate(Screen.ConferenceDetail.createRoute(conferenceId))
                }
            )
        }
        
        composable(
            route = Screen.ConferenceDetail.route,
            arguments = listOf(navArgument("conferenceId") { type = NavType.IntType })
        ) { backStackEntry ->
            val conferenceId = backStackEntry.arguments?.getInt("conferenceId") ?: return@composable
            ConferenceDetailScreen(
                conferenceId = conferenceId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

sealed class Screen(val route: String) {
    data object Conferences : Screen("conferences")
    data object ConferenceDetail : Screen("conference/{conferenceId}") {
        fun createRoute(conferenceId: Int) = "conference/$conferenceId"
    }
}


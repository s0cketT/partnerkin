package com.example.testovoe.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.testovoe.presentation.conference_details.components.ConferenceDetailsScreen
import com.example.testovoe.presentation.conference_screen.components.ConferenceScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Conference.route,
        modifier = modifier.fillMaxSize()
    ) {
        composable(Screen.Conference.route) {
            ConferenceScreen(navController = navController)
        }

        composable(
            route = Screen.ConferenceDetails.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            ConferenceDetailsScreen(navController = navController, id = id)
        }
    }
}
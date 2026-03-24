package com.cricket.crickherostask.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cricket.crickherostask.presentation.features.comments.CommentsScreen
import com.cricket.crickherostask.presentation.features.home.HomeScreen
import com.cricket.crickherostask.presentation.features.scoring.ScoringScreen
import com.cricket.crickherostask.presentation.features.splash.SplashScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash
    ) {
        composable<Screen.Splash> {
            SplashScreen(
                onVideoEnd = {
                    navController.navigate(Screen.Home) {
                        popUpTo(Screen.Splash) { inclusive = true }
                    }
                }
            )
        }
        composable<Screen.Home> {
            HomeScreen(
                onNavigateToScoring = { navController.navigate(Screen.Scoring) },
                onNavigateToComments = { navController.navigate(Screen.Comments) }
            )
        }
        composable<Screen.Scoring> {
            ScoringScreen(onBack = { navController.popBackStack() })
        }
        composable<Screen.Comments> {
            CommentsScreen(onBack = { navController.popBackStack() })
        }
    }
}

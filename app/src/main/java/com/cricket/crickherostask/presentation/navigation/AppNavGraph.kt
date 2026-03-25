package com.cricket.crickherostask.presentation.navigation

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cricket.crickherostask.presentation.features.comments.CommentsScreen
import com.cricket.crickherostask.presentation.features.home.HomeScreen
import com.cricket.crickherostask.presentation.features.scoring.ScoringActivity
import com.cricket.crickherostask.presentation.features.splash.SplashScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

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
                onNavigateToScoring = {
                    val intent = Intent(context, ScoringActivity::class.java)
                    context.startActivity(intent)
                },
                onNavigateToComments = { navController.navigate(Screen.Comments) }
            )
        }
        composable<Screen.Comments> {
            CommentsScreen(onBack = { navController.popBackStack() })
        }
    }
}

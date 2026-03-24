package com.cricket.crickherostask.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Splash : Screen()
    
    @Serializable
    data object Home : Screen()
    
    @Serializable
    data object Scoring : Screen()
    
    @Serializable
    data object Comments : Screen()
}

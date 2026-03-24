package com.cricket.crickherostask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.cricket.crickherostask.presentation.navigation.AppNavGraph
import com.cricket.crickherostask.ui.theme.CrickHerosTaskTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CrickHerosTaskTheme {
                AppNavGraph()
            }
        }
    }
}

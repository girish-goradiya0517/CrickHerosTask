package com.cricket.crickherostask.presentation.features.home

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Comment
import androidx.compose.material.icons.filled.Scoreboard
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.cricket.crickherostask.R
import com.cricket.crickherostask.presentation.features.home.components.HomeCard
import com.cricket.crickherostask.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToScoring: () -> Unit,
    onNavigateToComments: () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = true
        }
    }

    Scaffold(
        containerColor = LightGrayBg,
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.home_title),
                        color = CommentTextDark,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                windowInsets = TopAppBarDefaults.windowInsets
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.White, LightGrayBg)
                    )
                ),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.welcome_to),
                        color = CommentTextGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = stringResource(R.string.dashboard_title),
                        color = CommentTextDark,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            item {
                HomeCard(
                    title = stringResource(R.string.modern_scoring),
                    description = stringResource(R.string.modern_scoring_desc),
                    icon = Icons.Default.Scoreboard,
                    iconColor = GoldColor,
                    onClick = onNavigateToScoring
                )
            }
            
            item {
                HomeCard(
                    title = stringResource(R.string.social_comments),
                    description = stringResource(R.string.social_comments_desc),
                    icon = Icons.AutoMirrored.Filled.Comment,
                    iconColor = AccentTeal,
                    onClick = onNavigateToComments
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    CrickHerosTaskTheme(darkTheme = false) {
        HomeScreen(
            onNavigateToScoring = {},
            onNavigateToComments = {}
        )
    }
}

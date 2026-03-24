package com.cricket.crickherostask.presentation.features.scoring

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.cricket.crickherostask.R
import com.cricket.crickherostask.presentation.features.scoring.components.BatsmenStats
import com.cricket.crickherostask.presentation.features.scoring.components.BowlerAndRecentBalls
import com.cricket.crickherostask.presentation.features.scoring.components.QuickOptionsContent
import com.cricket.crickherostask.presentation.features.scoring.components.ScoreHeader
import com.cricket.crickherostask.presentation.features.scoring.components.ScoringKeypad
import com.cricket.crickherostask.ui.theme.CrickHerosTaskTheme
import com.cricket.crickherostask.ui.theme.DarkBackground
import com.cricket.crickherostask.ui.theme.LightText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScoringScreen(onBack: () -> Unit) {
    var showQuickOptions by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "BOI",
                        color = LightText,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = LightText
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_share_20),
                            contentDescription = "Share",
                            tint = LightText
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_setting_20),
                            contentDescription = "Settings",
                            tint = LightText
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground),
                windowInsets = WindowInsets.statusBars // TopAppBar draws into status bar area
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Top dark section: score header + batsmen + bowler
            ScoreHeader()
            BatsmenStats()
            BowlerAndRecentBalls()

            // Push keypad to bottom
            Spacer(modifier = Modifier.weight(1f))

            // Keypad sits at bottom, always white background
            ScoringKeypad(onQuickOptionsClick = { showQuickOptions = true })
        }

        if (showQuickOptions) {
            ModalBottomSheet(
                onDismissRequest = { showQuickOptions = false },
                sheetState = sheetState,
                containerColor = Color.Transparent,
                dragHandle = null,
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Drag handle
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(4.dp)
                                .background(
                                    color = Color.LightGray.copy(alpha = 0.7f),
                                    shape = RoundedCornerShape(50)
                                )
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    QuickOptionsContent()
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ScoringScreenPreview() {
    CrickHerosTaskTheme {
        ScoringScreen(onBack = {})
    }
}

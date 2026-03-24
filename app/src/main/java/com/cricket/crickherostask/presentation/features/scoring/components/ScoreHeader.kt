package com.cricket.crickherostask.presentation.features.scoring.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.ui.theme.CrickHerosTaskTheme
import com.cricket.crickherostask.ui.theme.DarkBackground
import com.cricket.crickherostask.ui.theme.LightText

@Composable
fun ScoreHeader() {
    // Outer box fills width, fixed height to match design
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp) // Adjusted height
            .background(DarkBackground) // Use DarkBackground to match TopAppBar
    ) {
        // Score content centered
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = "9/1",
                    color = LightText,
                    fontSize = 52.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "(0.5)",
                    color = LightText,
                    fontWeight = FontWeight.Normal,
                    fontSize = 22.sp,
                    modifier = Modifier.padding(bottom = 10.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "BOI require 14 runs to win",
                color = LightText,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScoreHeaderPreview() {
    CrickHerosTaskTheme {
        ScoreHeader()
    }
}

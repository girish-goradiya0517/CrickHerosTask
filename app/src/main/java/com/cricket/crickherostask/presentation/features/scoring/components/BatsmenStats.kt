package com.cricket.crickherostask.presentation.features.scoring.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsCricket
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.ui.theme.*

@Composable
fun BatsmenStats() {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DividerColor)
                .height(1.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkBackground) // Use DarkBackground to match TopAppBar
                .border(0.5.dp, DividerColor)
        ) {
            BatsmanItem(
                name = "Baiju Pulparambil",
                runs = "0(0)",
                isActive = true,
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(64.dp)
                    .background(DividerColor)
                    .align(Alignment.CenterVertically)
            )
            BatsmanItem(
                name = "Abhishek Desai",
                runs = "5(4)",
                isActive = false,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun BatsmanItem(name: String, runs: String, isActive: Boolean, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(DarkBackground) // Use DarkBackground here too
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon with circle background — gold filled for active, dim for inactive
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (isActive) GoldColor else DividerColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.SportsCricket,
                contentDescription = null,
                tint = if (isActive) DarkerBackground else GrayText,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column {
            Text(
                text = name,
                color = if (isActive) GoldColor else LightText,
                fontSize = 14.sp,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = runs,
                color = LightText,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
@Preview
fun BatsmenStatsPreview() {
    BatsmenStats()
}

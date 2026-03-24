package com.cricket.crickherostask.presentation.features.scoring.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.R
import com.cricket.crickherostask.ui.theme.CrickHerosTaskTheme
import com.cricket.crickherostask.ui.theme.GrayText

data class QuickOption(val iconRes: Int, val title: String)

@Composable
fun QuickOptionsContent() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        val options = listOf(
            QuickOption(R.drawable.ic_dropped_catch, "Dropped Catch"),
            QuickOption(R.drawable.ic_runs_missed_saved, "Runs Saved/\nMissed"),
            QuickOption(R.drawable.ic_change_wicket_keeper, "Change Keeper"),
            QuickOption(R.drawable.ic_set_intervals, "Match Breaks"),
            QuickOption(R.drawable.ic_full_scorecard, "Full Scorecard"),
            QuickOption(R.drawable.ic_setting_gray_20, "Match Settings"),
            QuickOption(R.drawable.ic_change_scorer_menu, "Change Scorer"),
            QuickOption(R.drawable.ic_change_playing_squad, "Change Squad")
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(options) { option ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(4.dp)
                ) {
                    Image(
                        painter = painterResource(id = option.iconRes),
                        contentDescription = option.title,
                        modifier = Modifier.size(24.dp),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = option.title,
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center,
                        color = GrayText,
                        lineHeight = 12.sp
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun QuickOptionsContentPreview() {
    CrickHerosTaskTheme {
        QuickOptionsContent()
    }
}

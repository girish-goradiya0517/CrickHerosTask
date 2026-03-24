package com.cricket.crickherostask.presentation.features.scoring.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.ui.theme.BorderGray
import com.cricket.crickherostask.ui.theme.KeypadBg
import com.cricket.crickherostask.ui.theme.LabelGray
import com.cricket.crickherostask.ui.theme.NumberGray
import com.cricket.crickherostask.ui.theme.OutRed
import com.cricket.crickherostask.ui.theme.QuickOptionsBg
import com.cricket.crickherostask.ui.theme.UndoTeal


@Composable
fun ScoringKeypad(
    modifier: Modifier = Modifier,
    onQuickOptionsClick: () -> Unit = {},
    onKeyClick: (String) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(KeypadBg)
            .border(0.5.dp, BorderGray)
    ) {
        // --- ROW 1: [0, 1, 2, UNDO] ---
        Row(modifier = Modifier.weight(1f)) {
            KeypadButton("0", Modifier.weight(1f)) { onKeyClick("0") }
            KeypadButton("1", Modifier.weight(1f)) { onKeyClick("1") }
            KeypadButton("2", Modifier.weight(1f)) { onKeyClick("2") }
            KeypadButton("UNDO", Modifier.weight(1.05f), textColor = UndoTeal, isBold = true) { onKeyClick("UNDO") }
        }

        // --- ROW 2 & 3: [3, 4, 6] on Left vs [5,7 and OUT] on Right ---
        Row(modifier = Modifier.weight(2f)) {
            // Left part (3 columns)
            Column(modifier = Modifier.weight(3f)) {
                Row(modifier = Modifier.fillMaxSize()) {
                    KeypadButton("3", Modifier.weight(1f)) { onKeyClick("3") }
                    KeypadButton("4", Modifier.weight(1f), subText = "FOUR") { onKeyClick("4") }
                    KeypadButton("6", Modifier.weight(1f), subText = "SIX") { onKeyClick("6") }
                }
            }
            // Right part (1 column split into two rows)
            Column(modifier = Modifier.weight(1.05f)) {
                KeypadButton("5, 7", Modifier.fillMaxWidth().weight(1f), textColor = LabelGray) { onKeyClick("5,7") }
                KeypadButton("OUT", Modifier.fillMaxWidth().weight(1f), textColor = OutRed, isBold = true) { onKeyClick("OUT") }
            }
        }

        // --- ROW 4: [WD, NB, BYE, LB] ---
        Row(modifier = Modifier.weight(1f)) {
            KeypadButton("WD", Modifier.weight(1f), textColor = LabelGray) { onKeyClick("WD") }
            KeypadButton("NB", Modifier.weight(1f), textColor = LabelGray) { onKeyClick("NB") }
            KeypadButton("BYE", Modifier.weight(1f), textColor = LabelGray) { onKeyClick("BYE") }
            KeypadButton("LB", Modifier.weight(1.05f), textColor = LabelGray) { onKeyClick("LB") }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(QuickOptionsBg)
                .clickable { onQuickOptionsClick() }
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Quick options",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Normal
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun KeypadButton(
    text: String,
    modifier: Modifier = Modifier,
    subText: String? = null,
    textColor: Color = NumberGray,
    isBold: Boolean = false,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .border(0.4.dp, BorderGray)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = text,
                fontSize = if (isBold) 16.sp else 22.sp,
                fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
                color = textColor
            )
            if (subText != null) {
                Text(
                    text = subText,
                    fontSize = 11.sp,
                    color = LabelGray,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 300)
@Composable
fun PreviewScoringKeypad() {
    Box(Modifier.padding(16.dp)) {
        ScoringKeypad()
    }
}
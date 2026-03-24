package com.cricket.crickherostask.presentation.features.comments.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.ui.theme.*

@Composable
fun PaginationHeader(
    currentPage: Int,
    hasNext: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    if (currentPage > 1) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .clickable { onPrevious() }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "View Previous comments",
                color = AccentTeal,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaginationHeaderPreview() {
    CrickHerosTaskTheme {
        PaginationHeader(
            currentPage = 2,
            hasNext = true,
            onPrevious = {},
            onNext = {}
        )
    }
}

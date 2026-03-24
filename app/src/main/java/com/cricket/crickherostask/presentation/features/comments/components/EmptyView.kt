package com.cricket.crickherostask.presentation.features.comments.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.cricket.crickherostask.ui.theme.CrickHerosTaskTheme

@Composable
fun EmptyView() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "No comments found.", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyViewPreview() {
    CrickHerosTaskTheme {
        EmptyView()
    }
}

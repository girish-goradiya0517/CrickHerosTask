package com.cricket.crickherostask.presentation.features.comments.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cricket.crickherostask.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentInputBar(
    modifier: Modifier = Modifier,
    text: String,
    charCount: Int,
    maxLimit: Int,
    onTextChanged: (String) -> Unit,
    onSend: () -> Unit
) {
    Surface(
        modifier = modifier
            .navigationBarsPadding()
            .fillMaxWidth(),
        tonalElevation = 8.dp,
        shadowElevation = 8.dp,
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(Color.White),
                contentAlignment = Alignment.CenterEnd
            ) {
                TextField(
                    value = text,
                    onValueChange = {
                        if (it.length <= maxLimit) {
                            onTextChanged(it)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 50.dp),
                    placeholder = { 
                        Text(
                            "Add a comment...", 
                            style = TextStyle(color = CommentTextGray, fontSize = 16.sp) 
                        ) 
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    ),
                    maxLines = 4,
                    textStyle = TextStyle(fontSize = 16.sp, color = CommentTextDark)
                )
                
                Text(
                    text = "$charCount/$maxLimit",
                    modifier = Modifier.padding(end = 8.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (charCount >= maxLimit) RedColor else CommentTextLightGray,
                    fontStyle = FontStyle.Italic,
                    fontSize = 11.sp
                )
            }
            
            IconButton(
                onClick = onSend,
                enabled = text.isNotBlank(),
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(if (text.isNotBlank()) AccentTeal else SendButtonDisabled),
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = Color.White,
                    disabledContentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommentInputBarEmptyPreview() {
    CrickHerosTaskTheme {
        CommentInputBar(
            text = "",
            charCount = 0,
            maxLimit = 280,
            onTextChanged = {},
            onSend = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CommentInputBarWithTextPreview() {
    CrickHerosTaskTheme {
        CommentInputBar(
            text = "Great performance by the team today!",
            charCount = 37,
            maxLimit = 280,
            onTextChanged = {},
            onSend = {}
        )
    }
}

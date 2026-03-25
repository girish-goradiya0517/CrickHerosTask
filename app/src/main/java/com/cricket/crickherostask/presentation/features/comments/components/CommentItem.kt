package com.cricket.crickherostask.presentation.features.comments.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.cricket.crickherostask.R
import com.cricket.crickherostask.domain.model.Comment
import com.cricket.crickherostask.domain.model.CommentReactions
import com.cricket.crickherostask.ui.theme.*

@Composable
fun CommentItem(
    modifier: Modifier = Modifier,
    comment: Comment,
    onReactClick: (String) -> Unit = {},
    onReplyClick: (String) -> Unit = {},
    onMoreClick: (String) -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Avatar matching screenshot
        AsyncImage(
            model = comment.userAvatar,
            contentDescription = "User Avatar",
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Color.LightGray),
            contentScale = ContentScale.Crop,
            error = rememberVectorPainter(Icons.Default.AccountCircle)
        )

        Column(modifier = Modifier.weight(1f)) {
            // Chat Bubble Style Surface
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF3F3F2)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = comment.userName,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF333333)
                        )
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More",
                            tint = Color.Gray,
                            modifier = Modifier
                                .size(18.dp)
                                .clickable { onMoreClick(comment.id) }
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(2.dp))
                    
                    Text(
                        text = comment.commentText,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 18.sp,
                        color = Color(0xFF555555)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Actions Row: Time, React, Reply, and Reactions on far right
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Bottom Left Actions
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = comment.timestamp,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    Text(
                        text = "React",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF444444),
                        modifier = Modifier.clickable { onReactClick(comment.id) }
                    )
                    Text(
                        text = "Reply",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF444444),
                        modifier = Modifier.clickable { onReplyClick(comment.id) }
                    )
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Bottom Right Reactions matching screenshot
                if (comment.reactions.totalReactionCount > 0) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "${comment.reactions.totalReactionCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                        ReactionIcons(comment = comment)
                    }
                }
            }
        }
    }
}

@Composable
fun ReactionIcons(comment: Comment) {
    val activeReactions = mutableListOf<Int>()
    with(comment.reactions) {
        if (likeCount > 0) activeReactions.add(R.drawable.like_reaction_small)
        if (loveCount > 0) activeReactions.add(R.drawable.love_reaction_small)
        if (wellplayCount > 0) activeReactions.add(R.drawable.wellplayed_reaction_small)
        if (wowCount > 0) activeReactions.add(R.drawable.wow_reaction_small)
        if (respectCount > 0) activeReactions.add(R.drawable.respect_reaction_small)
        if (sadCount > 0) activeReactions.add(R.drawable.sad_reaction_small)
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy((-6).dp), // Overlapping icons
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Display up to 2 reaction icons as seen in the screenshot
        activeReactions.take(2).forEach { iconRes ->
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(16.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, Color.White, CircleShape)
                    .padding(1.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommentItemPreview() {
    CrickHerosTaskTheme {
        CommentItem(
            comment = Comment(
                id = "1",
                userName = "Virat Kohli",
                commentText = "Great performance by the team today!",
                timestamp = "10m",
                userAvatar = null,
                repliesCount = 5,
                reactions = CommentReactions(
                    likeCount = 1500,
                    loveCount = 500,
                    totalReactionCount = 2000
                )
            )
        )
    }
}

package com.cricket.crickherostask.presentation.features.comments

import android.app.Activity
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cricket.crickherostask.R
import com.cricket.crickherostask.domain.model.Comment
import com.cricket.crickherostask.domain.model.CommentReactions
import com.cricket.crickherostask.presentation.components.ErrorView
import com.cricket.crickherostask.presentation.features.comments.components.CommentInputBar
import com.cricket.crickherostask.presentation.features.comments.components.CommentItem
import com.cricket.crickherostask.presentation.features.comments.components.ShimmerCommentItem
import com.cricket.crickherostask.ui.theme.*

@Composable
fun CommentsScreen(
    onBack: () -> Unit,
    viewModel: CommentsViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false // Light icons for TopAppBarBlue
        }
    }

    CommentsScreenContent(
        state = state,
        onBack = onBack,
        onIntent = { viewModel.handleIntent(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsScreenContent(
    state: CommentsState,
    onBack: () -> Unit,
    onIntent: (CommentsIntent) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.comments_title), 
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack, 
                            contentDescription = stringResource(R.string.back),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = TopAppBarBlue
                ),
                windowInsets = TopAppBarDefaults.windowInsets
            )
        },
        bottomBar = {
            CommentInputBar(
                text = state.inputText,
                charCount = state.characterCount,
                maxLimit = state.maxCharLimit,
                onTextChanged = { onIntent(CommentsIntent.OnTextChanged(it)) },
                onSend = { /* Implement send logic */ }
            )
        },
        containerColor = CommentScreenBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // "View Previous comments" Header (Matches Screenshot)
            if (state.currentPage > 1) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .clickable { onIntent(CommentsIntent.LoadPreviousPage) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.view_previous_comments),
                        color = AccentTeal,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
                HorizontalDivider(thickness = 0.5.dp, color = CleanDivider)
            }

            when {
                state.isLoading && state.comments.isEmpty() -> {
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(8) {
                            ShimmerCommentItem()
                            HorizontalDivider(modifier = Modifier.padding(start = 70.dp), thickness = 0.5.dp)
                        }
                    }
                }
                state.error != null && state.comments.isEmpty() -> {
                    ErrorView(
                        message = state.error.asString(),
                        onRetry = { onIntent(CommentsIntent.LoadInitial) }
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .background(CommentScreenBg)
                    ) {
                        itemsIndexed(
                            items = state.comments,
                            key = { _, it -> it.id }
                        ) { _, comment ->
                            // Animation for the items
                            AnimatedVisibility(
                                visible = true,
                                enter = fadeIn(animationSpec = tween(400)) + 
                                        slideInVertically(initialOffsetY = { 50 }, animationSpec = tween(400)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    CommentItem(
                                        comment = comment,
                                        onReactClick = { /* logic */ },
                                        onReplyClick = { /* logic */ },
                                        onMoreClick = { /* logic */ }
                                    )
                                    // Divider between comments matching the clean style
                                    HorizontalDivider(
                                        modifier = Modifier.padding(start = 70.dp),
                                        thickness = 0.5.dp,
                                        color = CleanDivider
                                    )
                                }
                            }
                        }

                        // Bottom "Load More" logic
                        if (state.hasNext) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onIntent(CommentsIntent.LoadNextPage) }
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (state.isLoading) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(24.dp),
                                            strokeWidth = 2.dp,
                                            color = AccentTeal
                                        )
                                    } else {
                                        Text(
                                            text = stringResource(R.string.load_more_comments),
                                            color = AccentTeal,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommentsScreenContentPreview() {
    val sampleComments = listOf(
        Comment(
            id = "1",
            userName = "Virat Kohli",
            commentText = "Great performance by the team today!",
            timestamp = "10m",
            userAvatar = null,
            repliesCount = 5,
            reactions = CommentReactions(likeCount = 1500, loveCount = 500, totalReactionCount = 2000)
        ),
        Comment(
            id = "2",
            userName = "Rohit Sharma",
            commentText = "Indeed a clinical finish. @Virat let's focus on the next game.",
            timestamp = "5m",
            userAvatar = null,
            repliesCount = 2,
            reactions = CommentReactions(likeCount = 1200, wellplayCount = 300, totalReactionCount = 1500)
        )
    )

    CrickHerosTaskTheme {
        CommentsScreenContent(
            state = CommentsState(
                comments = sampleComments,
                hasNext = true,
                currentPage = 2
            ),
            onBack = {},
            onIntent = {}
        )
    }
}

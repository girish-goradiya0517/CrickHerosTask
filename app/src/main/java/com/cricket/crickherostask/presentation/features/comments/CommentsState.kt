package com.cricket.crickherostask.presentation.features.comments

import com.cricket.crickherostask.core.common.UiText
import com.cricket.crickherostask.domain.model.Comment

data class CommentsState(
    val isLoading: Boolean = false,
    val comments: List<Comment> = emptyList(),
    val currentPage: Int = 1,
    val hasNext: Boolean = false,
    val nextPageUrl: String? = null,
    val error: UiText? = null,
    val inputText: String = "",
    val characterCount: Int = 0
) {
    val maxCharLimit: Int = 280
}

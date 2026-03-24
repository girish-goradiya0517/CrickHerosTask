package com.cricket.crickherostask.domain.model

data class CommentResponse(
    val comments: List<Comment>,
    val nextPage: String?,
    val currentPage: Int,
    val hasNext: Boolean
)

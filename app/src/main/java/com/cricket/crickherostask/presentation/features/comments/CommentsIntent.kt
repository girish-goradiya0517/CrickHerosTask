package com.cricket.crickherostask.presentation.features.comments

sealed class CommentsIntent {
    data object LoadInitial : CommentsIntent()
    data object LoadNextPage : CommentsIntent()
    data object LoadPreviousPage : CommentsIntent()
    data class OnTextChanged(val text: String) : CommentsIntent()
    data object ClearError : CommentsIntent()
}

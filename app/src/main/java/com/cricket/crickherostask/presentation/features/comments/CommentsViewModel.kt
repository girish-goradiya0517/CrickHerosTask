package com.cricket.crickherostask.presentation.features.comments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cricket.crickherostask.core.common.AppError
import com.cricket.crickherostask.core.network.RetrofitInstance
import com.cricket.crickherostask.data.repository.CommentRepositoryImpl
import com.cricket.crickherostask.domain.usecase.comment.GetCommentsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CommentsViewModel(
    private val getCommentsUseCase: GetCommentsUseCase = GetCommentsUseCase(CommentRepositoryImpl(RetrofitInstance.api))
) : ViewModel() {

    private val _state = MutableStateFlow(CommentsState())
    val state: StateFlow<CommentsState> = _state.asStateFlow()

    init {
        handleIntent(CommentsIntent.LoadInitial)
    }

    fun handleIntent(intent: CommentsIntent) {
        when (intent) {
            is CommentsIntent.LoadInitial -> loadComments(1)
            is CommentsIntent.LoadNextPage -> {
                if (_state.value.hasNext) {
                    loadComments(_state.value.currentPage + 1)
                }
            }
            is CommentsIntent.LoadPreviousPage -> {
                if (_state.value.currentPage > 1) {
//                    loadComments(_state.value.currentPage - 1)
                    // because current page data merged with previous page data so we dont need load
                }
            }
            is CommentsIntent.OnTextChanged -> {
                if (intent.text.length <= _state.value.maxCharLimit) {
                    _state.update { it.copy(inputText = intent.text, characterCount = intent.text.length) }
                }
            }
            is CommentsIntent.ClearError -> {
                _state.update { it.copy(error = null) }
            }
        }
    }

    private fun loadComments(page: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            getCommentsUseCase(page).collect { result ->
                result.onSuccess { response ->
                    val currentComments = _state.value.comments
                    _state.update {
                        it.copy(
                            isLoading = false,
                            comments = currentComments + response.comments,
                            currentPage = response.currentPage,
                            hasNext = response.hasNext,
                            nextPageUrl = response.nextPage,
                            error = null
                        )
                    }
                }.onFailure { throwable ->
                    val uiText = if (throwable is AppError) {
                        throwable.toUiText()
                    } else {
                        AppError.UnknownError(throwable.message).toUiText()
                    }
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = uiText
                        )
                    }
                }
            }
        }
    }
}

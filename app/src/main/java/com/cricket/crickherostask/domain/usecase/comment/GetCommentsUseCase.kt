package com.cricket.crickherostask.domain.usecase.comment

import com.cricket.crickherostask.domain.model.CommentResponse
import com.cricket.crickherostask.domain.repository.CommentRepository
import kotlinx.coroutines.flow.Flow

class GetCommentsUseCase(
    private val repository: CommentRepository
) {
    operator fun invoke(page: Int): Flow<Result<CommentResponse>> {
        return repository.getComments(page)
    }
}
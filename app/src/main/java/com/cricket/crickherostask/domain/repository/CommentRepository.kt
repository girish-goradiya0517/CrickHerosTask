package com.cricket.crickherostask.domain.repository

import com.cricket.crickherostask.domain.model.CommentResponse
import kotlinx.coroutines.flow.Flow

interface CommentRepository {
    fun getComments(page: Int, url: String? = null): Flow<Result<CommentResponse>>
}

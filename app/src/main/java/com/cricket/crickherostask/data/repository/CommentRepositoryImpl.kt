package com.cricket.crickherostask.data.repository

import com.cricket.crickherostask.core.network.ApiHandler
import com.cricket.crickherostask.data.mapper.toDomain
import com.cricket.crickherostask.data.remote.api.CommentApi
import com.cricket.crickherostask.domain.model.CommentResponse
import com.cricket.crickherostask.domain.repository.CommentRepository
import kotlinx.coroutines.flow.Flow

class CommentRepositoryImpl(
    private val api: CommentApi
) : CommentRepository {

    override fun getComments(
        page: Int,
        url: String?
    ): Flow<Result<CommentResponse>> {
        return ApiHandler.safeApiCall(
            apiCall = {
                api.getComments(page)
            },
            mapper = { dto ->
                dto.toDomain(page)
            }
        )
    }
}

package com.cricket.crickherostask.data.remote.api

import com.cricket.crickherostask.data.remote.dto.CommentResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface CommentApi {
    @GET(ApiEndPoints.GET_COMMENTS)
    suspend fun getComments(
        @Query("pageno") pageNo: Int
    ): Response<CommentResponseDto>



    // Add more API endpoints here
    object ApiEndPoints {
        const val GET_COMMENTS = "get-feed-comment-reply"
    }
}

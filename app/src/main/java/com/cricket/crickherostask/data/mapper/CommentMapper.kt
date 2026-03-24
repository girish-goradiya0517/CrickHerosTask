package com.cricket.crickherostask.data.mapper

import com.cricket.crickherostask.data.remote.dto.CommentDto
import com.cricket.crickherostask.data.remote.dto.CommentResponseDto
import com.cricket.crickherostask.domain.model.Comment
import com.cricket.crickherostask.domain.model.CommentReactions
import com.cricket.crickherostask.domain.model.CommentResponse

fun CommentResponseDto.toDomain(requestedPage: Int): CommentResponse {
    val comments = data?.map { it.toDomain() } ?: emptyList()
    val nextPageValue = page?.next
    return CommentResponse(
        comments = comments,
        nextPage = nextPageValue,
        currentPage = requestedPage,
        hasNext = !nextPageValue.isNullOrEmpty()
    )
}

fun CommentDto.toDomain(): Comment {
    var text = comment ?: ""
    tagUser?.forEach { tag ->
        val playerId = tag.playerId
        val userName = tag.name
        if (!playerId.isNullOrEmpty() && !userName.isNullOrEmpty()) {
            text = text.replace("@$playerId", "@$userName")
        }
    }
    return Comment(
        id = id ?: "",
        userName = name ?: "Unknown",
        commentText = text,
        timestamp = timeAgo ?: "",
        userAvatar = profilePhoto,
        repliesCount = totalReply ?: 0,
        reactions = CommentReactions(
            likeCount = totalLike ?: 0,
            loveCount = totalLove ?: 0,
            wowCount = totalWow ?: 0,
            respectCount = totalRespect ?: 0,
            wellplayCount = totalWellplay ?: 0,
            sadCount = totalSad ?: 0,
            totalReactionCount = totalReaction ?: 0,
            isLiked = isLiked == 1,
            isLoved = isLoved == 1,
            isWow = isWow == 1,
            isRespected = isRespected == 1,
            isWellPlayed = isWellplayed == 1,
            isSad = isSad == 1
        )
    )
}

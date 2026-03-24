package com.cricket.crickherostask.domain.model

data class Comment(
    val id: String,
    val userName: String,
    val commentText: String,
    val timestamp: String,
    val userAvatar: String?,
    val repliesCount: Int = 0,
    val reactions: CommentReactions = CommentReactions()
)

data class CommentReactions(
    val likeCount: Int = 0,
    val loveCount: Int = 0,
    val wowCount: Int = 0,
    val respectCount: Int = 0,
    val wellplayCount: Int = 0,
    val sadCount: Int = 0,
    val totalReactionCount: Int = 0,
    val isLiked: Boolean = false,
    val isLoved: Boolean = false,
    val isWow: Boolean = false,
    val isRespected: Boolean = false,
    val isWellPlayed: Boolean = false,
    val isSad: Boolean = false
)

data class TaggedUser(
    val userId: String,
    val userName: String
)

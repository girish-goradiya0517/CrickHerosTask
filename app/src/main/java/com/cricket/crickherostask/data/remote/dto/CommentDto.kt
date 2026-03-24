package com.cricket.crickherostask.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CommentResponseDto(
    @SerializedName("data") val data: List<CommentDto>?,
    @SerializedName("status") val status: Boolean?,
    @SerializedName("page") val page: PageDto?
)

data class PageDto(
    @SerializedName("next") val next: String?
)

data class CommentDto(
    @SerializedName("_id") val id: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("comment") val comment: String?,
    @SerializedName("time_ago") val timeAgo: String?,
    @SerializedName("profile_photo") val profilePhoto: String?,
    @SerializedName("total_reply") val totalReply: Int?,
    @SerializedName("tag_user") val tagUser: List<TagDto>?,
    
    // Reactions
    @SerializedName("total_like") val totalLike: Int?,
    @SerializedName("total_love") val totalLove: Int?,
    @SerializedName("total_wow") val totalWow: Int?,
    @SerializedName("total_respect") val totalRespect: Int?,
    @SerializedName("total_wellplay") val totalWellplay: Int?,
    @SerializedName("total_sad") val totalSad: Int?,
    @SerializedName("total_reaction") val totalReaction: Int?,
    
    @SerializedName("is_liked") val isLiked: Int?,
    @SerializedName("is_loved") val isLoved: Int?,
    @SerializedName("is_wow") val isWow: Int?,
    @SerializedName("is_respected") val isRespected: Int?,
    @SerializedName("is_wellplayed") val isWellplayed: Int?,
    @SerializedName("is_sad") val isSad: Int?
)

data class TagDto(
    @SerializedName("player_id") val playerId: String?,
    @SerializedName("name") val name: String?
)

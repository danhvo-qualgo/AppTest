package com.vn.text.feed.impl.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDetailDto(
    val login: String,
    val name: String? = null,
    @SerialName("avatar_url") val avatarUrl: String,
    @SerialName("html_url") val htmlUrl: String,
    val location: String? = null,
    val blog: String? = null,
    val followers: Int,
    val following: Int,
)

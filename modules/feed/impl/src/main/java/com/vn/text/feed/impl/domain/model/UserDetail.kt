package com.vn.text.feed.impl.domain.model

data class UserDetail(
    val login: String,
    val name: String?,
    val avatarUrl: String,
    val htmlUrl: String,
    val location: String?,
    val blog: String?,
    val followers: Int,
    val following: Int,
)

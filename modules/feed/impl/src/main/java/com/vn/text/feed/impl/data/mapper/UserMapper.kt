package com.vn.text.feed.impl.data.mapper

import com.vn.text.feed.impl.data.local.entity.UserEntity
import com.vn.text.feed.impl.data.remote.dto.UserDetailDto
import com.vn.text.feed.impl.data.remote.dto.UserDto
import com.vn.text.feed.impl.domain.model.User
import com.vn.text.feed.impl.domain.model.UserDetail

internal fun UserDto.toDomain() = User(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
)

internal fun UserDto.toEntity() = UserEntity(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
)

internal fun UserEntity.toDomain() = User(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
)

internal fun UserDetailDto.toDomain() = UserDetail(
    login = login,
    name = name,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    location = location,
    blog = blog,
    followers = followers,
    following = following,
)

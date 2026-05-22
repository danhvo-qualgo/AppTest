package com.vn.text.feed.impl.domain.repository

import com.vn.network.result.ApiResult
import com.vn.text.feed.impl.domain.model.User
import com.vn.text.feed.impl.domain.model.UserDetail
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun observeUsers(): Flow<List<User>>
    suspend fun fetchUsers(since: Int, perPage: Int = 20): ApiResult<Unit>
    suspend fun getUserDetail(login: String): ApiResult<UserDetail>
}

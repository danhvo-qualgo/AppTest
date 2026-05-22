package com.vn.text.feed.impl.data.repository

import com.vn.network.repository.BaseNetworkRepository
import com.vn.network.result.ApiResult
import com.vn.text.feed.impl.data.local.dao.UserDao
import com.vn.text.feed.impl.data.mapper.toDomain
import com.vn.text.feed.impl.data.mapper.toEntity
import com.vn.text.feed.impl.data.remote.service.GitHubApiService
import com.vn.text.feed.impl.domain.model.User
import com.vn.text.feed.impl.domain.model.UserDetail
import com.vn.text.feed.impl.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: GitHubApiService,
    private val userDao: UserDao,
) : BaseNetworkRepository(), UserRepository {

    override fun observeUsers(): Flow<List<User>> =
        userDao.observeUsers().map { entities -> entities.map { it.toDomain() } }

    override suspend fun fetchUsers(since: Int, perPage: Int): ApiResult<Unit> =
        safeApiCall {
            val dtos = apiService.getUsers(since = since, perPage = perPage)
            userDao.upsertAll(dtos.map { it.toEntity() })
        }

    override suspend fun getUserDetail(login: String): ApiResult<UserDetail> =
        safeApiCall { apiService.getUserDetail(login).toDomain() }
}

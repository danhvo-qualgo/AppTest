package com.vn.text.feed.impl.data.remote.service

import com.vn.text.feed.impl.data.remote.dto.UserDetailDto
import com.vn.text.feed.impl.data.remote.dto.UserDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GitHubApiService {

    @GET("users")
    suspend fun getUsers(
        @Query("since") since: Int,
        @Query("per_page") perPage: Int = 20,
    ): List<UserDto>

    @GET("users/{login}")
    suspend fun getUserDetail(
        @Path("login") login: String,
    ): UserDetailDto
}

package com.vn.text.feed.impl.domain.usecase

import com.vn.network.result.ApiResult
import com.vn.text.feed.impl.domain.repository.UserRepository
import javax.inject.Inject

class FetchMoreUsersUseCase @Inject constructor(
    private val repository: UserRepository,
) {
    suspend operator fun invoke(since: Int): ApiResult<Unit> = repository.fetchUsers(since = since)
}

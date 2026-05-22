package com.vn.text.feed.impl.domain.usecase

import com.vn.network.result.ApiResult
import com.vn.text.feed.impl.domain.model.UserDetail
import com.vn.text.feed.impl.domain.repository.UserRepository
import javax.inject.Inject

class GetUserDetailUseCase @Inject constructor(
    private val repository: UserRepository,
) {
    suspend operator fun invoke(login: String): ApiResult<UserDetail> = repository.getUserDetail(login)
}

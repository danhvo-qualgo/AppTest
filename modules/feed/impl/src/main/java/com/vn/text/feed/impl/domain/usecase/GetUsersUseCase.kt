package com.vn.text.feed.impl.domain.usecase

import com.vn.text.feed.impl.domain.model.User
import com.vn.text.feed.impl.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository,
) {
    operator fun invoke(): Flow<List<User>> = repository.observeUsers()
}

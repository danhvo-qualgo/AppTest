package com.vn.text.feed.impl.presentation.list

import com.vn.text.feed.impl.domain.model.User

object UserListContract {

    data class State(
        val users: List<User> = emptyList(),
        val isLoading: Boolean = false,
        val isLoadingMore: Boolean = false,
        val error: String? = null,
        val hasReachedEnd: Boolean = false,
    )

    sealed class Intent {
        object LoadInitial : Intent()
        object LoadMore : Intent()
        object Retry : Intent()
        data class NavigateToDetail(val login: String) : Intent()
    }

    sealed class Effect {
        data class NavigateToDetail(val login: String) : Effect()
        data class ShowError(val message: String) : Effect()
    }
}

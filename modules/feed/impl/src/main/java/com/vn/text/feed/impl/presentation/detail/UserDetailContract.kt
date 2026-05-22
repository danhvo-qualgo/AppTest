package com.vn.text.feed.impl.presentation.detail

import com.vn.text.feed.impl.domain.model.UserDetail

object UserDetailContract {

    data class State(
        val userDetail: UserDetail? = null,
        val isLoading: Boolean = false,
        val error: String? = null,
    )

    sealed class Intent {
        data class LoadDetail(val login: String) : Intent()
        object NavigateBack : Intent()
    }

    sealed class Effect {
        object NavigateBack : Effect()
    }
}

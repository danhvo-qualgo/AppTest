package com.vn.text.feed.impl.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vn.network.result.ApiResult
import com.vn.network.result.errorMessage
import com.vn.text.feed.impl.domain.usecase.FetchMoreUsersUseCase
import com.vn.text.feed.impl.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val fetchMoreUsersUseCase: FetchMoreUsersUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(UserListContract.State())
    val state: StateFlow<UserListContract.State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<UserListContract.Effect>()
    val effect: SharedFlow<UserListContract.Effect> = _effect.asSharedFlow()

    init {
        observeUsers()
        handleIntent(UserListContract.Intent.LoadInitial)
    }

    fun handleIntent(intent: UserListContract.Intent) {
        when (intent) {
            is UserListContract.Intent.LoadInitial -> loadInitial()
            is UserListContract.Intent.LoadMore -> loadMore()
            is UserListContract.Intent.Retry -> loadInitial()
            is UserListContract.Intent.NavigateToDetail -> {
                viewModelScope.launch {
                    _effect.emit(UserListContract.Effect.NavigateToDetail(intent.login))
                }
            }
        }
    }

    private fun observeUsers() {
        viewModelScope.launch {
            getUsersUseCase().collect { users ->
                _state.update { it.copy(users = users) }
            }
        }
    }

    private fun loadInitial() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = fetchMoreUsersUseCase(since = 0)) {
                is ApiResult.Success -> _state.update { it.copy(isLoading = false) }
                is ApiResult.Error -> {
                    val msg = result.errorMessage
                    _state.update { it.copy(isLoading = false, error = msg) }
                    _effect.emit(UserListContract.Effect.ShowError(msg))
                }
            }
        }
    }

    private fun loadMore() {
        val current = _state.value
        if (current.isLoadingMore || current.hasReachedEnd) return

        viewModelScope.launch {
            _state.update { it.copy(isLoadingMore = true) }
            val since = current.users.lastOrNull()?.id ?: 0
            when (val result = fetchMoreUsersUseCase(since = since)) {
                is ApiResult.Success -> _state.update { it.copy(isLoadingMore = false) }
                is ApiResult.Error -> {
                    _state.update { it.copy(isLoadingMore = false, error = result.errorMessage) }
                }
            }
        }
    }
}

package com.vn.text.feed.impl.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vn.network.result.ApiResult
import com.vn.network.result.errorMessage
import com.vn.text.feed.impl.domain.usecase.GetUserDetailUseCase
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
class UserDetailViewModel @Inject constructor(
    private val getUserDetailUseCase: GetUserDetailUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(UserDetailContract.State())
    val state: StateFlow<UserDetailContract.State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<UserDetailContract.Effect>()
    val effect: SharedFlow<UserDetailContract.Effect> = _effect.asSharedFlow()

    fun handleIntent(intent: UserDetailContract.Intent) {
        when (intent) {
            is UserDetailContract.Intent.LoadDetail -> loadDetail(intent.login)
            is UserDetailContract.Intent.NavigateBack -> {
                viewModelScope.launch {
                    _effect.emit(UserDetailContract.Effect.NavigateBack)
                }
            }
        }
    }

    private fun loadDetail(login: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = getUserDetailUseCase(login)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(isLoading = false, userDetail = result.data) }
                }
                is ApiResult.Error -> {
                    _state.update { it.copy(isLoading = false, error = result.errorMessage) }
                }
            }
        }
    }
}

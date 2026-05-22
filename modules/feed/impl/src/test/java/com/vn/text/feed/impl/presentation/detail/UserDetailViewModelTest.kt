package com.vn.text.feed.impl.presentation.detail

import app.cash.turbine.test
import com.vn.network.result.ApiResult
import com.vn.text.feed.impl.domain.model.UserDetail
import com.vn.text.feed.impl.domain.usecase.GetUserDetailUseCase
import com.vn.text.feed.impl.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getUserDetailUseCase: GetUserDetailUseCase = mockk()
    private lateinit var viewModel: UserDetailViewModel

    private val fakeUserDetail = UserDetail(
        login = "octocat",
        name = "The Octocat",
        avatarUrl = "https://avatars.example.com/1",
        htmlUrl = "https://github.com/octocat",
        location = "San Francisco",
        blog = "https://github.blog",
        followers = 100,
        following = 10,
    )

    @Before
    fun setup() {
        viewModel = UserDetailViewModel(getUserDetailUseCase)
    }

    @Test
    fun `initial state is empty with no loading`() = runTest {
        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNull(state.error)
            assertNull(state.userDetail)
        }
    }

    @Test
    fun `LoadDetail - success sets userDetail and clears loading`() = runTest {
        coEvery { getUserDetailUseCase("octocat") } returns ApiResult.Success(fakeUserDetail)

        viewModel.handleIntent(UserDetailContract.Intent.LoadDetail("octocat"))

        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNull(state.error)
            assertEquals(fakeUserDetail, state.userDetail)
        }
    }

    @Test
    fun `LoadDetail - error sets error message and clears loading`() = runTest {
        coEvery { getUserDetailUseCase("unknown") } returns ApiResult.Error.NotFound(
            message = "User not found"
        )

        viewModel.handleIntent(UserDetailContract.Intent.LoadDetail("unknown"))

        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNotNull(state.error)
            assertEquals("User not found", state.error)
            assertNull(state.userDetail)
        }
    }

    @Test
    fun `LoadDetail - network error sets error with throwable message`() = runTest {
        coEvery { getUserDetailUseCase("octocat") } returns ApiResult.Error.NetworkException(
            RuntimeException("Connection refused")
        )

        viewModel.handleIntent(UserDetailContract.Intent.LoadDetail("octocat"))

        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertTrue(state.error!!.contains("Connection refused"))
        }
    }

    @Test
    fun `LoadDetail - clears previous error on reload`() = runTest {
        coEvery { getUserDetailUseCase("octocat") } returnsMany listOf(
            ApiResult.Error.NetworkException(RuntimeException("timeout")),
            ApiResult.Success(fakeUserDetail),
        )

        viewModel.handleIntent(UserDetailContract.Intent.LoadDetail("octocat"))
        viewModel.handleIntent(UserDetailContract.Intent.LoadDetail("octocat"))

        viewModel.state.test {
            val state = awaitItem()
            assertNull(state.error)
            assertEquals(fakeUserDetail, state.userDetail)
        }
    }

    @Test
    fun `NavigateBack - emits NavigateBack effect`() = runTest {
        viewModel.effect.test {
            viewModel.handleIntent(UserDetailContract.Intent.NavigateBack)
            val effect = awaitItem()
            assertTrue(effect is UserDetailContract.Effect.NavigateBack)
        }
    }
}

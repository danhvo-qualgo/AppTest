package com.vn.text.feed.impl.presentation.list

import app.cash.turbine.test
import com.vn.network.result.ApiResult
import com.vn.text.feed.impl.domain.model.User
import com.vn.text.feed.impl.domain.usecase.FetchMoreUsersUseCase
import com.vn.text.feed.impl.domain.usecase.GetUsersUseCase
import com.vn.text.feed.impl.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getUsersUseCase: GetUsersUseCase = mockk()
    private val fetchMoreUsersUseCase: FetchMoreUsersUseCase = mockk()

    private lateinit var viewModel: UserListViewModel

    private val fakeUsers = listOf(
        User(id = 1, login = "alice", avatarUrl = "", htmlUrl = "https://github.com/alice"),
        User(id = 2, login = "bob", avatarUrl = "", htmlUrl = "https://github.com/bob"),
    )

    @Before
    fun setup() {
        every { getUsersUseCase() } returns flowOf(emptyList())
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Success(Unit)
        viewModel = UserListViewModel(getUsersUseCase, fetchMoreUsersUseCase)
    }

    @Test
    fun `init - loadInitial success clears loading and error`() = runTest {
        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNull(state.error)
        }
    }

    @Test
    fun `init - observeUsers emits users to state`() = runTest {
        every { getUsersUseCase() } returns flowOf(fakeUsers)
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Success(Unit)
        val vm = UserListViewModel(getUsersUseCase, fetchMoreUsersUseCase)

        vm.state.test {
            val state = awaitItem()
            assertEquals(fakeUsers, state.users)
        }
    }

    @Test
    fun `loadInitial - API error sets error state`() = runTest {
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Error.NetworkException(
            RuntimeException("No internet")
        )
        val vm = UserListViewModel(getUsersUseCase, fetchMoreUsersUseCase)

        vm.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNotNull(state.error)
            assertTrue(state.error?.contains("No internet") == true)
        }
    }

    @Test
    fun `loadInitial - API error emits ShowError effect`() = runTest {
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Error.NetworkException(
            RuntimeException("No internet")
        )
        val vm = UserListViewModel(getUsersUseCase, fetchMoreUsersUseCase)

        vm.effect.test {
            vm.handleIntent(UserListContract.Intent.Retry)
            val effect = awaitItem()
            assertTrue(effect is UserListContract.Effect.ShowError)
        }
    }

    @Test
    fun `LoadMore - success clears isLoadingMore`() = runTest {
        every { getUsersUseCase() } returns flowOf(fakeUsers)
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Success(Unit)
        coEvery { fetchMoreUsersUseCase(since = 2) } returns ApiResult.Success(Unit)
        val vm = UserListViewModel(getUsersUseCase, fetchMoreUsersUseCase)

        vm.handleIntent(UserListContract.Intent.LoadMore)

        vm.state.test {
            val state = awaitItem()
            assertFalse(state.isLoadingMore)
        }
    }

    @Test
    fun `LoadMore - error sets error state`() = runTest {
        every { getUsersUseCase() } returns flowOf(fakeUsers)
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Success(Unit)
        coEvery { fetchMoreUsersUseCase(since = 2) } returns ApiResult.Error.HttpError(
            code = 500, message = "Server error"
        )
        val vm = UserListViewModel(getUsersUseCase, fetchMoreUsersUseCase)

        vm.handleIntent(UserListContract.Intent.LoadMore)

        vm.state.test {
            val state = awaitItem()
            assertFalse(state.isLoadingMore)
            assertNotNull(state.error)
        }
    }

    @Test
    fun `NavigateToDetail - emits NavigateToDetail effect`() = runTest {
        viewModel.effect.test {
            viewModel.handleIntent(UserListContract.Intent.NavigateToDetail("alice"))
            val effect = awaitItem()
            assertTrue(effect is UserListContract.Effect.NavigateToDetail)
            assertEquals("alice", effect.login)
        }
    }

    @Test
    fun `Retry - reloads initial data`() = runTest {
        coEvery { fetchMoreUsersUseCase(since = 0) } returns ApiResult.Success(Unit)

        viewModel.handleIntent(UserListContract.Intent.Retry)

        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNull(state.error)
        }
    }
}

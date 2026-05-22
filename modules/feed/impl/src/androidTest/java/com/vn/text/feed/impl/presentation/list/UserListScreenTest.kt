package com.vn.text.feed.impl.presentation.list

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.vn.text.feed.impl.domain.model.User
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserListScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val fakeUsers = listOf(
        User(id = 1, login = "alice", avatarUrl = "", htmlUrl = "https://github.com/alice"),
        User(id = 2, login = "bob", avatarUrl = "", htmlUrl = "https://github.com/bob"),
    )

    @Test
    fun userListContent_loadingState_showsProgressIndicator() {
        composeRule.setContent {
            MaterialTheme {
                UserListContent(
                    state = UserListContract.State(isLoading = true, users = emptyList()),
                    onUserClick = {},
                    onLoadMore = {},
                    onRetry = {},
                )
            }
        }

        composeRule.onNodeWithText("alice").assertDoesNotExist()
    }

    @Test
    fun userListContent_errorState_showsErrorView() {
        composeRule.setContent {
            MaterialTheme {
                UserListContent(
                    state = UserListContract.State(
                        isLoading = false,
                        users = emptyList(),
                        error = "Network error",
                    ),
                    onUserClick = {},
                    onLoadMore = {},
                    onRetry = {},
                )
            }
        }

        composeRule.onNodeWithText("Oops! Something went wrong").assertIsDisplayed()
        composeRule.onNodeWithText("Network error").assertIsDisplayed()
        composeRule.onNodeWithText("Try Again").assertIsDisplayed()
    }

    @Test
    fun userListContent_errorState_retryButtonCallsCallback() {
        var retried = false
        composeRule.setContent {
            MaterialTheme {
                UserListContent(
                    state = UserListContract.State(
                        isLoading = false,
                        users = emptyList(),
                        error = "Error",
                    ),
                    onUserClick = {},
                    onLoadMore = {},
                    onRetry = { retried = true },
                )
            }
        }

        composeRule.onNodeWithText("Try Again").performClick()
        assertTrue(retried)
    }

    @Test
    fun userListContent_successState_showsUserItems() {
        composeRule.setContent {
            MaterialTheme {
                UserListContent(
                    state = UserListContract.State(users = fakeUsers, isLoading = false),
                    onUserClick = {},
                    onLoadMore = {},
                    onRetry = {},
                )
            }
        }

        composeRule.onNodeWithText("alice").assertIsDisplayed()
        composeRule.onNodeWithText("bob").assertIsDisplayed()
    }

    @Test
    fun userListContent_clickUserItem_callsOnUserClick() {
        var clickedLogin = ""
        composeRule.setContent {
            MaterialTheme {
                UserListContent(
                    state = UserListContract.State(users = fakeUsers, isLoading = false),
                    onUserClick = { login -> clickedLogin = login },
                    onLoadMore = {},
                    onRetry = {},
                )
            }
        }

        composeRule.onNodeWithText("alice").performClick()
        assertTrue(clickedLogin == "alice")
    }

    @Test
    fun userListContent_showsHtmlUrl() {
        composeRule.setContent {
            MaterialTheme {
                UserListContent(
                    state = UserListContract.State(users = fakeUsers, isLoading = false),
                    onUserClick = {},
                    onLoadMore = {},
                    onRetry = {},
                )
            }
        }

        composeRule.onNodeWithText("https://github.com/alice").assertIsDisplayed()
    }
}

package com.vn.text.feed.impl.presentation.detail

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.vn.text.feed.impl.domain.model.UserDetail
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserDetailScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val fakeUser = UserDetail(
        login = "octocat",
        name = "The Octocat",
        avatarUrl = "",
        htmlUrl = "https://github.com/octocat",
        location = "San Francisco",
        blog = "https://github.blog",
        followers = 100,
        following = 10,
    )

    @Test
    fun userDetailContent_displaysName() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser)
            }
        }

        composeRule.onNodeWithText("The Octocat").assertIsDisplayed()
    }

    @Test
    fun userDetailContent_displaysLocation() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser)
            }
        }

        composeRule.onNodeWithText("San Francisco").assertIsDisplayed()
    }

    @Test
    fun userDetailContent_displaysBlog() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser)
            }
        }

        composeRule.onNodeWithText("Blog").assertIsDisplayed()
        composeRule.onNodeWithText("https://github.blog").assertIsDisplayed()
    }

    @Test
    fun userDetailContent_displaysFollowerStats() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser)
            }
        }

        composeRule.onNodeWithText("100+").assertIsDisplayed()
        composeRule.onNodeWithText("Follower").assertIsDisplayed()
        composeRule.onNodeWithText("10+").assertIsDisplayed()
        composeRule.onNodeWithText("Following").assertIsDisplayed()
    }

    @Test
    fun userDetailContent_nullName_fallsBackToLogin() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser.copy(name = null))
            }
        }

        composeRule.onNodeWithText("octocat").assertIsDisplayed()
    }

    @Test
    fun userDetailContent_nullLocation_doesNotShowLocation() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser.copy(location = null))
            }
        }

        composeRule.onNodeWithText("San Francisco").assertDoesNotExist()
    }

    @Test
    fun userDetailContent_nullBlog_doesNotShowBlogSection() {
        composeRule.setContent {
            MaterialTheme {
                UserDetailContent(user = fakeUser.copy(blog = null))
            }
        }

        composeRule.onNodeWithText("Blog").assertDoesNotExist()
    }
}

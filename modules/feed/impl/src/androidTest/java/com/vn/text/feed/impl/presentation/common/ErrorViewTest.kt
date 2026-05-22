package com.vn.text.feed.impl.presentation.common

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ErrorViewTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun errorView_displaysMessage() {
        composeRule.setContent {
            ErrorView(message = "Something went wrong")
        }

        composeRule.onNodeWithText("Something went wrong").assertIsDisplayed()
        composeRule.onNodeWithText("Oops! Something went wrong").assertIsDisplayed()
    }

    @Test
    fun errorView_withoutRetry_doesNotShowRetryButton() {
        composeRule.setContent {
            ErrorView(message = "Error", onRetry = null)
        }

        composeRule.onNodeWithText("Try Again").assertDoesNotExist()
    }

    @Test
    fun errorView_withRetry_showsRetryButton() {
        composeRule.setContent {
            ErrorView(message = "Error", onRetry = {})
        }

        composeRule.onNodeWithText("Try Again").assertIsDisplayed()
    }

    @Test
    fun errorView_retryButton_callsCallback() {
        var retried = false
        composeRule.setContent {
            ErrorView(message = "Error", onRetry = { retried = true })
        }

        composeRule.onNodeWithText("Try Again").performClick()
        assertTrue(retried)
    }
}

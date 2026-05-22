package com.vn.text.feed.impl.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface FeedRoute : NavKey

@Serializable
data object UserListRoute : FeedRoute

@Serializable
data class UserDetailRoute(val login: String) : FeedRoute

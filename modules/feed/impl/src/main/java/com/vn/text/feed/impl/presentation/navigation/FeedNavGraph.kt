package com.vn.text.feed.impl.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.vn.text.feed.impl.presentation.detail.UserDetailScreen
import com.vn.text.feed.impl.presentation.list.UserListScreen

@Composable
fun FeedNavGraph() {
    val backStack = rememberNavBackStack(UserListRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<UserListRoute> {
                UserListScreen(
                    onNavigateToDetail = { login ->
                        backStack.add(UserDetailRoute(login))
                    },
                )
            }
            entry<UserDetailRoute> { route ->
                UserDetailScreen(
                    login = route.login,
                    onNavigateBack = { backStack.removeLastOrNull() },
                )
            }
        },
    )
}

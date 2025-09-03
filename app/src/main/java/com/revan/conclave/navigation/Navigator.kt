package com.revan.conclave.navigation

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.navigation.NavHostController
import com.revan.conclave.util.safePopBackStack
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Singleton

@Singleton
class Navigator {

    private var navigation: Channel<NavigationCommand> = Channel()

    suspend fun sendNavigation(navigationCommand: NavigationCommand) {
        navigation.send(navigationCommand)
    }

    suspend fun handleNavigation(navController: NavHostController, lifecycle: Lifecycle) {
        navigation
            .receiveAsFlow()
            .flowWithLifecycle(lifecycle)
            .collectLatest {
                when (it) {
                    is NavigationCommand.OnNavigate -> {
                        navController.navigate(it.route)
                    }

                    NavigationCommand.ToBack -> {
                        navController.safePopBackStack()
                    }
                }
            }
    }
}
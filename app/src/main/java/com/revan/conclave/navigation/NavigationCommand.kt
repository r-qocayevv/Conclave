package com.revan.conclave.navigation

sealed interface NavigationCommand {

    data object ToBack : NavigationCommand

    data class OnNavigate (val route : ScreenRoutes) : NavigationCommand

}
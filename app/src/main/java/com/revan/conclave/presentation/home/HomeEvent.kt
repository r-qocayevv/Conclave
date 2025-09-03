package com.revan.conclave.presentation.home

import com.revan.conclave.navigation.ScreenRoutes

sealed interface HomeEvent {

    data class OnSearchStringChange (val newValue : String) : HomeEvent

    data class OnNavigate (val route : ScreenRoutes) : HomeEvent
}
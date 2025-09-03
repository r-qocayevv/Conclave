package com.revan.conclave.navigation

import com.revan.conclave.data.dto.ReceivedMessageListDTO
import com.revan.conclave.data.dto.UserDTO
import kotlinx.serialization.Serializable

@Serializable
sealed class ScreenRoutes {

    @Serializable
    data object HomeScreen : ScreenRoutes()

    @Serializable
    data class ChatScreen(
        val user: UserDTO,
        val senderID: String,
        val messages: ReceivedMessageListDTO
    ) : ScreenRoutes()

}
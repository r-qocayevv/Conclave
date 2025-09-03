package com.revan.conclave.presentation.chat

import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.domain.model.Message

data class ChatState(
    val messageText: String = "",
    val user: UserDTO = UserDTO("", "", ""),
    val messages : List<Message> = emptyList()
)

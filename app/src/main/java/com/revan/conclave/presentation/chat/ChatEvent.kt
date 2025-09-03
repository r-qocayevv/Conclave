package com.revan.conclave.presentation.chat

import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.domain.model.SendMessageModel

sealed interface ChatEvent {

    data class OnMessageTextChange (val newMessage : String) : ChatEvent

    data object ToBack : ChatEvent

    data class SendMessage (val messageText : String,val senderID : String,val receiverID : String)  : ChatEvent

    data class UpdateUserState (val userDTO: UserDTO) : ChatEvent

}
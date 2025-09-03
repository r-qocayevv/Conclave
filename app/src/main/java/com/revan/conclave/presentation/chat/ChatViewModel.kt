package com.revan.conclave.presentation.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revan.conclave.data.SocketHandler
import com.revan.conclave.data.dto.ReceivedMessageListDTO
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.data.dto.toMessage
import com.revan.conclave.domain.model.Message
import com.revan.conclave.domain.model.SendMessageModel
import com.revan.conclave.navigation.NavigationCommand
import com.revan.conclave.navigation.Navigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val navigator: Navigator,
    private val socketHandler: SocketHandler
) : ViewModel() {

    private var _state: MutableStateFlow<ChatState> = MutableStateFlow(ChatState())
    val state = _state.asStateFlow()


    fun onEvent(event: ChatEvent) {
        when (event) {
            is ChatEvent.OnMessageTextChange -> {
                updateMessageText(event.newMessage)
            }

            ChatEvent.ToBack -> {
                sendNavigation()
            }

            is ChatEvent.SendMessage -> {
                val messageToSend = SendMessageModel(
                    senderId = event.senderID,
                    receiverId = event.receiverID,
                    message = event.messageText
                )
                sendMessage(messageToSend)
            }

            is ChatEvent.UpdateUserState -> {
                updateUserState(event.userDTO)
            }
        }
    }

    fun addReceivedMessage (receivedMessageList : ReceivedMessageListDTO) {
        _state.update {
            it.copy(
                messages = it.messages + receivedMessageList.receivedMessages.map { receiveMessageDTO ->
                    receiveMessageDTO.toMessage()
                }
            )
        }
    }

    fun receiveMessage (receiverID : String) {
        viewModelScope.launch {
            socketHandler.receivedMessage.filter { it.senderId == receiverID }.collectLatest { receivedMessage ->
                _state.update {
                    it.copy(
                        messages = it.messages + receivedMessage.toMessage()
                    )
                }
            }
        }
    }

    private fun updateUserState(user: UserDTO) {
        _state.update {
            it.copy(
                user = user
            )
        }
    }


    private fun sendMessage(messageToSend: SendMessageModel) {

        if (messageToSend.message.trim().isNotEmpty()) {
            socketHandler.sendMessage(message = messageToSend)
            _state.update {
                it.copy(
                    messageText = "",
                    messages = it.messages + Message(message = messageToSend.message.trim(), senderId = messageToSend.senderId)
                )
            }
        }
    }

    fun enterChat(senderID: String) {
        socketHandler.enterChat(senderID = senderID)
    }


    private fun sendNavigation() {
        viewModelScope.launch {
            navigator.sendNavigation(NavigationCommand.ToBack)
        }
    }

    private fun updateMessageText(newMessage: String) {
        _state.update {
            it.copy(messageText = newMessage)
        }
    }
}
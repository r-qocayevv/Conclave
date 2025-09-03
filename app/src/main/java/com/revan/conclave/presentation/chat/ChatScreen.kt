package com.revan.conclave.presentation.chat

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.presentation.chat.components.ChatContent
import com.revan.conclave.presentation.chat.components.ChatFooter
import com.revan.conclave.presentation.chat.components.ChatHeader

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    senderID : String,
    uiState : ChatState,
    onEvent: (ChatEvent) -> Unit
) {

    val user = uiState.user

    Scaffold (
        modifier = modifier,
        containerColor = Color.Black,
        topBar = {
            ChatHeader(onEvent = onEvent, user = user)
        },
        bottomBar = {
            ChatFooter(
                uiState = uiState,
                onEvent = onEvent,
                senderID = senderID,
                modifier = Modifier.navigationBarsPadding().imePadding()
            )
        }
    ) { it
        ChatContent(modifier = Modifier.padding(it), uiState = uiState, senderID = senderID)
    }
}

@Preview
@Composable
private fun ChatScreenPrev() {
    ChatScreen(uiState = ChatState(), onEvent = {}, senderID = "")
}
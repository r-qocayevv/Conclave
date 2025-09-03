package com.revan.conclave.presentation.chat.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.revan.conclave.presentation.chat.ChatState

@Composable
fun ChatContent(
    modifier: Modifier = Modifier,
    senderID: String,
    uiState: ChatState
) {
    val chatListState = rememberLazyListState()
    val user = uiState.user

    LaunchedEffect(uiState.messages.size) {
        chatListState.animateScrollToItem(chatListState.layoutInfo.totalItemsCount)
    }

    LazyColumn(
        modifier = modifier,
        state = chatListState
    ) {
        itemsIndexed(items = uiState.messages) { index, message ->
            MessageItem(
                user = user,
                senderID = senderID,
                message = message,
                nextMessageSenderID = if ((uiState.messages.size-1) > index) uiState.messages[index+1].senderId else "",
                previousMessageSenderID = if (index > 0) uiState.messages[index - 1].senderId else "",
                )
        }
    }
}

@Preview
@Composable
private fun ChatContentPrev() {
    ChatContent(uiState = ChatState(), senderID = "")
}
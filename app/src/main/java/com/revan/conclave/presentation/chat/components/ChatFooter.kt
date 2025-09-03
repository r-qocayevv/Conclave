package com.revan.conclave.presentation.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.revan.conclave.R
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.presentation.chat.ChatEvent
import com.revan.conclave.presentation.chat.ChatState
import com.revan.conclave.util.clickWithoutRipple

@Composable
fun ChatFooter(
    modifier: Modifier = Modifier,
    senderID : String,
    uiState : ChatState,
    onEvent : (ChatEvent) -> Unit
    ) {

    Row(
        modifier = modifier.background(Color(0xFF111111).copy(alpha = 0.6f)),
        verticalAlignment = Alignment.CenterVertically,
    ){
        TextField(
            value = uiState.messageText,
            onValueChange = {newMessage ->
                onEvent(ChatEvent.OnMessageTextChange(newMessage = newMessage))
            },
            maxLines = 3,
            modifier = Modifier.weight(1f).padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 11.dp).clip(
                shape = RoundedCornerShape(18.dp)),
            placeholder = {
                Text(
                    text = "Message",
                    modifier = Modifier.padding(start = 10.dp),
                    fontSize = 17.sp,
                    color = Color(0xFF999999)
                )
            },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Send
            ),
            keyboardActions = KeyboardActions(
                onSend = {
                    onEvent(ChatEvent.SendMessage(messageText = uiState.messageText,senderID = senderID,receiverID = uiState.user.id))
                }
            ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(alpha = 0.2f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.2f),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Color(0xFF19A3FE)
            ),
        )
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_send),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.padding(end = 16.dp).clickWithoutRipple{
                onEvent(ChatEvent.SendMessage(messageText = uiState.messageText,senderID = senderID,receiverID = uiState.user.id))
            }
        )
    }
}

@Preview
@Composable
private fun ChatFooterPrev() {
    ChatFooter(onEvent = {}, uiState = ChatState(), senderID = "")
}
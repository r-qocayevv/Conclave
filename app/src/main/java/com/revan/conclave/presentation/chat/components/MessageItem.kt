package com.revan.conclave.presentation.chat.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.revan.conclave.R
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.domain.model.Message

@Composable
fun MessageItem(
    modifier: Modifier = Modifier,
    senderID: String,
    nextMessageSenderID: String,
    previousMessageSenderID: String,
    message: Message,
    user: UserDTO
) {
    val isPreview = LocalInspectionMode.current

    //OWN MESSAGE
    AnimatedVisibility(visible = senderID == message.senderId) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 12.dp,
                    end = 12.dp,
                    top = if (previousMessageSenderID == senderID) 2.dp else 12.dp
                ),
            contentAlignment = Alignment.CenterEnd
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(0.7f),
                contentAlignment = Alignment.CenterEnd
            ) {
                Box(
                    modifier = Modifier
                        .clip(
                            shape = RoundedCornerShape(
                                topStart = 18.dp,
                                bottomStart = 18.dp,
                                topEnd =
                                    if (previousMessageSenderID == senderID && nextMessageSenderID == senderID) 4.dp
                                    else if (previousMessageSenderID == senderID) 4.dp else 18.dp,

                                bottomEnd =
                                    if (previousMessageSenderID == senderID && nextMessageSenderID == senderID) 4.dp
                                    else if (previousMessageSenderID == senderID) 18.dp else 4.dp

                            )
                        )
                        .background(Color(0xFF19A3FE))
                ) {
                    Text(
                        text = message.message,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                    )
                }
            }
        }
    }
    //USER MESSAGE
    AnimatedVisibility(
        visible = senderID != message.senderId
    ) {
        Box(
            modifier = modifier
                .fillMaxWidth(0.7f)
                .padding(
                    end = 12.dp,
                    start = 12.dp,
                    top = if (previousMessageSenderID == message.senderId) 2.dp else 12.dp
                ),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                verticalAlignment = Alignment.Bottom
            ) {

                if (nextMessageSenderID != message.senderId) {

                    if (isPreview) {
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_background),
                            contentDescription = null,
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        AsyncImage(
                            model = user.photo,
                            contentDescription = null,
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                } else {
                    Spacer(Modifier.width(28.dp))
                }
                Spacer(Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .clip(
                            shape = RoundedCornerShape(
                                topEnd = 18.dp,
                                bottomEnd = 18.dp,
                                topStart =
                                    if (previousMessageSenderID == message.senderId && nextMessageSenderID == message.senderId) 4.dp
                                    else if (previousMessageSenderID == message.senderId) 4.dp else 18.dp,

                                bottomStart =
                                    if (previousMessageSenderID == message.senderId && nextMessageSenderID == message.senderId) 4.dp
                                    else if (previousMessageSenderID == message.senderId) 18.dp else 4.dp

                            )
                        )
                        .background(Color.White.copy(alpha = 0.2f))
                ) {
                    Text(
                        text = message.message,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                    )
                }
            }

        }
    }
}

@Preview
@Composable
private fun MessageItemPrev() {
    MessageItem(
        senderID = "1106",
        message = Message("Salam", "1106", ""),
        nextMessageSenderID = "",
        previousMessageSenderID = "",
        user = UserDTO("", "", "")
    )
}
package com.revan.conclave.presentation.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.revan.conclave.R
import com.revan.conclave.data.dto.ReceivedMessageListDTO
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.navigation.ScreenRoutes
import com.revan.conclave.presentation.home.HomeEvent
import com.revan.conclave.presentation.home.HomeState
import com.revan.conclave.util.clickWithoutRipple
import com.revan.conclave.util.timestampToDateTime

@Composable
fun ChatListItem(
    modifier: Modifier = Modifier,
    uiState : HomeState,
    user : UserDTO,
    onEvent : (HomeEvent) -> Unit
) {

    val message = if (uiState.messages.any { it.senderId == user.id }) {
        uiState.messages.last { it.senderId == user.id }.message
    } else {
        stringResource(R.string.say_hello)
    }

    val timestamp = if (uiState.messages.any { it.senderId == user.id }) {
        uiState.messages.last { it.senderId == user.id }.timestamp
    } else {
        ""
    }

    Row (
        modifier = modifier
            .fillMaxWidth()
            .clickWithoutRipple {
                onEvent(
                    HomeEvent.OnNavigate(
                        ScreenRoutes.ChatScreen(
                            user = user,
                            senderID = uiState.senderID,
                            messages = ReceivedMessageListDTO(uiState.messages.filter { it.senderId == user.id })
                        )
                    )
                )
            },
        verticalAlignment = Alignment.CenterVertically
    ){
        val isPreview = LocalInspectionMode.current

        if (isPreview) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )
        } else {
            AsyncImage (
                model = user.photo,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )
        }

        Column (
            modifier = Modifier
                .padding(horizontal = 11.dp)
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = user.username,
                color = Color.White,
                fontSize = 17.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
            )

            Text(
                text =  message,
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        val localDateTime = timestamp.timestampToDateTime()

        localDateTime?.let {safeLocalDateTime ->
            Text(
                text = "${safeLocalDateTime.hour}:${safeLocalDateTime.minute}",
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 14.sp,
                )
        }

    }
}

@Preview
@Composable
private fun ChatListItemPrev() {
    ChatListItem(onEvent = {}, user = UserDTO("","","Revan"), uiState = HomeState())
}
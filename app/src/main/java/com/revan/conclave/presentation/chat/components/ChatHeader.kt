package com.revan.conclave.presentation.chat.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.revan.conclave.R
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.presentation.chat.ChatEvent
import com.revan.conclave.util.clickWithoutRipple

@Composable
fun ChatHeader(
    modifier: Modifier = Modifier,
    user : UserDTO,
    onEvent: (ChatEvent) -> Unit
) {
    val isPreview = LocalInspectionMode.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color(0xFF111111).copy(alpha = 0.6f))
            .statusBarsPadding()
            .padding(top = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_back),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .clickWithoutRipple {
                    onEvent(ChatEvent.ToBack)
                }
        )

        if (isPreview) {
            Image(
                painter = painterResource(R.drawable.static_image),
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(36.dp),
                contentScale = ContentScale.Crop
            )
        } else {
            AsyncImage(
                model = user.photo,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape),
            )
        }
        Spacer(Modifier.width(10.dp))
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(vertical = 8.dp)
                .weight(1f)
                .padding(end = 20.dp)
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
                text = stringResource(R.string.messenger),
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview
@Composable
private fun ChatHeaderPrev() {
    ChatHeader(onEvent = {}, user = UserDTO("","","Boss"))
}
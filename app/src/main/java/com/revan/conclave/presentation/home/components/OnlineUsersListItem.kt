package com.revan.conclave.presentation.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.revan.conclave.R
import com.revan.conclave.data.dto.UserDTO

@Composable
fun OnlineUserListItem(
    modifier: Modifier = Modifier,
    user: UserDTO
) {
    val isPreview = LocalInspectionMode.current
    Column(
        modifier = modifier.padding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            contentAlignment = Alignment.BottomEnd
        ) {
            if (isPreview) {
                Image(
                    painter = painterResource(R.drawable.ic_launcher_background),
                    contentDescription = null,
                    modifier = Modifier
                        .size(53.dp)
                        .clip(CircleShape)
                )
            } else {
                AsyncImage(
                    model = user.photo,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(53.dp)
                        .clip(CircleShape),
                )
            }
            Box(
                modifier = modifier
                    .size(13.dp)
                    .background(color = Color(0xff19A3FF), shape = CircleShape)
                    .border(
                        border = BorderStroke(width = 2.dp, color = Color.Black),
                        shape = CircleShape
                    )
            )
        }
        Text(

            text = user.username,
            color = Color.White.copy(alpha = 0.35f)

        )
    }
}

@Preview
@Composable
private fun OnlineUserListItemPrev() {
    OnlineUserListItem(user = UserDTO("", "", "Revan"))
}
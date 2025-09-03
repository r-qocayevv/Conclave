package com.revan.conclave.presentation.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.revan.conclave.R
import com.revan.conclave.presentation.home.HomeState

@Composable
fun HomeHeader(
    modifier: Modifier = Modifier,
    uiState : HomeState
) {
    val isPreview = LocalInspectionMode.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF111111).copy(alpha = 0.6f))
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (isPreview) {
            Image(
                painter = painterResource(R.drawable.static_image),
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(40.dp),
                contentScale = ContentScale.Crop
            )
        } else {
            AsyncImage(
                model = uiState.myOwnProfileInfo.photo,
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(40.dp),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(Modifier.width(16.dp))
        Text(
            text = stringResource(R.string.chats),
            color = Color.White,
            fontSize = 30.sp
        )
    }
}

@Preview
@Composable
private fun HomeHeaderPrev() {
    HomeHeader(uiState = HomeState())
}
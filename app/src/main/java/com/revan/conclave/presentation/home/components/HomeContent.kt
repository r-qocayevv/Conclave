package com.revan.conclave.presentation.home.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.revan.conclave.presentation.home.HomeEvent
import com.revan.conclave.presentation.home.HomeState

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    uiState: HomeState,
    onEvent: (HomeEvent) -> Unit
) {

    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {

        item {
            Spacer(Modifier.height(14.dp))
            SearchBar(
                uiState = uiState,
                onEvent = onEvent,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
        }
        item {

            AnimatedContent(targetState = uiState.onlineUserList) { onlineUsers ->

                if (onlineUsers.isNotEmpty()) {
                    LazyRow(
                        modifier = Modifier
                            .padding(top = 14.dp, bottom = 14.dp, start = 18.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(15.dp)
                    ) {
                        items(uiState.onlineUserList) { user ->
                            OnlineUserListItem(user = user)
                        }
                    }
                } else {
                    Text(
                        text = "There are no online users \uD83D\uDD78\uFE0F",
                        modifier = Modifier
                            .padding(vertical = 43.dp)
                            .fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        color = Color.White.copy(alpha = 0.5f),
                    )
                }
            }
        }

        items(items = uiState.searchedUserList) { user ->
            ChatListItem(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                onEvent = onEvent,
                uiState = uiState,
                user = user
            )
        }
    }
}

@Preview
@Composable
private fun HomeContentPrev() {
    HomeContent(uiState = HomeState(), onEvent = {})
}
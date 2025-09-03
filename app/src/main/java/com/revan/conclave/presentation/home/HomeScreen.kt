package com.revan.conclave.presentation.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.revan.conclave.presentation.home.components.HomeContent
import com.revan.conclave.presentation.home.components.HomeHeader

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    uiState: HomeState,
    onEvent: (HomeEvent) -> Unit
) {
    Scaffold (
        modifier = modifier,
        containerColor = Color.Black,
        topBar = {
            HomeHeader(uiState = uiState)
        }
    ){it
        HomeContent (uiState = uiState, onEvent = onEvent, modifier = Modifier.padding(it))
    }
}

@Preview
@Composable
private fun HomeScreenPrev() {
    HomeScreen(
        uiState = HomeState(),
        onEvent = {}
    )
}
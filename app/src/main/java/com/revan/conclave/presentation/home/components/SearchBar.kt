package com.revan.conclave.presentation.home.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.revan.conclave.R
import com.revan.conclave.presentation.home.HomeEvent
import com.revan.conclave.presentation.home.HomeState

@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    uiState: HomeState,
    onEvent: (HomeEvent) -> Unit
) {
    val focusManager = LocalFocusManager.current

    TextField(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .fillMaxWidth(),
        value = uiState.searchString,
        onValueChange = { newValue ->
            onEvent(HomeEvent.OnSearchStringChange(newValue = newValue))
        },
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                focusManager.clearFocus()
            }
        ),
        singleLine = true,
        leadingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_search),
                contentDescription = null,
                tint = Color.Unspecified
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White.copy(alpha = 0.2f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.2f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        placeholder = {
            Text(
                text = stringResource(R.string.search),
                fontSize = 17.sp,
                color = Color(0xFF8E8E93)
            )
        }
    )
}

@Preview
@Composable
private fun SearchBarPrev() {
    SearchBar(onEvent = {}, uiState = HomeState())
}
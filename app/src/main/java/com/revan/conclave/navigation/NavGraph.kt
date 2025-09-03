package com.revan.conclave.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.revan.conclave.data.dto.CustomNavTypeReceiveMessageList
import com.revan.conclave.data.dto.CustomNavTypeUser
import com.revan.conclave.data.dto.ReceivedMessageListDTO
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.presentation.chat.ChatEvent
import com.revan.conclave.presentation.chat.ChatScreen
import com.revan.conclave.presentation.chat.ChatViewModel
import com.revan.conclave.presentation.home.HomeScreen
import com.revan.conclave.presentation.home.HomeViewModel
import kotlin.reflect.typeOf

@Composable
fun NavGraph(navController : NavHostController) {

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.HomeScreen
    ) {

        composable<ScreenRoutes.HomeScreen> {

            val homeViewModel = hiltViewModel<HomeViewModel>()
            val uiState by homeViewModel.state.collectAsStateWithLifecycle()
            HomeScreen(uiState = uiState, onEvent = homeViewModel::onEvent)
        }

        composable <ScreenRoutes.ChatScreen> (
            typeMap = mapOf(
                typeOf<UserDTO>() to CustomNavTypeUser,
                typeOf<ReceivedMessageListDTO>() to CustomNavTypeReceiveMessageList
            )
        ) {
            val args = it.toRoute<ScreenRoutes.ChatScreen>()

            val senderID = args.senderID
            val user = args.user
            val receivedMessageList = args.messages

            val chatViewModel = hiltViewModel<ChatViewModel>()
            chatViewModel.onEvent(ChatEvent.UpdateUserState(user))

            val uiState by chatViewModel.state.collectAsStateWithLifecycle()

            LaunchedEffect(chatViewModel) {
                chatViewModel.addReceivedMessage(receivedMessageList)
                chatViewModel.enterChat(senderID = senderID)
                chatViewModel.receiveMessage(receiverID = user.id)
            }

            ChatScreen(uiState = uiState, onEvent = chatViewModel::onEvent,senderID = senderID)

        }
    }
}
package com.revan.conclave.presentation.home

import com.revan.conclave.data.dto.ReceiveMessageDTO
import com.revan.conclave.data.dto.UserDTO
import com.revan.conclave.data.dto.UserListDTO
import com.revan.conclave.util.Constants.MY_USER_ID

data class HomeState (
    val searchString : String = "",
    val senderID : String = MY_USER_ID,
    val myOwnProfileInfo : UserDTO = UserDTO("","",""),
    val messages : List<ReceiveMessageDTO> = emptyList(),
    val userList : UserListDTO = UserListDTO(),
    val searchedUserList : List<UserDTO> =  UserListDTO(),
    val onlineUserList : List<UserDTO> = emptyList()
)
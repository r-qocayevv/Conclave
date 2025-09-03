package com.revan.conclave.domain.model

data class SendMessageModel(
    val message: String,
    val receiverId: String,
    val senderId: String
)
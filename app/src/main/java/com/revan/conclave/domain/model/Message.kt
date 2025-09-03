package com.revan.conclave.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Message (
    val message : String,
    val senderId : String,
    val timestamp : String? = null
)
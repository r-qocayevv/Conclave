package com.revan.conclave.domain.model

data class UserConnectionStatus(
    val userId : String ,
    val status : Status
)


enum class Status () {
    ONLINE, OFFLINE
}
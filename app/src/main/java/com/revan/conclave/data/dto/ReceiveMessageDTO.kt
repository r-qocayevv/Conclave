package com.revan.conclave.data.dto

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import com.revan.conclave.domain.model.Message
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class ReceivedMessageListDTO(
    val receivedMessages: List<ReceiveMessageDTO>
)

@Serializable
data class ReceiveMessageDTO(
    val message: String,
    val senderId: String,
    val timestamp: String
)

fun ReceiveMessageDTO.toMessage(): Message {
    return Message(
        message = this.message.trim(),
        senderId = this.senderId,
        timestamp = this.timestamp
    )
}

val CustomNavTypeReceiveMessageList =
    object : NavType<ReceivedMessageListDTO>(isNullableAllowed = true) {
        override fun get(bundle: Bundle, key: String): ReceivedMessageListDTO? {
            return bundle.getString(key)?.let { Json.decodeFromString(it) }
        }

        override fun parseValue(value: String): ReceivedMessageListDTO {
            return Json.decodeFromString(Uri.decode(value))
        }

        override fun serializeAsValue(value: ReceivedMessageListDTO): String {
            return Uri.encode(Json.encodeToString(value))
        }

        override fun put(bundle: Bundle, key: String, value: ReceivedMessageListDTO) {
            bundle.putString(key, Json.encodeToString(value))
        }
    }

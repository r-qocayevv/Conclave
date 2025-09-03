package com.revan.conclave.data.dto

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class UserDTO(
    val id: String,
    val photo: String,
    val username: String
)

val CustomNavTypeUser = object : NavType<UserDTO>(isNullableAllowed = true) {
    override fun get(
        bundle: Bundle,
        key: String
    ): UserDTO? {
        return Json.decodeFromString(bundle.getString(key) ?: return null)
    }

    override fun serializeAsValue(value: UserDTO): String {
        return Uri.encode(Json.encodeToString(value))
    }

    override fun parseValue(value: String): UserDTO {
        return Json.decodeFromString(Uri.decode(value))
    }

    override fun put(
        bundle: Bundle,
        key: String,
        value: UserDTO
    ) {
        bundle.putString(key,Json.encodeToString(value))
    }
}
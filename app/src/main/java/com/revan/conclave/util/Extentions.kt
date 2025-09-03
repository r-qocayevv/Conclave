package com.revan.conclave.util

import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun Modifier.clickWithoutRipple(onClick: () -> Unit): Modifier {
    return this.clickable(
        indication = null,
        interactionSource = null
    ) {
        onClick()
    }
}

fun NavController.safePopBackStack() {
    if (this.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
        this.popBackStack()
    }
}


fun String.timestampToDateTime(): LocalDateTime? {
    return try {
        val instant = Instant.parse(this)

        val formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy")
            .withZone(ZoneId.systemDefault())

        val formatted = formatter.format(instant)

        LocalDateTime.parse(formatted, formatter)

    } catch (e: Exception) {
        null
    }
}

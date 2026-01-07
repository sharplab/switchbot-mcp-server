package net.sharplab.switchbot.client.model

import kotlinx.serialization.Serializable

@Serializable
data class CommandRequest(
    val command: String,
    val parameter: String = "default",
    val commandType: String = "command"
)

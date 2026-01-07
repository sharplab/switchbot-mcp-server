package net.sharplab.switchbot.client.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class CommandResponse(
    val statusCode: Int,
    val message: String,
    val body: JsonObject? = null
)

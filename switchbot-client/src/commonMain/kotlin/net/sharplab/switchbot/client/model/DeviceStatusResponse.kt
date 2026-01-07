package net.sharplab.switchbot.client.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class DeviceStatusResponse(
    val statusCode: Int,
    val message: String,
    val body: JsonObject
)

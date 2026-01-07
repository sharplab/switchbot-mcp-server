package net.sharplab.switchbot.client.model

import kotlinx.serialization.Serializable

@Serializable
data class DeviceListResponse(
    val statusCode: Int,
    val message: String,
    val body: DeviceListBody
)

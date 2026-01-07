package net.sharplab.switchbot.client.model

import kotlinx.serialization.Serializable

@Serializable
data class InfraredRemote(
    val deviceId: String,
    val deviceName: String,
    val remoteType: String? = null,
    val hubDeviceId: String? = null
)

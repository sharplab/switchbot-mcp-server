package net.sharplab.switchbot.client.model.device

import kotlinx.serialization.Serializable

@Serializable
data class Keypad(
    override val deviceId: String,
    override val deviceName: String,
    override val deviceType: String,
    override val enableCloudService: Boolean? = null,
    override val hubDeviceId: String? = null,
    val lockDeviceId: String? = null,
) : Device()

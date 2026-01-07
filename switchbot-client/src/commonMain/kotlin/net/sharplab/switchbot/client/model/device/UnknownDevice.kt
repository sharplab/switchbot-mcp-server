package net.sharplab.switchbot.client.model.device

import kotlinx.serialization.Serializable

@Serializable
data class UnknownDevice(
    override val deviceId: String,
    override val deviceName: String,
    override val deviceType: String? = null,
    override val enableCloudService: Boolean? = null,
    override val hubDeviceId: String? = null,
) : Device()

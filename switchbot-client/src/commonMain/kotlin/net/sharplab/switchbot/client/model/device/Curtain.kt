package net.sharplab.switchbot.client.model.device

import kotlinx.serialization.Serializable

@Serializable
data class Curtain(
    override val deviceId: String,
    override val deviceName: String,
    override val deviceType: String,
    override val enableCloudService: Boolean? = null,
    override val hubDeviceId: String? = null,
    val curtainDevicesIds: List<String>? = null,
    val calibrate: Boolean? = null,
    val group: Boolean? = null,
    val master: Boolean? = null,
    val openDirection: String? = null,
) : Device()

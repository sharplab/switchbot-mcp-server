package net.sharplab.switchbot.client.model.device

import kotlinx.serialization.Serializable

@Serializable
data class Lock(
    override val deviceId: String,
    override val deviceName: String,
    override val deviceType: String,
    override val enableCloudService: Boolean? = null,
    override val hubDeviceId: String? = null,
    val group: Boolean? = null,
    val master: Boolean? = null,
    val groupName: String? = null,
    val lockDevicesIds: List<String>? = null,
) : Device()

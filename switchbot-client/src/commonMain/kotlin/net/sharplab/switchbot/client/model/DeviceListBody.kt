package net.sharplab.switchbot.client.model

import kotlinx.serialization.Serializable
import net.sharplab.switchbot.client.model.device.Device

@Serializable
data class DeviceListBody(
    val deviceList: List<Device>,
    val infraredRemoteList: List<InfraredRemote>
)

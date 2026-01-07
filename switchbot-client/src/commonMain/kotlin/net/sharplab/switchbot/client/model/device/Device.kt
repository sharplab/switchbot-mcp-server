package net.sharplab.switchbot.client.model.device

import kotlinx.serialization.Serializable

@Serializable(with = DeviceSerializer::class)
sealed class Device {
    abstract val deviceId: String
    abstract val deviceName: String
    abstract val deviceType: String?
    abstract val enableCloudService: Boolean?
    abstract val hubDeviceId: String?
}

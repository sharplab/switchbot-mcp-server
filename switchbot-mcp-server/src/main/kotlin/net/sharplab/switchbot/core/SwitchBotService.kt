package net.sharplab.switchbot.core

import net.sharplab.switchbot.client.model.CommandResponse
import net.sharplab.switchbot.client.model.DeviceStatusResponse
import net.sharplab.switchbot.client.model.InfraredRemote
import net.sharplab.switchbot.client.model.device.Device

interface SwitchBotService {
    suspend fun getDevices(): List<Device>
    suspend fun getInfraredRemotes(): List<InfraredRemote>
    suspend fun getDeviceStatus(deviceId: String): DeviceStatusResponse
    suspend fun sendCommand(
        deviceId: String,
        command: String,
        parameter: String = "default",
        commandType: String = "command"
    ): CommandResponse
}

package net.sharplab.switchbot.core

import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import net.sharplab.switchbot.client.SwitchBotClient
import net.sharplab.switchbot.client.model.CommandResponse
import net.sharplab.switchbot.client.model.DeviceStatusResponse
import net.sharplab.switchbot.client.model.InfraredRemote
import net.sharplab.switchbot.client.model.device.Device

@ApplicationScoped
class SwitchBotServiceImpl : SwitchBotService {

    @Inject
    lateinit var switchBotClient: SwitchBotClient

    override suspend fun getDevices(): List<Device> {
        return switchBotClient.getDevices().body.deviceList
    }

    override suspend fun getInfraredRemotes(): List<InfraredRemote> {
        return switchBotClient.getDevices().body.infraredRemoteList
    }

    override suspend fun getDeviceStatus(deviceId: String): DeviceStatusResponse {
        return switchBotClient.getDeviceStatus(deviceId)
    }

    override suspend fun sendCommand(
        deviceId: String,
        command: String,
        parameter: String,
        commandType: String
    ): CommandResponse {
        return switchBotClient.sendCommand(deviceId, command, parameter, commandType)
    }
}

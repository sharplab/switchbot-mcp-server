package net.sharplab.switchbot.app.mcp

import io.quarkiverse.mcp.server.Tool
import io.quarkiverse.mcp.server.ToolArg
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import kotlinx.coroutines.runBlocking
import net.sharplab.switchbot.client.model.CommandResponse
import net.sharplab.switchbot.client.model.DeviceStatusResponse
import net.sharplab.switchbot.client.model.InfraredRemote
import net.sharplab.switchbot.client.model.device.Device
import net.sharplab.switchbot.core.SwitchBotService

@ApplicationScoped
class SwitchBotTool {

    @Inject
    lateinit var switchBotService: SwitchBotService

    @Tool(name = "listDevices", description = "Retrieves a list of SwitchBot physical devices.")
    fun listDevices(): List<Device> = runBlocking {
        return@runBlocking switchBotService.getDevices()
    }

    @Tool(name = "listInfraredRemotes", description = "Retrieves a list of SwitchBot infrared remotes.")
    fun listInfraredRemotes(): List<InfraredRemote> = runBlocking {
        return@runBlocking switchBotService.getInfraredRemotes()
    }

    @Tool(name = "getDeviceStatus", description = "Retrieves the status of a SwitchBot device.")
    fun getDeviceStatus(
        @ToolArg(name = "deviceId", description = "The device ID") deviceId: String
    ): DeviceStatusResponse = runBlocking {
        return@runBlocking switchBotService.getDeviceStatus(deviceId)
    }

    @Tool(name = "sendCommand", description = "Sends a command to a SwitchBot device.")
    fun sendCommand(
        @ToolArg(name = "deviceId", description = "The device ID") deviceId: String,
        @ToolArg(name = "command", description = "The command to send") command: String,
        @ToolArg(name = "parameter", description = "The parameter for the command") parameter: String = "default",
        @ToolArg(name = "commandType", description = "The type of the command") commandType: String = "command"
    ): CommandResponse = runBlocking {
        return@runBlocking switchBotService.sendCommand(deviceId, command, parameter, commandType)
    }
}
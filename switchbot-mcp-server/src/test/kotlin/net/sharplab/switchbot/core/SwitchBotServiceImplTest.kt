package net.sharplab.switchbot.core

import io.quarkus.test.InjectMock
import io.quarkus.test.junit.QuarkusTest
import jakarta.inject.Inject
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.JsonObject
import net.sharplab.switchbot.client.SwitchBotClient
import net.sharplab.switchbot.client.model.*
import net.sharplab.switchbot.client.model.device.Bot
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`

@QuarkusTest
class SwitchBotServiceImplTest {

    @InjectMock
    lateinit var switchBotClient: SwitchBotClient

    @Inject
    lateinit var switchBotService: SwitchBotService

    @Test
    fun getDevices() = runTest {
        val device = Bot("deviceId", "deviceName", "Bot", true, "hubId")
        val deviceListResponse = DeviceListResponse(100, "success", DeviceListBody(listOf(device), emptyList()))
        `when`(switchBotClient.getDevices()).thenReturn(deviceListResponse)

        val devices = switchBotService.getDevices()
        assertEquals(1, devices.size)
        assertEquals("deviceId", devices[0].deviceId)
    }

    @Test
    fun getInfraredRemotes() = runTest {
        val remote = InfraredRemote("remoteId", "remoteName", "TV", "hubId")
        val deviceListResponse = DeviceListResponse(100, "success", DeviceListBody(emptyList(), listOf(remote)))
        `when`(switchBotClient.getDevices()).thenReturn(deviceListResponse)

        val remotes = switchBotService.getInfraredRemotes()
        assertEquals(1, remotes.size)
        assertEquals("remoteId", remotes[0].deviceId)
    }

    @Test
    fun getDeviceStatus() = runTest {
        val deviceStatusResponse = DeviceStatusResponse(100, "success", JsonObject(emptyMap()))
        `when`(switchBotClient.getDeviceStatus("deviceId")).thenReturn(deviceStatusResponse)

        val response = switchBotService.getDeviceStatus("deviceId")
        assertEquals(100, response.statusCode)
    }

    @Test
    fun sendCommand() = runTest {
        val commandResponse = CommandResponse(100, "success", JsonObject(emptyMap()))
        `when`(switchBotClient.sendCommand("deviceId", "turnOn", "default", "command")).thenReturn(commandResponse)

        val response = switchBotService.sendCommand("deviceId", "turnOn")
        assertEquals(100, response.statusCode)
    }
}

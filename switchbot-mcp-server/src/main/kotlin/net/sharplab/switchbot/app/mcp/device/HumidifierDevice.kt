package net.sharplab.switchbot.app.mcp.device

import io.quarkiverse.mcp.server.TextContent
import io.quarkiverse.mcp.server.ToolManager
import io.quarkiverse.mcp.server.ToolResponse
import jakarta.enterprise.context.ApplicationScoped
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import net.sharplab.switchbot.core.SwitchBotService
import org.jboss.logging.Logger

@ApplicationScoped
class HumidifierDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(HumidifierDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Humidifier", "Humidifier2")

    override fun registerTools(toolManager: ToolManager) {
        val ownedDeviceTypes = runBlocking {
            try {
                switchBotService.getDevices().mapNotNull { it.deviceType }.toSet()
            } catch (e: Exception) {
                logger.error("Failed to fetch devices from SwitchBot API", e)
                emptySet<String>()
            }
        }

        logger.info("Registering Humidifier tools...")
        toolManager.newTool("turnOnHumidifier")
            .setDescription("Turns on a SwitchBot Humidifier.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffHumidifier")
            .setDescription("Turns off a SwitchBot Humidifier.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setHumidifierMode")
            .setDescription("Sets the mode of a SwitchBot Humidifier.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument(
                "mode",
                "The mode (auto, 101: 34%, 102: 67%, 103: 100%, or 0-100 for percentage)",
                true,
                String::class.java
            )
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val mode = args.args()["mode"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setMode", mode) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        if (ownedDeviceTypes.contains("Humidifier2")) {
            toolManager.newTool("setEvaporativeHumidifierChildLock")
                .setDescription("Sets child lock for Evaporative Humidifier (Humidifier2).")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .addArgument("enabled", "true to enable, false to disable", true, Boolean::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val enabled = args.args()["enabled"] as Boolean
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "setChildLock", enabled.toString()) }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()
        }
    }
}
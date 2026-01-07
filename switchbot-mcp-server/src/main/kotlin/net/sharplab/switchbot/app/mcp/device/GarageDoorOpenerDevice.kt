package net.sharplab.switchbot.app.mcp.device

import io.quarkiverse.mcp.server.TextContent
import io.quarkiverse.mcp.server.ToolManager
import io.quarkiverse.mcp.server.ToolResponse
import jakarta.enterprise.context.ApplicationScoped
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import net.sharplab.switchbot.core.SwitchBotService
import org.jboss.logging.Logger

@ApplicationScoped
class GarageDoorOpenerDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(GarageDoorOpenerDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Garage Door Opener", "Garage Door Opener Pro")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Garage Door Opener tools...")
        toolManager.newTool("openGarageDoor")
            .setDescription("Opens a Garage Door Opener.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("closeGarageDoor")
            .setDescription("Closes a Garage Door Opener.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}
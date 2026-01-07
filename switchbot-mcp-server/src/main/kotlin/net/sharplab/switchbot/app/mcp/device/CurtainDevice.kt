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
class CurtainDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(CurtainDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Curtain", "Curtain 3", "Curtain3")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Curtain tools...")

        toolManager.newTool("setPositionCurtain")
            .setDescription("Sets the position of a SwitchBot Curtain.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("position", "The position (0-100, 0 means open, 100 means closed)", true, Int::class.java)
            .addArgument("mode", "The mode (0: Performance, 1: Silent, ff: default)", false, String::class.java, "ff")
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val position = args.args()["position"] as Int
                val mode = args.args()["mode"] as String? ?: "ff"
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setPosition", "0,$mode,$position") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("openCurtain")
            .setDescription("Opens a SwitchBot Curtain.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("closeCurtain")
            .setDescription("Closes a SwitchBot Curtain.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("pauseCurtain")
            .setDescription("Pauses a SwitchBot Curtain.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "pause") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}
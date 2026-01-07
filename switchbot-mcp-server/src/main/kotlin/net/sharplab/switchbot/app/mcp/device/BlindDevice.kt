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
class BlindDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(BlindDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Blind Tilt", "Roller Shade")

    override fun registerTools(toolManager: ToolManager) {
        val ownedDeviceTypes = runBlocking {
            try {
                switchBotService.getDevices().mapNotNull { it.deviceType }.toSet()
            } catch (e: Exception) {
                logger.error("Failed to fetch devices from SwitchBot API", e)
                emptySet<String>()
            }
        }

        logger.info("Registering Blind tools...")
        if (ownedDeviceTypes.contains("Blind Tilt")) {
            toolManager.newTool("setPositionBlindTilt")
                .setDescription("Sets position for Blind Tilt. direction up/down; position 0-100 (multiple of 2).")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .addArgument("direction", "Direction (up/down)", true, String::class.java)
                .addArgument("position", "Position (0-100)", true, Int::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val direction = args.args()["direction"] as String
                    val position = args.args()["position"] as Int
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "setPosition", "$direction;$position") }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()

            toolManager.newTool("fullyOpenBlindTilt")
                .setDescription("Fully open Blind Tilt.")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "fullyOpen") }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()

            toolManager.newTool("closeUpBlindTilt")
                .setDescription("Close Blind Tilt upwards.")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "closeUp") }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()

            toolManager.newTool("closeDownBlindTilt")
                .setDescription("Close Blind Tilt downwards.")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "closeDown") }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()
        }

        if (ownedDeviceTypes.contains("Roller Shade")) {
            toolManager.newTool("setPositionRollerShade")
                .setDescription("Sets position for Roller Shade (0: open, 100: closed).")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .addArgument("position", "Position (0-100)", true, Int::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val position = args.args()["position"] as Int
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "setPosition", position.toString()) }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()
        }
    }
}
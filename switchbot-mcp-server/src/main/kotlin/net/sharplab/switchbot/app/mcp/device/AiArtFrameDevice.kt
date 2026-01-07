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
class AiArtFrameDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(AiArtFrameDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("AI Art Frame")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering AI Art Frame tools...")
        toolManager.newTool("nextAiArtFrame")
            .setDescription("Switches to next image on AI Art Frame.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "next") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("previousAiArtFrame")
            .setDescription("Switches to previous image on AI Art Frame.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "previous") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}

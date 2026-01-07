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
class CandleWarmerLampDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(CandleWarmerLampDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Candle Warmer Lamp")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Candle Warmer Lamp tools...")
        toolManager.newTool("turnOnCandleWarmerLamp")
            .setDescription("Turns on a Candle Warmer Lamp.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffCandleWarmerLamp")
            .setDescription("Turns off a Candle Warmer Lamp.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("toggleCandleWarmerLamp")
            .setDescription("Toggles a Candle Warmer Lamp.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "toggle") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setBrightnessCandleWarmerLamp")
            .setDescription("Sets brightness for a Candle Warmer Lamp (0-100).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("brightness", "Brightness (0-100)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val brightness = args.args()["brightness"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setBrightness", brightness.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}

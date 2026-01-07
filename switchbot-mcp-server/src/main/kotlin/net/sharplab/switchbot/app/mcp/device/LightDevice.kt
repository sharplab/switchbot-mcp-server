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
class LightDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(LightDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf(
        "Ceiling Light", "Ceiling Light Pro", "Smart Light Bulb", "Strip Light",
        "Color Bulb", "RGBICWW Strip Light", "RGBICWW Floor Lamp",
        "RGBIC Neon Rope Light", "RGBIC Neon Wire Rope Light"
    )

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Light tools...")
        toolManager.newTool("turnOnLight")
            .setDescription("Turns on a SwitchBot Light.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffLight")
            .setDescription("Turns off a SwitchBot Light.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("toggleLight")
            .setDescription("Toggles a SwitchBot Light.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "toggle") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setBrightnessLight")
            .setDescription("Sets the brightness of a SwitchBot Light.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("brightness", "The brightness (0-100)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val brightness = args.args()["brightness"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setBrightness", brightness.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setColorLight")
            .setDescription("Sets the color of a SwitchBot Light.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("r", "The red value (0-255)", true, Int::class.java)
            .addArgument("g", "The green value (0-255)", true, Int::class.java)
            .addArgument("b", "The blue value (0-255)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val r = args.args()["r"] as Int
                val g = args.args()["g"] as Int
                val b = args.args()["b"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setColor", "$r:$g:$b") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setColorTemperatureLight")
            .setDescription("Sets the color temperature of a SwitchBot Light.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("colorTemperature", "The color temperature (2700-6500)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val colorTemperature = args.args()["colorTemperature"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setColorTemperature", colorTemperature.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}
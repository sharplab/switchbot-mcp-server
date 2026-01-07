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
class FanDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(FanDevice::class.java)

    override val supportedDeviceTypes: List<String> =
        listOf("Battery Circulator Fan", "Circulator Fan", "Standing Circulator Fan")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Fan tools...")
        toolManager.newTool("turnOnFan")
            .setDescription("Turns on a SwitchBot Fan.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffFan")
            .setDescription("Turns off a SwitchBot Fan.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setFanNightLightMode")
            .setDescription("Sets night light mode for Fan (off, 1, 2).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("mode", "Mode: off, 1, or 2", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val mode = args.args()["mode"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setNightLightMode", mode) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setFanWindMode")
            .setDescription("Sets wind mode for Fan (direct, natural, sleep, baby).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("mode", "Mode: direct|natural|sleep|baby", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val mode = args.args()["mode"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setWindMode", mode) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setFanWindSpeed")
            .setDescription("Sets wind speed for Fan (1-100).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("speed", "Speed (1-100)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val speed = args.args()["speed"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setWindSpeed", speed.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setFanCloseDelay")
            .setDescription("Sets close delay (seconds) for Fan (1-36000).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("seconds", "Delay in seconds (1-36000)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val seconds = args.args()["seconds"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "closeDelay", seconds.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}
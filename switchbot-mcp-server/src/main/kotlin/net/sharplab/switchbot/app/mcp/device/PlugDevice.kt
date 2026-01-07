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
class PlugDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(PlugDevice::class.java)

    override val supportedDeviceTypes: List<String> =
        listOf("Plug", "Plug Mini (US)", "Plug Mini (JP)", "Plug Mini (EU)")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Plug tools...")
        toolManager.newTool("turnOnPlug")
            .setDescription("Turns on a SwitchBot Plug.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffPlug")
            .setDescription("Turns off a SwitchBot Plug.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("togglePlug")
            .setDescription("Toggles a SwitchBot Plug.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "toggle") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setPlugMode")
            .setDescription("Sets mode for Relay Switch (0: toggle, 1: edge, 2: detached, 3: momentary).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("mode", "Mode (0-3)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val mode = args.args()["mode"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setMode", mode.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOnPlugChannel")
            .setDescription("Turns on a specific channel of a SwitchBot Plug (e.g. Relay Switch 2PM).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("channel", "Channel (1 or 2)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val channel = args.args()["channel"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn", channel.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffPlugChannel")
            .setDescription("Turns off a specific channel of a SwitchBot Plug.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("channel", "Channel (1 or 2)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val channel = args.args()["channel"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff", channel.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("togglePlugChannel")
            .setDescription("Toggles a specific channel of a SwitchBot Plug.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("channel", "Channel (1 or 2)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val channel = args.args()["channel"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "toggle", channel.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setPlugModeChannel")
            .setDescription("Sets mode for a specific channel of a Relay Switch 2PM.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("channel", "Channel (1 or 2)", true, Int::class.java)
            .addArgument("mode", "Mode (0-3)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val channel = args.args()["channel"] as Int
                val mode = args.args()["mode"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setMode", "$channel;$mode") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setPlugPosition")
            .setDescription("Sets roller blind position (Relay Switch 2PM).")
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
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
class VacuumDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(VacuumDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf(
        "Robot Vacuum Cleaner S1", "Robot Vacuum Cleaner S1 Plus",
        "K10+", "K10+ Pro", "Robot Vacuum Cleaner K10+ Pro Combo",
        "Robot Vacuum Cleaner S10"
    )

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Vacuum tools...")
        toolManager.newTool("startVacuum")
            .setDescription("Starts cleaning for Robot Vacuum Cleaner.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "start") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("stopVacuum")
            .setDescription("Stops cleaning for Robot Vacuum Cleaner.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "stop") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("dockVacuum")
            .setDescription("Docks the Robot Vacuum Cleaner.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "dock") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setVacuumPowLevel")
            .setDescription("Sets suction power level for Robot Vacuum (0-3).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("level", "Power level (0-3)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val level = args.args()["level"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "PowLevel", level.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("startCleanVacuum")
            .setDescription("Starts cleaning for Robot Vacuum (e.g. K11+).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "startClean", "default") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("pauseVacuum")
            .setDescription("Pauses cleaning for Robot Vacuum.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "pause") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setVacuumVolume")
            .setDescription("Sets volume for Robot Vacuum (0-100).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("volume", "Volume (0-100)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val volume = args.args()["volume"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setVolume", volume.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}
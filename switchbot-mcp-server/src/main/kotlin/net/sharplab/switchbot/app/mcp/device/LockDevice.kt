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
class LockDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(LockDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Smart Lock", "Smart Lock Pro", "Smart Lock Ultra")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Lock tools...")
        toolManager.newTool("lockLock")
            .setDescription("Locks a SwitchBot Lock.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "lock") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("unlockLock")
            .setDescription("Unlocks a SwitchBot Lock.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "unlock") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        val ownedDeviceTypes = runBlocking {
            try {
                switchBotService.getDevices().mapNotNull { it.deviceType }.toSet()
            } catch (e: Exception) {
                logger.error("Failed to fetch devices from SwitchBot API", e)
                emptySet<String>()
            }
        }

        if (ownedDeviceTypes.contains("Smart Lock Pro") || ownedDeviceTypes.contains("Smart Lock Ultra")) {
            toolManager.newTool("deadboltLock")
                .setDescription("Disengages deadbolt/latch on a SwitchBot Lock.")
                .addArgument("deviceId", "The device ID", true, String::class.java)
                .setHandler { args ->
                    val deviceId = args.args()["deviceId"] as String
                    val result = runBlocking { switchBotService.sendCommand(deviceId, "deadbolt") }
                    ToolResponse.success(TextContent(Json.encodeToString(result)))
                }.register()
        }
    }
}
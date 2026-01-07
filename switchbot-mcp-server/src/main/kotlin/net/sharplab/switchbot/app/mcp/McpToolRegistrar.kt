package net.sharplab.switchbot.app.mcp

import io.quarkiverse.mcp.server.ToolManager
import io.quarkus.runtime.StartupEvent
import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.event.Observes
import jakarta.enterprise.inject.Instance
import kotlinx.coroutines.runBlocking
import net.sharplab.switchbot.app.config.SwitchBotConfig
import net.sharplab.switchbot.app.mcp.device.SwitchBotDevice
import net.sharplab.switchbot.core.SwitchBotService
import org.jboss.logging.Logger

@ApplicationScoped
class McpToolRegistrar(
    private val toolManager: ToolManager,
    private val switchBotService: SwitchBotService,
    private val devices: Instance<SwitchBotDevice>,
    private val switchBotConfig: SwitchBotConfig
) {
    private val logger = Logger.getLogger(McpToolRegistrar::class.java)

    fun onStart(@Observes ev: StartupEvent) {
        if (switchBotConfig.registrationEnabled.orElse(true)) {
            runBlocking {
                registerDeviceSpecificTools()
            }
        }
    }

    private suspend fun registerDeviceSpecificTools() {
        val ownedDeviceTypes = try {
            switchBotService.getDevices().mapNotNull { it.deviceType }.toSet()
        } catch (e: Exception) {
            logger.error("Failed to fetch devices from SwitchBot API", e)
            return
        }
        logger.info("Owned device types: $ownedDeviceTypes")

        devices.forEach { device ->
            if (ownedDeviceTypes.any { it in device.supportedDeviceTypes }) {
                device.registerTools(toolManager)
            }
        }
    }
}

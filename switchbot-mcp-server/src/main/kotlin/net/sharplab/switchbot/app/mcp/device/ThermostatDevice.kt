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
class ThermostatDevice(private val switchBotService: SwitchBotService) : SwitchBotDevice {
    private val logger = Logger.getLogger(ThermostatDevice::class.java)

    override val supportedDeviceTypes: List<String> = listOf("Smart Radiator Thermostat")

    override fun registerTools(toolManager: ToolManager) {
        logger.info("Registering Thermostat tools...")
        toolManager.newTool("turnOnThermostat")
            .setDescription("Turns on a Smart Radiator Thermostat.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOn") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("turnOffThermostat")
            .setDescription("Turns off a Smart Radiator Thermostat.")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val result = runBlocking { switchBotService.sendCommand(deviceId, "turnOff") }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setThermostatMode")
            .setDescription("Sets mode for Smart Radiator Thermostat (0: schedule, 1: manual, 2: off, 3: eco, 4: comfort, 5: quick heat).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("mode", "Mode (0-5)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val mode = args.args()["mode"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setMode", mode.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()

        toolManager.newTool("setThermostatManualTemp")
            .setDescription("Sets manual mode temperature for Smart Radiator Thermostat (4-35 °C).")
            .addArgument("deviceId", "The device ID", true, String::class.java)
            .addArgument("temperatureCelsius", "Temperature (4-35)", true, Int::class.java)
            .setHandler { args ->
                val deviceId = args.args()["deviceId"] as String
                val temperatureCelsius = args.args()["temperatureCelsius"] as Int
                val result = runBlocking { switchBotService.sendCommand(deviceId, "setManualModeTemperature", temperatureCelsius.toString()) }
                ToolResponse.success(TextContent(Json.encodeToString(result)))
            }.register()
    }
}
package net.sharplab.switchbot.app.mcp.device

import io.quarkiverse.mcp.server.ToolManager

interface SwitchBotDevice {
    val supportedDeviceTypes: List<String>
    fun registerTools(toolManager: ToolManager)
}

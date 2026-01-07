package net.sharplab.switchbot.client

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import net.sharplab.switchbot.client.auth.SwitchBotAuthHeaderGenerator
import net.sharplab.switchbot.client.model.CommandRequest
import net.sharplab.switchbot.client.model.CommandResponse
import net.sharplab.switchbot.client.model.DeviceListResponse
import net.sharplab.switchbot.client.model.DeviceStatusResponse

interface SwitchBotClient : AutoCloseable {

    suspend fun getDevices(): DeviceListResponse

    suspend fun getDeviceStatus(deviceId: String): DeviceStatusResponse

    suspend fun sendCommand(
        deviceId: String,
        command: String,
        parameter: String = "default",
        commandType: String = "command"
    ): CommandResponse
}

class SwitchBotClientImpl(
    token: String,
    secret: String,
    private val httpClient: HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
            })
        }
    }
) : SwitchBotClient {

    private val headerGenerator = SwitchBotAuthHeaderGenerator(token, secret)
    private val baseUrl = "https://api.switch-bot.com/v1.1"

    override suspend fun getDevices(): DeviceListResponse {
        val headers = headerGenerator.generateHeaders()
        return httpClient.get("$baseUrl/devices") {
            header("Authorization", headers.authorization)
            header("sign", headers.sign)
            header("nonce", headers.nonce)
            header("t", headers.t)
        }.body()
    }

    override suspend fun getDeviceStatus(deviceId: String): DeviceStatusResponse {
        val headers = headerGenerator.generateHeaders()
        return httpClient.get("$baseUrl/devices/$deviceId/status") {
            header("Authorization", headers.authorization)
            header("sign", headers.sign)
            header("nonce", headers.nonce)
            header("t", headers.t)
        }.body()
    }

    override suspend fun sendCommand(
        deviceId: String,
        command: String,
        parameter: String,
        commandType: String
    ): CommandResponse {
        val headers = headerGenerator.generateHeaders()
        return httpClient.post("$baseUrl/devices/$deviceId/commands") {
            contentType(ContentType.Application.Json)
            header("Authorization", headers.authorization)
            header("sign", headers.sign)
            header("nonce", headers.nonce)
            header("t", headers.t)
            setBody(CommandRequest(command, parameter, commandType))
        }.body()
    }

    override fun close() {
        httpClient.close()
    }
}

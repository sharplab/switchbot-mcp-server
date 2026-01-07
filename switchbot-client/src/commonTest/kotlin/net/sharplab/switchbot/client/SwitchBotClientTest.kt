package net.sharplab.switchbot.client

import io.ktor.client.*
import io.ktor.client.engine.mock.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import net.sharplab.switchbot.client.model.device.Curtain
import net.sharplab.switchbot.client.model.device.Humidifier
import net.sharplab.switchbot.client.model.device.UnknownDevice
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class SwitchBotClientTest {

    private val token = "test_token"
    private val secret = "test_secret"

    @Test
    fun getDevices_success() = runTest {
        val jsonResponse = """
            {
                "statusCode": 100,
                "message": "success",
                "body": {
                    "deviceList": [
                        {
                            "deviceId": "08D1F9360026",
                            "deviceName": "気化式加湿器",
                            "deviceType": "Humidifier2",
                            "enableCloudService": true,
                            "hubDeviceId": ""
                        },
                        {
                            "deviceId": "DF50E8825EA7",
                            "deviceName": "カーテン",
                            "deviceType": "Curtain",
                            "enableCloudService": false,
                            "hubDeviceId": "",
                            "calibrate": true,
                            "master": true
                        },
                        {
                            "deviceId": "B0E9FE51F90E",
                            "deviceName": "トラッカーカード",
                            "enableCloudService": true,
                            "hubDeviceId": "000000000000"
                        }
                    ],
                    "infraredRemoteList": []
                }
            }
        """.trimIndent()

        val mockEngine = MockEngine { request ->
            respond(
                content = jsonResponse,
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val httpClient = HttpClient(mockEngine) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    coerceInputValues = true
                })
            }
        }

        val client = SwitchBotClientImpl(token, secret, httpClient)
        val response = client.getDevices()

        assertThat(response.statusCode).isEqualTo(100)
        assertThat(response.body.deviceList).hasSize(3)

        val humidifier = response.body.deviceList[0]
        assertThat(humidifier).isInstanceOf(Humidifier::class.java)
        assertThat(humidifier.deviceType).isEqualTo("Humidifier2")

        val curtain = response.body.deviceList[1]
        assertThat(curtain).isInstanceOf(Curtain::class.java)
        assertThat((curtain as Curtain).calibrate).isTrue()
        assertThat(curtain.master).isTrue()

        val tracker = response.body.deviceList[2]
        assertThat(tracker).isInstanceOf(UnknownDevice::class.java)
        assertThat(tracker.deviceType).isNull()
    }

    @Test
    fun sendCommand_success() = runTest {
        val mockEngine = MockEngine { request ->
            respond(
                content = """
                    {
                        "statusCode": 100,
                        "message": "success",
                        "body": {}
                    }
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val httpClient = HttpClient(mockEngine) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                })
            }
        }

        val client = SwitchBotClientImpl(token, secret, httpClient)
        val response = client.sendCommand("D1", "turnOn")

        assertThat(response.statusCode).isEqualTo(100)
    }
}

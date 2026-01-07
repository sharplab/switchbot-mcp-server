package net.sharplab.switchbot.client.auth

import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.request.*
import io.ktor.util.*
import java.util.*
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

class SwitchBotAuthPlugin(var config: SwitchBotAuthConfig) {

    fun configure(pipeline: HttpRequestPipeline) {
        pipeline.intercept(HttpRequestPipeline.Before) { // Or another suitable phase like `State:Before`
            val t = System.currentTimeMillis()
            val nonce = UUID.randomUUID().toString()
            val data = config.token + t + nonce

            val secretKeySpec = SecretKeySpec(config.secret.toByteArray(Charsets.UTF_8), "HmacSHA256")
            val mac = Mac.getInstance("HmacSHA256")
            mac.init(secretKeySpec)
            val signature = String(Base64.getEncoder().encode(mac.doFinal(data.toByteArray(Charsets.UTF_8))))

            context.headers.append("Authorization", config.token)
            context.headers.append("sign", signature)
            context.headers.append("nonce", nonce)
            context.headers.append("t", t.toString())
        }
    }

    companion object : HttpClientPlugin<SwitchBotAuthConfig, SwitchBotAuthPlugin> {
        override val key: AttributeKey<SwitchBotAuthPlugin> = AttributeKey("SwitchBotAuthPlugin")

        override fun install(plugin: SwitchBotAuthPlugin, scope: HttpClient) {
            plugin.configure(scope.requestPipeline)
        }

        override fun prepare(block: SwitchBotAuthConfig.() -> Unit): SwitchBotAuthPlugin {
            val config = SwitchBotAuthConfig()
            config.apply(block)
            return SwitchBotAuthPlugin(config)
        }
    }
}

data class SwitchBotAuthConfig(var token: String = "", var secret: String = "")

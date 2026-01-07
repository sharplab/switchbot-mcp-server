package net.sharplab.switchbot.client.auth

import io.ktor.util.*

class SwitchBotAuthHeaderGenerator(
    private val token: String,
    private val secret: String
) {
    fun generateHeaders(): AuthHeaders {
        val t = currentTimeMillis().toString()
        val nonce = generateUuid()
        val data = token + t + nonce

        val signature = generateHmacSha256(data, secret).encodeBase64()

        return AuthHeaders(
            authorization = token,
            sign = signature,
            nonce = nonce,
            t = t
        )
    }
}

// Minimal HMAC-SHA256 implementation using Ktor utils
expect fun generateHmacSha256(data: String, key: String): ByteArray

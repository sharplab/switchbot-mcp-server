package net.sharplab.switchbot.client.auth

import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

actual fun generateHmacSha256(data: String, key: String): ByteArray {
    val secretKeySpec = SecretKeySpec(key.toByteArray(Charsets.UTF_8), "HmacSHA256")
    val mac = Mac.getInstance("HmacSHA256")
    mac.init(secretKeySpec)
    return mac.doFinal(data.toByteArray(Charsets.UTF_8))
}

package net.sharplab.switchbot.client.auth

data class AuthHeaders(
    val authorization: String,
    val sign: String,
    val nonce: String,
    val t: String
)

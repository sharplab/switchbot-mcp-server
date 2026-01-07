package net.sharplab.switchbot.client.auth

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class SwitchBotAuthHeaderGeneratorTest {

    @Test
    fun generateHeaders_shouldReturnRequiredHeaders() {
        val token = "test-token"
        val secret = "test-secret"
        val generator = SwitchBotAuthHeaderGenerator(token, secret)

        val headers = generator.generateHeaders()

        assertThat(headers.authorization).isEqualTo(token)
        assertThat(headers.sign).isNotBlank()
        assertThat(headers.nonce).isNotBlank()
        assertThat(headers.t).isNotBlank()
    }
}

package net.sharplab.switchbot.app.config

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.context.Dependent
import jakarta.enterprise.inject.Produces
import net.sharplab.switchbot.client.SwitchBotClient
import net.sharplab.switchbot.client.SwitchBotClientImpl
import org.eclipse.microprofile.config.inject.ConfigProperty
import java.util.*

@Dependent
class SwitchBotConfig {

    @ConfigProperty(name = "switchbot.api.token")
    lateinit var token: String

    @ConfigProperty(name = "switchbot.api.secret")
    lateinit var secret: String

    @ConfigProperty(name = "switchbot.registration.enabled")
    lateinit var registrationEnabled: Optional<Boolean>

    @Produces
    @ApplicationScoped
    fun produceSwitchBotClient(): SwitchBotClient {
        return SwitchBotClientImpl(token, secret)
    }
}
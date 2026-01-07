package net.sharplab.switchbot.client.model.device

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.json.*

object DeviceSerializer : JsonContentPolymorphicSerializer<Device>(Device::class) {
    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<Device> {
        val type = element.jsonObject["deviceType"]?.jsonPrimitive?.contentOrNull
        return when (type) {
            "Bot" -> Bot.serializer()
            "Curtain", "Curtain3" -> Curtain.serializer()
            "Hub", "Hub Plus", "Hub Mini", "Hub 2", "Hub 3" -> Hub.serializer()
            "Meter", "MeterPlus", "WoIOSensor", "MeterPro", "MeterPro(CO2)" -> Meter.serializer()
            "Smart Lock", "Smart Lock Pro", "Smart Lock Ultra" -> Lock.serializer()
            "Keypad", "Keypad Touch" -> Keypad.serializer()
            "Motion Sensor", "Presence Sensor" -> MotionSensor.serializer()
            "Contact Sensor" -> ContactSensor.serializer()
            "Ceiling Light", "Ceiling Light Pro", "RGBICWW Strip Light", "RGBICWW Floor Lamp", "RGBIC Neon Rope Light", "RGBIC Neon Wire Rope Light", "Strip Light", "Color Bulb" -> Light.serializer()
            "Plug Mini (US)", "Plug Mini (JP)", "Plug Mini (EU)", "Plug" -> Plug.serializer()
            "Robot Vacuum Cleaner S1", "Robot Vacuum Cleaner S1 Plus", "K10+", "K10+ Pro", "Robot Vacuum Cleaner K10+ Pro Combo", "Robot Vacuum Cleaner S10" -> RobotVacuum.serializer()
            "Humidifier", "Humidifier2" -> Humidifier.serializer()
            else -> UnknownDevice.serializer()
        }
    }
}

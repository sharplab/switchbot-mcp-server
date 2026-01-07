plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.plugin.allopen)
}

repositories {
    mavenCentral()
}

subprojects{
    repositories {
        mavenCentral()
    }
}

// settings.gradle.kts
pluginManagement {
    repositories {
        // Repositorios donde Gradle buscará los plugins
        gradlePluginPortal()
        google()
        mavenCentral()
    }
    // No es necesario declarar versiones aquí; se indican en los archivos build.gradle.kts
}

rootProject.name = "RecetasChef"
include(":app")
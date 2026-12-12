pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
    
}

rootProject.name = "JavaAgent"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

include(":agent")

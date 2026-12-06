rootProject.name = "menura"

plugins {
    id("io.micronaut.platform.catalog") version "5.1.0"
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

include("core", "server", "jobs")

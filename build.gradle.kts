plugins {
    id("org.incendo.cloud-build-logic") version "0.0.18"
    id("com.gradleup.shadow") version "9.3.1"
}

group = "org.incendo.cloud.hytale"
version = "1.0.0"
description = "cloud hytale test"

indra {
    checkstyle().set(libs.versions.checkstyle)
}

indra {
    javaVersions {
        target(25)
    }
}

repositories {
    mavenCentral()
}

val whoami = System.getProperty("user.name")
// Default install location with Linux Flatpak
val hytaleServerJar = "/home/$whoami/.var/app/com.hypixel.HytaleLauncher/data/Hytale/install/release/package/game/latest/Server/HytaleServer.jar"

dependencies {
    compileOnly(files(hytaleServerJar))
    api(platform("org.incendo:cloud-bom:2.0.0"))
    api("org.incendo:cloud-core")

    checkstyle(libs.stylecheck)
}

tasks {
    shadowJar {
        archiveBaseName.set(rootProject.name)
    }

    build {
        dependsOn(shadowJar)
    }
}

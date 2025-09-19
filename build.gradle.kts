plugins {
    id("java")
    id("xyz.wagyourtail.unimined") version "1.4.1"
}

group = "cloud.cittyinthe"
version = "1.0-SNAPSHOT"

base {
    archivesName = "retrosky"
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

repositories {
    mavenCentral()
    maven (
        "https://repo.spongepowered.org/maven"
    )
    maven (
         "https://maven.wagyourtail.xyz/releases"
    )
    maven("https://maven.ornithemc.net/releases")
}

val modImplementation by configurations.creating;

configurations {
    implementation {
        extendsFrom(modImplementation)
    }
}

subprojects {
    apply("plugin" to "xyz.wagyourtail.unimined")

    group = "cloud.cittyinthe"
    version = "1.0-SNAPSHOT"
    base.archivesName = "retrosky-${project.name}"

    java {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    val mcVersion = project.property("mc_version") as String;

    unimined {
        minecraft {
            version(mcVersion)

            mappings {
                ornitheGenVersion = 2
                feather(1)
                calamus()
            }

            ornitheFabric {
                loader("0.16.5")
            }

            mods {
                modImplementation {

                }
            }
        }
    }
}

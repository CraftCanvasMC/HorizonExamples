import xyz.jpenilla.resourcefactory.bukkit.BukkitPluginYaml

plugins {
    `java-library`
    id("io.canvasmc.weaver.userdev") version "2.+"
    id("io.canvasmc.horizon") version "1.0.+"
    id("xyz.jpenilla.run-paper") version "3.0.2" // Adds run tasks for testing
    id("xyz.jpenilla.resource-factory") version "1.3.1" // Generates paper-plugin.yml based on the Gradle config
}

group = "io.canvasmc.horizon"
version = "1.0.0-SNAPSHOT"
description = "Example plugin for Horizon"

java {
    // Configure the java toolchain. This allows gradle to auto-provision JDK 25 on systems that only have JDK 17 installed for example.
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

dependencies {
    paperweight.paperDevBundle("26.1.2.build.+")
    horizon.horizonApi("1.0.0.+")
    // paperweight.canvasDevBundle("26.1.2.build.+")
    // paperweight.devBundle("com.example.paperfork", "26.1.2.build.+")
}

tasks {
    compileJava {
        // Set the release flag. This configures what version bytecode the compiler will emit, as well as what JDK APIs are usable.
        // See https://openjdk.java.net/jeps/247 for more information.
        options.release = 25
    }
    javadoc {
        options.encoding = Charsets.UTF_8.name() // We want UTF-8 for everything
    }
}

// Configure horizon gradle plugin settings - for full overview of all possible configurations
// search here https://github.com/CraftCanvasMC/Horizon/blob/main/gradle-plugin/src/main/kotlin/io/canvasmc/horizon/extension/HorizonExtension.kt
horizon {
    // Adds a plugin source set which has access to classes from the main source set but not the other way around.
    // Intended for bundling paper plugins inside horizon plugins
    splitPluginSourceSets()
    // Configure your AT file location
    accessTransformerFiles = files("src/main/resources/wideners.at")
}

// Configure paper-plugin.yml generation
// - name, version, and description are inherited from the Gradle project.
sourceSets.named("plugin") {
    resourceFactory {
        paperPluginYaml {
            main = "io.canvasmc.horizon.horizonexamples.ExampleHorizonPaperPlugin"
            load = BukkitPluginYaml.PluginLoadOrder.STARTUP
            authors.add("Author")
            apiVersion = "26.1.2"
        }
    }
}

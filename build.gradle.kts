plugins {
    `java-library`
    id("io.canvasmc.weaver.userdev") version "2.+" apply false
    id("io.canvasmc.horizon") version "1.0.+" apply false
    id("xyz.jpenilla.run-paper") version "3.0.2" // Adds run tasks for testing
    id("com.gradleup.shadow") version "9.4.1"
}

java.disableAutoTargetJvm() // Allow consuming JVM 25 projects (i.e. example_26_1_2) even though our release is 17

dependencies {
    runtimeOnly(project(":example_26_1_2"))
}

tasks.compileJava {
    // Set the release flag. This configures what version bytecode the compiler will emit, as well as what JDK APIs are usable.
    // See https://openjdk.java.net/jeps/247 for more information.
    options.release = 17
}

tasks.assemble {
    dependsOn(tasks.shadowJar)
}

tasks.jar {
    manifest.attributes(
        "paperweight-mappings-namespace" to "mojang",
    )
}

tasks.shadowJar {
    mergeServiceFiles()
    // Needed for mergeServiceFiles to work properly in Shadow 9+
    filesMatching("META-INF/services/**") {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }
}

subprojects {
    plugins.apply(JavaBasePlugin::class.java)
}

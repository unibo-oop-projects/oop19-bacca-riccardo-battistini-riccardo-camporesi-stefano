plugins {
    java
    application
    id("com.github.johnrengelman.shadow") version "5.2.0"
}
repositories {
    jcenter()
}

val javaFXModules = listOf(
    "base",
    "controls",
    "fxml",
    "swing",
    "graphics"
)

val supportedPlatforms = listOf("linux", "mac", "win")

dependencies {

    implementation("com.google.guava:guava:28.1-jre")
    implementation("org.apache.commons:commons-lang3:3.6")
    compile("commons-io:commons-io:2.6")
    compile("org.slf4j:slf4j-api:1.7.30")
    compile("com.fasterxml.jackson.core:jackson-databind:2.0.1")
    compile("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.11.0.rc1")
	
    for (platform in supportedPlatforms) {
        for (module in javaFXModules) {
            implementation("org.openjfx:javafx-$module:13:$platform")
        }
    }

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.5.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.5.2")
}

tasks.withType<Test> {
    useJUnitPlatform()
}

application {
    mainClassName = "application.Launcher"
}

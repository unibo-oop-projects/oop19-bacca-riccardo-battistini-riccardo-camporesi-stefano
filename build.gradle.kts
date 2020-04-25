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

    // Jackson lib to handle JSON and YAML file
    compile("com.fasterxml.jackson.core:jackson-databind:2.0.1")
    compile("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.11.0.rc1")

    // Logging with log4j and slf4j as bridge
    compile("org.apache.logging.log4j:log4j-api:2.13.1")
    compile("org.apache.logging.log4j:log4j-core:2.13.1")
    compile("org.apache.logging.log4j:log4j-slf4j-impl:2.13.1")

    // Java Bean validation framework, using the implementation provided by Hibernate Validator
    // Hibernate uses Jboss logging framework, which redirects its messages to log4j
    compile("javax.validation:validation-api:2.0.1.Final")
    compile("org.hibernate.validator:hibernate-validator:6.1.2.Final")
    compile("org.hibernate.validator:hibernate-validator-annotation-processor:6.1.2.Final")

    // With these dependencies expressions can be used inside violation messages, GlassFish 
    // provides the implementation for parsing these expressions
    compile("javax.el:javax.el-api:3.0.1-b06")
    compile("org.glassfish:javax.el:3.0.1-b06")
	 
	// JGraphT library for using graphs in Java
    compile("org.jgrapht:jgrapht-jdk1.5:0.7.3")
     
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

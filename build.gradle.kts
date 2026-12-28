plugins {
    `java-library`
    `maven-publish`
    signing
}

group = "space.nows"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.ow2.asm:asm:9.8")
    implementation("org.ow2.asm:asm-commons:9.8")
    testImplementation(platform("org.junit:junit-bom:5.12.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(8)
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<AbstractArchiveTask>().configureEach {
    isPreserveFileTimestamps = false
    isReproducibleFileOrder = true
}

// Signs only when a key is given, so local builds do not need GPG.
if (hasProperty("signing.gnupg.keyName")) {
    signing {
        useGpgCmd()
        sign(publishing.publications)
    }
}

tasks.jar {
    from("LICENSE") {
        into("META-INF")
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            pom {
                name.set("Nows Remapper")
                description.set("Remaps a Minecraft JAR to official Mojang names.")
                url.set("https://github.com/NowsMC/NowsRemapper")
                licenses {
                    license {
                        name.set("Apache License, Version 2.0")
                        url.set("https://www.apache.org/licenses/LICENSE-2.0")
                    }
                }
            }
        }
    }
    repositories {
        maven {
            name = "PublishingMaven"
            url = uri(layout.projectDirectory.dir(".publishing/maven"))
        }
    }
}

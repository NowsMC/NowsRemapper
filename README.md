# Nows Remapper

Remaps a Minecraft client JAR from its runtime (obfuscated) names to official
Mojang names. It depends only on ASM and runs on Java 8 or newer.

```kotlin
implementation("space.nows:nows-remapper:0.12.1")
```

```java
MinecraftJarRemapper.remapOfficial(clientJar, clientMappingsTxt, outputJar);
```

## Build and publish

```shell
./gradlew build
./gradlew publishToMavenLocal                               # local development
./gradlew publishAllPublicationsToPublishingMavenRepository # .publishing/maven
```

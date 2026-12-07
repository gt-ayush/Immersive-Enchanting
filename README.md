# Immersive Enchanting

Fabric port of Immersive Enchanting for Minecraft 26.3.

## Development setup

This project uses Fabric Loader 0.20.1, Fabric API 0.169.0+26.3, and Fabric Loom
1.19.7. Minecraft 26.3 is unobfuscated and has no published Yarn mappings, so
no mappings dependency is required. The Gradle wrapper uses Gradle 9.9.3 and
automatically selects or downloads an Adoptium Java 25 runtime for its build
daemon; Java 24 may still launch the wrapper.

The local AlfinoLib 1.2.0 Fabric project is a composite Gradle build dependency
updated for Minecraft 26.3. By default, Gradle expects it at `../AlfinoLib`.
To use another checkout, set `alfinolib_path` in `gradle.properties` or pass
`-Palfinolib_path=<path>` to Gradle.

Build with:

```shell
./gradlew build
```

In the VS Code terminal on Windows, use `.\gradlew.bat build`. Fabric Loom also
provides `runClient` and `runServer` development tasks.

Client settings are stored in `config/immersiveenchanting-client.properties`;
server gameplay settings are stored in
`config/immersiveenchanting-server.properties` and synchronized to joining
clients.

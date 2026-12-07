# Immersive Enchanting

Fabric port of Immersive Enchanting for Minecraft 26.1.

## Development setup

This project uses Fabric Loader, Fabric API, and Fabric Loom. Yarn has no
published mappings for Minecraft 26.1, and that release is distributed in an
unobfuscated form, so the source uses Minecraft's Mojang-named classes directly.

The local AlfinoLib Fabric project is a composite Gradle build dependency. By
default, Gradle expects it at `../AlfinoLib` (the sibling checkout's `fabric`
branch). To use another checkout, set `alfinolib_path` in `gradle.properties`
or pass `-Palfinolib_path=<path>` to Gradle.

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

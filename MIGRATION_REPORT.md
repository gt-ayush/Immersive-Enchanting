# Fabric Migration Report

## Result

- Branch: `fabric-port` (changes are uncommitted; nothing was pushed).
- Minecraft: 26.1.
- Build: `.\gradlew.bat build` completed successfully.
- JSON validation: all 80 resource JSON files parsed successfully.
- The built jar contains Fabric metadata, the mixin config, loot injection rules, and the enchanting-fuels tag.

## Platform changes

- Replaced NeoForge Gradle setup with Fabric Loom 1.15.3, Fabric Loader 0.20.1, and Fabric API `0.145.1+26.1`. AlfinoLib is supplied from the local Fabric checkout through Gradle composite-build substitution.
- Yarn mappings are not published for Minecraft 26.1, and this Minecraft release is unobfuscated. The source therefore uses its Mojang-named classes directly; adding Loom's official-mappings transform is not applicable to this release.
- Replaced mod initialization, item/block/component/menu/sound/structure registration, command and block-break hooks, client events, and networking registration with Fabric entrypoints, registry calls, and Fabric-backed events/networking.
- Replaced NeoForge global loot modifiers with `LootTableEvents` callbacks and a consolidated rules file at `src/main/resources/data/immersiveenchanting/loot_injections/rules.json`.
- Replaced NeoForge config specs with client/server `.properties` files. Server gameplay settings are synchronized to joining clients with a custom packet; client-local config is restored on disconnect.
- Replaced the `neoforge:enchanting_fuels` dependency with the mod-owned `immersiveenchanting:enchanting_fuels` item tag, currently containing lapis lazuli.
- Ported the existing vanilla item data-component usage and custom-data access. No NeoForge capability or attachment implementation remains in the source.
- Added Fabric metadata and VS Code Fabric build/client/server tasks; removed the NeoForge launch profile and mod metadata template.

## Files changed

### Project and editor setup

- `README.md`
- `MIGRATION_REPORT.md`
- `build.gradle`
- `gradle.properties`
- `settings.gradle`
- `.vscode/tasks.json` (added)
- `.vscode/launch.json` (removed)

### Java source

Modified:

- `src/main/java/me/alfie/immersiveenchanting/ImmersiveEnchanting.java`
- `src/main/java/me/alfie/immersiveenchanting/ImmersiveEnchantingClient.java`
- `src/main/java/me/alfie/immersiveenchanting/api/ApiPostEvents.java`
- `src/main/java/me/alfie/immersiveenchanting/api/description/RegisterDescriptionLayoutEvent.java`
- `src/main/java/me/alfie/immersiveenchanting/api/node/BuildBranchesEvent.java`
- `src/main/java/me/alfie/immersiveenchanting/api/node/internal/EnchantmentNodeData.java`
- `src/main/java/me/alfie/immersiveenchanting/api/node/internal/ReplicateNodeData.java`
- `src/main/java/me/alfie/immersiveenchanting/api/node/internal/TransmuteNodeData.java`
- `src/main/java/me/alfie/immersiveenchanting/block/ModBlocks.java`
- `src/main/java/me/alfie/immersiveenchanting/command/GiveRandomAncientBookCommand.java`
- `src/main/java/me/alfie/immersiveenchanting/command/ModCommands.java`
- `src/main/java/me/alfie/immersiveenchanting/config/ClientConfig.java`
- `src/main/java/me/alfie/immersiveenchanting/config/ServerConfig.java`
- `src/main/java/me/alfie/immersiveenchanting/creativetab/ModCreativeTab.java`
- `src/main/java/me/alfie/immersiveenchanting/datacomponent/ModDataComponents.java`
- `src/main/java/me/alfie/immersiveenchanting/datapack/enchantment_cost/CostDatapack.java`
- `src/main/java/me/alfie/immersiveenchanting/datapack/enchantment_cost/codec/Cost.java`
- `src/main/java/me/alfie/immersiveenchanting/datapack/mod_icons/ModIconsDatapack.java`
- `src/main/java/me/alfie/immersiveenchanting/datapack/mod_icons/ModIconsMap.java`
- `src/main/java/me/alfie/immersiveenchanting/datapack/node_sounds/NodeSoundsDatapack.java`
- `src/main/java/me/alfie/immersiveenchanting/event/EnchantingTableBreakHandler.java`
- `src/main/java/me/alfie/immersiveenchanting/event/ModEvents.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/EnchantingTableMenu.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/EnchantingTableScreen.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/ModMenus.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/tab/TabButton.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/tab/book/EnchantmentBox.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/tab/enchanting/EnchantingTab.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/tab/enchanting/node/BranchFactory.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/tab/enchanting/node/Node.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/tab/enchanting/tooltip/TooltipManager.java`
- `src/main/java/me/alfie/immersiveenchanting/item/ModItems.java`
- `src/main/java/me/alfie/immersiveenchanting/mixin/EnchantingTableBlockMixin.java`
- `src/main/java/me/alfie/immersiveenchanting/mixin/ItemStackMixin.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/AvailableEnchantmentsPacket.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/EnchantPacket.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/ModPackets.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/RemoveEnchantmentPacket.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/ReplicatePacket.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/TransmutePacket.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/UpdateToolSlotPacket.java`
- `src/main/java/me/alfie/immersiveenchanting/sound/ModSounds.java`
- `src/main/java/me/alfie/immersiveenchanting/structure/FillChiseledBookshelfProcessor.java`
- `src/main/java/me/alfie/immersiveenchanting/structure/ModStructureProcessors.java`
- `src/main/java/me/alfie/immersiveenchanting/util/BookshelfChecker.java`
- `src/main/java/me/alfie/immersiveenchanting/util/CostHelper.java`
- `src/main/java/me/alfie/immersiveenchanting/util/EnchantmentUtil.java`

Added:

- `src/main/java/me/alfie/immersiveenchanting/config/FabricConfig.java`
- `src/main/java/me/alfie/immersiveenchanting/loot/FabricLootEvents.java`
- `src/main/java/me/alfie/immersiveenchanting/networking/ServerConfigSyncPacket.java`

Removed NeoForge loot modifier classes:

- `src/main/java/me/alfie/immersiveenchanting/loot/InjectAncientBookLootModifier.java`
- `src/main/java/me/alfie/immersiveenchanting/loot/ModGlobalLootModifiers.java`
- `src/main/java/me/alfie/immersiveenchanting/loot/RemoveEnchantedBooksModifier.java`

### Resources

- Added `src/main/resources/fabric.mod.json`.
- Updated `src/main/resources/immersiveenchanting.mixins.json`.
- Updated `src/main/resources/data/immersiveenchanting/enchantment_costs/immersiveenchanting/enchanting_fuels.json`.
- Added `src/main/resources/data/immersiveenchanting/loot_injections/rules.json`.
- Added `src/main/resources/data/immersiveenchanting/tags/item/enchanting_fuels.json`.
- Removed NeoForge loot modifier JSONs under `src/main/resources/data/immersiveenchanting/loot_modifiers/` and `src/main/resources/data/neoforge/loot_modifiers/global_loot_modifiers.json`.
- Removed `src/main/templates/META-INF/neoforge.mods.toml`.

## Remaining issues and TODOs

- There are no remaining NeoForge/Forge imports or platform API references in `src/main/java` or `src/main/resources`, and no new TODO/FIXME markers were found.
- No existing data-generator provider/classes were found to port. The loot rules and tag are checked-in resources; a dedicated Fabric datagen workflow remains unimplemented if one is required.
- The NeoForge config-screen integration was not ported. Configurations remain editable as `.properties` files.
- The client and dedicated server have not been launched for runtime smoke tests. Enchanting UI interactions, server/client config sync, loot reload behavior, and world persistence still need in-game verification.
- Third-party items previously added to `neoforge:enchanting_fuels` must be added to `immersiveenchanting:enchanting_fuels` by compatible datapacks/mods.
- The project expects the separate AlfinoLib Fabric checkout, by default at `../AlfinoLib`; adjust `alfinolib_path` if it is elsewhere.


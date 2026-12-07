# Fabric Migration Report

## Result

- Branch: `fabric-port` (changes are uncommitted; nothing was pushed).
- Minecraft: 26.3.
- Build: `.\gradlew.bat build --warning-mode all` completed successfully with the wrapper launched from Java 24 and a Java 25 Gradle daemon.
- JSON validation: all 80 resource JSON files parsed successfully.
- The built jar contains Fabric metadata, the mixin config, loot injection rules, and the enchanting-fuels tag.

## Platform changes

- Uses Fabric Loom 1.19.7, Fabric Loader 0.20.1, Fabric API `0.169.0+26.3`, Java 25, and Gradle 9.9.3. AlfinoLib 1.2.0 is supplied from the local Fabric checkout through Gradle composite-build substitution and that checkout is configured for Minecraft 26.3.
- Yarn mappings are not published for Minecraft 26.3, and the game is unobfuscated. No mappings dependency is applicable.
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

## Minecraft 26.3 upgrade

### Dependency changes

| Dependency | Previous | 26.3 |
|---|---:|---:|
| Minecraft | 26.1 | 26.3 |
| Fabric Loom | 1.15.3 | 1.19.7 |
| Fabric Loader | 0.20.1 | 0.20.1 (latest compatible) |
| Fabric API | 0.145.1+26.1 | 0.169.0+26.3 |
| Gradle wrapper | 9.2.1 | 9.9.3 |
| Java | 25 | 25 |
| Yarn | Not available for 26.1 | Not available/applicable for unobfuscated 26.3 |
| AlfinoLib | 1.2.0 Fabric / 26.1 | 1.2.0 Fabric, local checkout updated to 26.3 |

No published 26.3 Fabric AlfinoLib artifact was available. The project therefore continues using the local composite-build dependency; its Gradle version metadata and Minecraft-compatible GUI bridge were updated in the sibling checkout. No changes were committed in either repository.

### Minecraft API changes addressed

- `StructureProcessor` is now an interface. The bookshelf processor implements it, exposes its `MapCodec`, and registers that codec in `BuiltInRegistries.STRUCTURE_PROCESSOR`. Its finalization returns the processed block list, equivalent to Minecraft's previous default implementation.
- The vanilla enchanting-table block-entity type field is no longer available. Client renderer registration resolves the known vanilla type by registry identifier.
- `PoseStack.mulPose(Quaternionf)` is no longer supported; the same axis/radian rotation now uses `PoseStack.rotate(Axis, float)`.
- `Inventory.placeItemBackInInventory` now requires a `Prediction`; the server-only menu cleanup path passes `Prediction.SERVER_ONLY`.
- The custom screen no longer calls `extractSnapbackItem`, which is absent in 26.3. Slot contents and carried-item rendering continue through the supported extraction methods.
- Enchanting logic, cost calculations, bookshelf scanning, screen-handler slot layout, custom payload codecs, datapack codecs/reload hooks, loot rules, item data components, block-entity persistence, and structure processor payload were not otherwise changed. They compile against 26.3 APIs.

### Files modified for the upgrade

Main project:

- `README.md`, `MIGRATION_REPORT.md`, `build.gradle`, `gradle.properties`, `gradle/wrapper/gradle-wrapper.properties`
- `src/main/java/me/alfie/immersiveenchanting/ImmersiveEnchantingClient.java`
- `src/main/java/me/alfie/immersiveenchanting/client/EnchantingTableItemRenderer.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/EnchantingTableMenu.java`
- `src/main/java/me/alfie/immersiveenchanting/gui/EnchantingTableScreen.java`
- `src/main/java/me/alfie/immersiveenchanting/structure/FillChiseledBookshelfProcessor.java`
- `src/main/java/me/alfie/immersiveenchanting/structure/ModStructureProcessors.java`

Local sibling dependency checkout (`../AlfinoLib`) also contains uncommitted 26.3 Fabric setup changes in `README.md`, `build.gradle`, `gradle.properties`, `gradle/wrapper/gradle-wrapper.properties`, and `src/main/java/me/alfie/alfinolib/gui/CommonAbstractContainerScreen.java`.

### Verification and remaining concerns

- `.\gradlew.bat build` succeeds with Java 25 and Gradle 9.9.3. The compiled mod and its local library both target 26.3.
- Custom packet codecs and server-config synchronization compile unchanged; datapack manager integration, loot reload processing, data-component/NBT persistence, and custom structure codec registration also compile.
- The final `--warning-mode all` build emitted no Gradle or compiler deprecation warnings. The Gradle test task reports `NO-SOURCE`; this project currently has no automated tests.
- Gradle reports no test sources, so behavior preservation has not been exercised by automated game tests. Dedicated-server/client launch, multiplayer packet exchange, GUI interaction, datapack reload, loot drops, world save/reload, and generated structure placement still require in-game smoke testing.
- The inventory snapback animation has no corresponding screen extraction method in Minecraft 26.3; its visual behavior should be checked in-game.
- No Yarn mappings dependency is used because Minecraft 26.3 is shipped unobfuscated.
- `CreativeBookshelfBlock` must receive `BlockBehaviour.Properties` with its registry key set before construction; this is addressed in the crash follow-up below.
- `gradle/gradle-daemon-jvm.properties` now requests Adoptium Java 25 and provides Foojay download URLs for supported platforms. The wrapper client can run from Java 24; Gradle provisions/starts its Java 25 daemon as needed.

## Minecraft 26.3 block-construction crash follow-up

- The supplied client log showed `NullPointerException: Block id not set` from `BlockBehaviour.Properties.effectiveDrops()` while `CreativeBookshelfBlock` was being constructed.
- Updated `ModBlocks` to create the block identifier and `ResourceKey<Block>` first, then set the key on `BlockBehaviour.Properties` before constructing and registering the block.
- Kept the block's existing hardness, blast resistance, sound, and default drop behavior; no gameplay properties were removed.
- Rebuild verification: `.\gradlew.bat build` succeeds. The Minecraft client was not launched in this session, so confirm startup and creative bookshelf placement/breaking in the user's modpack.
- A follow-up client log then exposed the same 26.3 requirement for items (`Item id not set` during `AncientBook` construction). Updated `ModItems` to set each item `ResourceKey` on `Item.Properties` before constructing it, including both music discs and the creative bookshelf item. Existing rarity, stack size, jukebox, and block-item behavior are preserved.
- The final build succeeds with the Java 25 daemon provisioned from the Java 24-launched Gradle wrapper.

## Nova Structures enchantment costs

- Added cost files for all 18 enchantments reported by the user's client log under `data/immersiveenchanting/enchantment_costs/nova_structures/`.
- Copied the requested baselines: `multishot` → Multishot, `power` → Power, `piercing` → Piercing, `illagers_bane` → Bane of Arthropods, `wax_wings` → Wind Burst, and `spiteful` → Mending's Nether Star cost. Spiteful is explicitly enabled.
- Applied the suggested tier templates to the remaining entries: Tier 1 uses Aqua Affinity (antidote), Loyalty (traveler), Unbreaking (outreach), Vanishing Curse (function_only), and Flame (photosynthesis); Tier 2 uses Protection (gravity), Sharpness (conductivity_curse), and Efficiency (swift_soar); Tier 3 uses Looting (aerials_bane), Fortune (wither_coated), Swift Sneak (hydro_veil), and Soul Speed (ghasted).
- `photosynthesis` was not included in the supplied tier recommendations; Flame is a provisional low-cost solar-themed baseline. `function_only` remains disabled, with the Vanishing Curse zero-cost entry.
- These are starting cost values, not verified balance changes or changes to enchantment effects. Confirm the resulting availability and cost balance in-game with Nova Structures loaded; no live datapack reload or multiplayer test was run for these resources.


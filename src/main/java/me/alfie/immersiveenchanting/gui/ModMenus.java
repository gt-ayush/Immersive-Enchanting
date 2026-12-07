package me.alfie.immersiveenchanting.gui;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public final class ModMenus {

    public static final MenuType<EnchantingTableMenu> ENCHANTING_TABLE_MENU = Registry.register(
            BuiltInRegistries.MENU,
            Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "enchanting_table_menu"),
            new MenuType<>(
                    (containerId, playerInventory) ->
                            new EnchantingTableMenu(containerId, playerInventory, null, null),
                    FeatureFlags.DEFAULT_FLAGS
            )
    );

    private ModMenus() {
    }

    public static void register() {
    }

}

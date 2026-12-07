package me.alfie.immersiveenchanting.config;

import org.joml.Vector3i;

import java.util.Properties;

public final class ServerConfig {
    private static final Properties DEFAULTS = new Properties();
    private static final Properties localValues;
    private static volatile Properties values;

    static {
        DEFAULTS.setProperty("disableAncientBookRequirement", "false");
        DEFAULTS.setProperty("bookshelfSearchX", "2");
        DEFAULTS.setProperty("bookshelfSearchY", "3");
        DEFAULTS.setProperty("bookshelfSearchZ", "2");
        DEFAULTS.setProperty("allowEnchantmentRemoval", "true");
        DEFAULTS.setProperty("obfuscateLockedEnchantments", "true");
        DEFAULTS.setProperty("disableEnchantedBookTrades", "true");
        DEFAULTS.setProperty("enchantedBookLootMode", "REPLACE");
        localValues = FabricConfig.load("immersiveenchanting-server.properties", DEFAULTS);
        values = localValues;
    }

    public enum EnchantedBookLootMode {
        REPLACE,
        REMOVE
    }

    private ServerConfig() {
    }

    public static boolean areAncientBooksRequired() {
        return !FabricConfig.getBoolean(values, "disableAncientBookRequirement");
    }

    public static Vector3i getBookshelfSearchRadius() {
        return new Vector3i(
                FabricConfig.getInt(values, "bookshelfSearchX", 2, 8),
                FabricConfig.getInt(values, "bookshelfSearchY", 1, 8),
                FabricConfig.getInt(values, "bookshelfSearchZ", 2, 8)
        );
    }

    public static boolean isEnchantmentRemovalAllowed() {
        return FabricConfig.getBoolean(values, "allowEnchantmentRemoval");
    }

    public static boolean isEnchantedBookLootMode(EnchantedBookLootMode mode) {
        return getLootMode() == mode;
    }

    public static EnchantedBookLootMode getLootMode() {
        try {
            return EnchantedBookLootMode.valueOf(values.getProperty("enchantedBookLootMode"));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid value for enchantedBookLootMode", e);
        }
    }

    public static boolean areEnchantedBookTradesDisabled() {
        return FabricConfig.getBoolean(values, "disableEnchantedBookTrades");
    }

    public static boolean isObfuscateLockedEnchantments() {
        return FabricConfig.getBoolean(values, "obfuscateLockedEnchantments");
    }

    public static void applySynchronizedSettings(
            boolean ancientBooksRequired,
            int bookshelfX,
            int bookshelfY,
            int bookshelfZ,
            boolean allowEnchantmentRemoval,
            boolean obfuscateLockedEnchantments,
            boolean disableEnchantedBookTrades,
            EnchantedBookLootMode lootMode
    ) {
        Properties synchronizedValues = new Properties(DEFAULTS);
        synchronizedValues.setProperty("disableAncientBookRequirement", Boolean.toString(!ancientBooksRequired));
        synchronizedValues.setProperty("bookshelfSearchX", Integer.toString(bookshelfX));
        synchronizedValues.setProperty("bookshelfSearchY", Integer.toString(bookshelfY));
        synchronizedValues.setProperty("bookshelfSearchZ", Integer.toString(bookshelfZ));
        synchronizedValues.setProperty("allowEnchantmentRemoval", Boolean.toString(allowEnchantmentRemoval));
        synchronizedValues.setProperty("obfuscateLockedEnchantments", Boolean.toString(obfuscateLockedEnchantments));
        synchronizedValues.setProperty("disableEnchantedBookTrades", Boolean.toString(disableEnchantedBookTrades));
        synchronizedValues.setProperty("enchantedBookLootMode", lootMode.name());
        values = synchronizedValues;
    }

    public static void restoreLocalSettings() {
        values = localValues;
    }
}

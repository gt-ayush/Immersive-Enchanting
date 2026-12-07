package me.alfie.immersiveenchanting.config;

import java.util.Properties;

public final class ClientConfig {
    private static final Properties DEFAULTS = new Properties();
    private static Properties values;

    static {
        DEFAULTS.setProperty("showAddedByTooltip", "false");
        DEFAULTS.setProperty("itemCarouselSpeed", "700");
        DEFAULTS.setProperty("playNodeHoverSounds", "true");
    }

    private ClientConfig() {
    }

    public static void load() {
        values = FabricConfig.load("immersiveenchanting-client.properties", DEFAULTS);
    }

    public static boolean isShowAddedByTooltipEnabled() {
        return FabricConfig.getBoolean(values, "showAddedByTooltip");
    }

    public static boolean areNodeHoverSoundsEnabled() {
        return FabricConfig.getBoolean(values, "playNodeHoverSounds");
    }

    public static int getItemCarouselSpeed() {
        return FabricConfig.getInt(values, "itemCarouselSpeed", 0, Integer.MAX_VALUE);
    }
}

package me.alfie.immersiveenchanting.config;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class FabricConfig {
    private FabricConfig() {
    }

    static Properties load(String fileName, Properties defaults) {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(fileName);
        Properties values = new Properties(defaults);
        try {
            if (Files.exists(path)) {
                try (Reader reader = Files.newBufferedReader(path)) {
                    values.load(reader);
                }
            } else {
                Files.createDirectories(path.getParent());
                try (Writer writer = Files.newBufferedWriter(path)) {
                    defaults.store(writer, "Immersive Enchanting configuration");
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not load configuration file " + path, e);
        }
        return values;
    }

    static boolean getBoolean(Properties values, String name) {
        String value = values.getProperty(name);
        if ("true".equalsIgnoreCase(value)) return true;
        if ("false".equalsIgnoreCase(value)) return false;
        throw new IllegalArgumentException("Invalid boolean value for " + name + ": " + value);
    }

    static int getInt(Properties values, String name, int min, int max) {
        int value;
        try {
            value = Integer.parseInt(values.getProperty(name));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer value for " + name, e);
        }
        if (value < min || value > max) {
            throw new IllegalArgumentException(name + " must be between " + min + " and " + max);
        }
        return value;
    }
}

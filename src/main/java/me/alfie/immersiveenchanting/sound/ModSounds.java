package me.alfie.immersiveenchanting.sound;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;

public final class ModSounds {

    public static final SoundEvent BIBLIOCLASM = register("biblioclasm");
    public static final SoundEvent ARCANE_MEMORIES = register("arcane_memories");

    public static final ResourceKey<JukeboxSong> BIBLIOCLASM_KEY = ResourceKey.create(
            Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "biblioclasm"));
    public static final ResourceKey<JukeboxSong> ARCANE_MEMORIES_KEY = ResourceKey.create(
            Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "arcane_memories"));

    private ModSounds() {
    }

    private static SoundEvent register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void register() {
    }
}

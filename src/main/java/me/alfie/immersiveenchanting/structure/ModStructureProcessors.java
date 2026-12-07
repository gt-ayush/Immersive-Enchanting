package me.alfie.immersiveenchanting.structure;

import com.mojang.serialization.MapCodec;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;

public final class ModStructureProcessors {

    public static final MapCodec<? extends StructureProcessor> FILL_CHISELED_BOOKSHELF =
            Registry.register(
                    BuiltInRegistries.STRUCTURE_PROCESSOR,
                    Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "fill_chiseled_bookshelf"),
                    FillChiseledBookshelfProcessor.CODEC
            );

    private ModStructureProcessors() {
    }

    public static void register() {
    }
}

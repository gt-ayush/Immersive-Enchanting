package me.alfie.immersiveenchanting.structure;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

public final class ModStructureProcessors {

    public static final StructureProcessorType<FillChiseledBookshelfProcessor> FILL_CHISELED_BOOKSHELF =
            Registry.register(
                    BuiltInRegistries.STRUCTURE_PROCESSOR,
                    Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "fill_chiseled_bookshelf"),
                    FillChiseledBookshelfProcessor::codec
            );

    private ModStructureProcessors() {
    }

    public static void register() {
    }
}

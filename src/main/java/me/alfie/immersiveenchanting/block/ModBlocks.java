package me.alfie.immersiveenchanting.block;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {

    public static final Block CREATIVE_BOOKSHELF_BLOCK = Registry.register(
            BuiltInRegistries.BLOCK,
            Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "creative_bookshelf"),
            new CreativeBookshelfBlock(BlockBehaviour.Properties.of())
    );

    private ModBlocks() {
    }

    public static void register() {
    }
}

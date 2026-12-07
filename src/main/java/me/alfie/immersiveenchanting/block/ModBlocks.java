package me.alfie.immersiveenchanting.block;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {

    private static final Identifier CREATIVE_BOOKSHELF_ID =
            Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "creative_bookshelf");
    private static final ResourceKey<Block> CREATIVE_BOOKSHELF_KEY =
            ResourceKey.create(Registries.BLOCK, CREATIVE_BOOKSHELF_ID);

    public static final Block CREATIVE_BOOKSHELF_BLOCK = Registry.register(
            BuiltInRegistries.BLOCK,
            CREATIVE_BOOKSHELF_ID,
            new CreativeBookshelfBlock(BlockBehaviour.Properties.of().setId(CREATIVE_BOOKSHELF_KEY))
    );

    private ModBlocks() {
    }

    public static void register() {
    }
}

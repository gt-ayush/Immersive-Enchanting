package me.alfie.immersiveenchanting.item;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public final class ModItems {

    public static final Item ANCIENT_BOOK = register("ancient_book", new AncientBook(new Item.Properties()));
    public static final Item BIBLIOCLASM_MUSIC_DISC = register("music_disc_biblioclasm", new BiblioclasmDisc(new Item.Properties()));
    public static final Item ARCANE_MEMORIES_MUSIC_DISC = register("music_disc_arcane_memories", new ArcaneMemoriesDisc(new Item.Properties()));
    public static final Item CREATIVE_BOOKSHELF_ITEM = register(
            "creative_bookshelf",
            new BlockItem(ModBlocks.CREATIVE_BOOKSHELF_BLOCK, new Item.Properties().rarity(Rarity.EPIC))
    );

    private ModItems() {
    }

    private static Item register(String path, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, path),
                item
        );
    }

    public static void register() {
    }
}

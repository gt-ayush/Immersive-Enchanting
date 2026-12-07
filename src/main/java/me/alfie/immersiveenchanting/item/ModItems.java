package me.alfie.immersiveenchanting.item;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Function;

public final class ModItems {

    public static final Item ANCIENT_BOOK = register("ancient_book", AncientBook::new);
    public static final Item BIBLIOCLASM_MUSIC_DISC = register("music_disc_biblioclasm", BiblioclasmDisc::new);
    public static final Item ARCANE_MEMORIES_MUSIC_DISC = register("music_disc_arcane_memories", ArcaneMemoriesDisc::new);
    public static final Item CREATIVE_BOOKSHELF_ITEM = register(
            "creative_bookshelf",
            properties -> new BlockItem(ModBlocks.CREATIVE_BOOKSHELF_BLOCK, properties.rarity(Rarity.EPIC))
    );

    private ModItems() {
    }

    private static Item register(String path, Function<Item.Properties, ? extends Item> itemFactory) {
        Identifier id = Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, path);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item item = itemFactory.apply(new Item.Properties().setId(key));
        return Registry.register(
                BuiltInRegistries.ITEM,
                id,
                item
        );
    }

    public static void register() {
    }
}

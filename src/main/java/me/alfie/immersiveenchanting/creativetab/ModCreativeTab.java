package me.alfie.immersiveenchanting.creativetab;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;

public final class ModCreativeTab {
    public static final CreativeModeTab ENCHANTING_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "enchanting"),
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.immersiveenchanting.enchanting"))
                    .icon(() -> new ItemStack(Items.ENCHANTING_TABLE))
                    .displayItems((parameters, output) -> {
                        output.accept(Items.ENCHANTING_TABLE);
                        output.accept(Items.CHISELED_BOOKSHELF);
                        output.accept(ModItems.CREATIVE_BOOKSHELF_ITEM);
                        output.accept(Items.LAPIS_LAZULI);

                        for (Holder<Enchantment> enchantment : EnchantmentUtil.getAllEnchantmentsInRegistry(parameters.holders())) {
                            ItemStack stack = new ItemStack(ModItems.ANCIENT_BOOK);
                            EnchantmentUtil.setStoredEnchantment(stack, enchantment);
                            output.accept(stack);
                        }

                        output.accept(ModItems.ARCANE_MEMORIES_MUSIC_DISC);
                        output.accept(ModItems.BIBLIOCLASM_MUSIC_DISC);
                    })
                    .build()
    );

    private ModCreativeTab() {
    }

    public static void register() {
    }
}

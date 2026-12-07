package me.alfie.immersiveenchanting;

import me.alfie.alfinolib.networking.Networking;
import me.alfie.alfinolib.datapacks.client.ClientDatapackUpdatedEvent;
import me.alfie.immersiveenchanting.api.ApiPostEvents;
import me.alfie.immersiveenchanting.api.description.RegisterDescriptionLayoutEvent;
import me.alfie.immersiveenchanting.api.description.TooltipDescriptionExtensions;
import me.alfie.immersiveenchanting.client.EnchantingTableItemRenderer;
import me.alfie.immersiveenchanting.config.ClientConfig;
import me.alfie.immersiveenchanting.config.ServerConfig;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostDatapack;
import me.alfie.immersiveenchanting.gui.EnchantingTableScreen;
import me.alfie.immersiveenchanting.gui.ModMenus;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;

public class ImmersiveEnchantingClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientConfig.load();
        Networking.initClient();
        MenuScreens.register(ModMenus.ENCHANTING_TABLE_MENU, EnchantingTableScreen::new);
        BlockEntityRenderers.register(enchantingTableType(), EnchantingTableItemRenderer::new);
        ClientDatapackUpdatedEvent.EVENT.register(CostDatapack::resolveClientRegistry);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> ServerConfig.restoreLocalSettings());
        TooltipDescriptionExtensions.registerInternalTooltipDescriptions(
                new RegisterDescriptionLayoutEvent(TooltipDescriptionExtensions::register)
        );
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> ApiPostEvents.postRegisterTooltipDescriptionsEvent());
    }

    @SuppressWarnings("unchecked")
    private static BlockEntityType<EnchantingTableBlockEntity> enchantingTableType() {
        return (BlockEntityType<EnchantingTableBlockEntity>) (BlockEntityType<?>)
                BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.withDefaultNamespace("enchanting_table"));
    }
}

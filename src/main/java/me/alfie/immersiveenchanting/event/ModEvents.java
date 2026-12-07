package me.alfie.immersiveenchanting.event;

import me.alfie.alfinolib.datapacks.server.ServerDatapackUpdatedEvent;
import me.alfie.immersiveenchanting.command.ModCommands;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostDatapack;
import me.alfie.immersiveenchanting.datacomponent.ModDataComponents;
import me.alfie.immersiveenchanting.block.ModBlocks;
import me.alfie.immersiveenchanting.creativetab.ModCreativeTab;
import me.alfie.immersiveenchanting.gui.ModMenus;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.loot.FabricLootEvents;
import me.alfie.immersiveenchanting.networking.ModPackets;
import me.alfie.immersiveenchanting.networking.ServerConfigSyncPacket;
import me.alfie.immersiveenchanting.sound.ModSounds;
import me.alfie.immersiveenchanting.structure.ModStructureProcessors;
import me.alfie.alfinolib.networking.Networking;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public final class ModEvents {

    private ModEvents() {
    }

    public static void register() {
        ModBlocks.register();
        ModItems.register();
        ModSounds.register();
        ModCreativeTab.register();
        ModDataComponents.register();
        ModStructureProcessors.register();
        ModMenus.register();
        ModPackets.register();

        FabricLootEvents.register();
        ServerDatapackUpdatedEvent.EVENT.register(CostDatapack::resolveServerRegistry);
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                ModCommands.register(dispatcher));
        PlayerBlockBreakEvents.BEFORE.register(EnchantingTableBreakHandler::beforeBlockBreak);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                Networking.sendToClient(handler.player, ServerConfigSyncPacket.fromServerConfig()));
    }
}

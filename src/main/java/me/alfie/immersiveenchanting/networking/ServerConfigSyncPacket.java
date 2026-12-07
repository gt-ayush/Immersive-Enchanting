package me.alfie.immersiveenchanting.networking;

import me.alfie.alfinolib.networking.NetworkPacket;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.config.ServerConfig;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public record ServerConfigSyncPacket(
        boolean ancientBooksRequired,
        int bookshelfX,
        int bookshelfY,
        int bookshelfZ,
        boolean allowEnchantmentRemoval,
        boolean obfuscateLockedEnchantments,
        boolean disableEnchantedBookTrades,
        boolean replaceEnchantedBookLoot
) implements NetworkPacket<ServerConfigSyncPacket> {

    public static final Type<@NotNull ServerConfigSyncPacket> TYPE =
            new Type<>(new ResourceId(ImmersiveEnchanting.MODID, "server_config").mc());

    public static final StreamCodec<RegistryFriendlyByteBuf, ServerConfigSyncPacket> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public void encode(RegistryFriendlyByteBuf buffer, ServerConfigSyncPacket packet) {
            buffer.writeBoolean(packet.ancientBooksRequired);
            buffer.writeVarInt(packet.bookshelfX);
            buffer.writeVarInt(packet.bookshelfY);
            buffer.writeVarInt(packet.bookshelfZ);
            buffer.writeBoolean(packet.allowEnchantmentRemoval);
            buffer.writeBoolean(packet.obfuscateLockedEnchantments);
            buffer.writeBoolean(packet.disableEnchantedBookTrades);
            buffer.writeBoolean(packet.replaceEnchantedBookLoot);
        }

        @Override
        public ServerConfigSyncPacket decode(RegistryFriendlyByteBuf buffer) {
            return new ServerConfigSyncPacket(
                    buffer.readBoolean(),
                    buffer.readVarInt(),
                    buffer.readVarInt(),
                    buffer.readVarInt(),
                    buffer.readBoolean(),
                    buffer.readBoolean(),
                    buffer.readBoolean(),
                    buffer.readBoolean()
            );
        }
    };

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @Override
    public void exec(Player player) {
        ServerConfig.applySynchronizedSettings(
                ancientBooksRequired,
                bookshelfX,
                bookshelfY,
                bookshelfZ,
                allowEnchantmentRemoval,
                obfuscateLockedEnchantments,
                disableEnchantedBookTrades,
                replaceEnchantedBookLoot
                        ? ServerConfig.EnchantedBookLootMode.REPLACE
                        : ServerConfig.EnchantedBookLootMode.REMOVE
        );
    }

    public static ServerConfigSyncPacket fromServerConfig() {
        var bookshelfRadius = ServerConfig.getBookshelfSearchRadius();
        return new ServerConfigSyncPacket(
                ServerConfig.areAncientBooksRequired(),
                bookshelfRadius.x,
                bookshelfRadius.y,
                bookshelfRadius.z,
                ServerConfig.isEnchantmentRemovalAllowed(),
                ServerConfig.isObfuscateLockedEnchantments(),
                ServerConfig.areEnchantedBookTradesDisabled(),
                ServerConfig.isEnchantedBookLootMode(ServerConfig.EnchantedBookLootMode.REPLACE)
        );
    }
}

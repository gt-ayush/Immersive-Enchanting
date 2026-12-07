package me.alfie.immersiveenchanting.datacomponent;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModDataComponents {
    public static final DataComponentType<ReplicatedDataComponent> REPLICATED = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(ImmersiveEnchanting.MODID, "replicated"),
            DataComponentType.<ReplicatedDataComponent>builder()
                    .persistent(ReplicatedDataComponent.CODEC)
                    .networkSynchronized(ReplicatedDataComponent.STREAM_CODEC)
                    .build()
    );

    private ModDataComponents() {
    }

    public static void register() {
    }
}

package me.alfie.immersiveenchanting;

import me.alfie.alfinolib.datapacks.DatapackRegistry;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostDatapack;
import me.alfie.immersiveenchanting.datapack.mod_icons.ModIconsDatapack;
import me.alfie.immersiveenchanting.datapack.node_sounds.NodeSoundsDatapack;
import me.alfie.immersiveenchanting.event.ModEvents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ImmersiveEnchanting implements ModInitializer {
    public static final String MODID = "immersiveenchanting";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    @Override
    public void onInitialize() {
        ModEvents.register();

        DatapackRegistry.register(CostDatapack.DEFINITION, CostDatapack::new);
        DatapackRegistry.register(NodeSoundsDatapack.DEFINITION, NodeSoundsDatapack::new);
        DatapackRegistry.register(ModIconsDatapack.DEFINITION, ModIconsDatapack::new);
    }

    public static Component styleWithAltFont(Component component) {
        FontDescription altFont = new FontDescription.Resource(Identifier.withDefaultNamespace("alt"));
        return component.copy().withStyle(Style.EMPTY.withFont(altFont));
    }

    public static String getModName(String namespace) {
        String name = FabricLoader.getInstance().getModContainer(namespace)
                .map(container -> container.getMetadata().getName())
                .orElse(namespace);
        if (name == null || name.isEmpty()) return namespace;
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}

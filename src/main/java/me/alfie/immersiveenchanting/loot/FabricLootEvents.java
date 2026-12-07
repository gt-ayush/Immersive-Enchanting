package me.alfie.immersiveenchanting.loot;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import me.alfie.immersiveenchanting.config.ServerConfig;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostRegistry;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class FabricLootEvents {
    private static final Gson GSON = new Gson();
    private static final Identifier RULES_ID = Identifier.fromNamespaceAndPath(
            "immersiveenchanting", "loot_injections/rules.json");
    private static volatile Map<Identifier, List<Rule>> rulesByTable = Map.of();

    private FabricLootEvents() {
    }

    public static void register() {
        LootTableEvents.ALL_LOADED.register((resourceManager, lootRegistry) -> loadRules(resourceManager));
        LootTableEvents.MODIFY_DROPS.register(FabricLootEvents::modifyDrops);
    }

    private static void loadRules(ResourceManager resourceManager) {
        var resource = resourceManager.getResource(RULES_ID)
                .orElseThrow(() -> new IllegalStateException("Missing loot injection rules: " + RULES_ID));
        LootRules definitions;
        try (Reader reader = resource.openAsReader()) {
            definitions = GSON.fromJson(reader, LootRules.class);
        } catch (IOException | JsonParseException e) {
            throw new IllegalStateException("Could not read loot injection rules: " + RULES_ID, e);
        }
        if (definitions == null || definitions.rules == null) {
            throw new IllegalStateException("Invalid loot injection rules: " + RULES_ID);
        }

        Map<Identifier, List<Rule>> loaded = new HashMap<>();
        for (Rule rule : definitions.rules) {
            validate(rule);
            for (TableChance table : rule.tables) {
                Identifier tableId;
                try {
                    tableId = Identifier.parse(table.table);
                } catch (IllegalArgumentException e) {
                    throw new IllegalStateException("Invalid loot table ID in " + RULES_ID + ": " + table.table, e);
                }
                loaded.computeIfAbsent(tableId, ignored -> new ArrayList<>()).add(rule);
            }
        }
        Map<Identifier, List<Rule>> immutable = new HashMap<>();
        loaded.forEach((id, tableRules) -> immutable.put(id, List.copyOf(tableRules)));
        rulesByTable = Map.copyOf(immutable);
    }

    private static void validate(Rule rule) {
        if (rule == null || rule.mode == null || rule.tables == null || rule.tables.isEmpty()) {
            throw new IllegalStateException("Loot injection rule is missing required fields");
        }
        if (rule.minRolls < 0 || rule.maxRolls < rule.minRolls) {
            throw new IllegalStateException("Invalid loot injection roll range for mode " + rule.mode);
        }
        Mode.valueOf(rule.mode);
        if ((Mode.RANDOM_ENCHANTMENT_FROM_LIST.name().equals(rule.mode)
                || Mode.RANDOM_ENCHANTMENT_FROM_ENABLED_EXCEPT.name().equals(rule.mode))
                && (rule.enchantments == null || rule.enchantments.isEmpty())) {
            throw new IllegalStateException("Enchantment-filtered loot rule has no enchantments");
        }
        for (TableChance table : rule.tables) {
            if (table == null || table.table == null || !Float.isFinite(table.chance)
                    || table.chance < 0.0F || table.chance > 1.0F) {
                throw new IllegalStateException("Invalid loot table chance in rule " + rule.mode);
            }
        }
    }

    private static void modifyDrops(Holder<LootTable> table, LootContext context, List<ItemStack> drops) {
        ResourceKey<LootTable> key = table.unwrapKey().orElse(null);
        if (key == null) return;

        removeEnchantedBooks(drops);
        for (Rule rule : rulesByTable.getOrDefault(key.identifier(), List.of())) {
            for (TableChance tableChance : rule.tables) {
                if (!tableChance.table.equals(key.identifier().toString())
                        || context.getRandom().nextFloat() >= tableChance.chance) {
                    continue;
                }
                int rolls = context.getRandom().nextIntBetweenInclusive(rule.minRolls, rule.maxRolls);
                for (int i = 0; i < rolls; i++) {
                    Holder<Enchantment> enchantment = chooseEnchantment(rule, context);
                    if (enchantment != null) {
                        ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK);
                        EnchantmentUtil.setStoredEnchantment(ancientBook, enchantment);
                        drops.add(ancientBook);
                    }
                }
            }
        }
    }

    private static void removeEnchantedBooks(List<ItemStack> drops) {
        if (ServerConfig.isEnchantedBookLootMode(ServerConfig.EnchantedBookLootMode.REPLACE)) {
            List<ItemStack> replacements = new ArrayList<>();
            for (Iterator<ItemStack> iterator = drops.iterator(); iterator.hasNext();) {
                ItemStack stack = iterator.next();
                if (!stack.is(Items.ENCHANTED_BOOK)) continue;

                ItemEnchantments enchantments = stack.get(net.minecraft.core.component.DataComponents.STORED_ENCHANTMENTS);
                iterator.remove();
                if (enchantments == null) continue;

                for (Holder<Enchantment> enchantment : enchantments.keySet()) {
                    ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK);
                    EnchantmentUtil.setStoredEnchantment(ancientBook, enchantment);
                    replacements.add(ancientBook);
                }
            }
            drops.addAll(replacements);
        } else if (ServerConfig.isEnchantedBookLootMode(ServerConfig.EnchantedBookLootMode.REMOVE)) {
            drops.removeIf(stack -> stack.is(Items.ENCHANTED_BOOK));
        }
    }

    private static Holder<Enchantment> chooseEnchantment(Rule rule, LootContext context) {
        return switch (Mode.valueOf(rule.mode)) {
            case RANDOM_ENCHANTMENT_FROM_ENABLED ->
                    CostRegistry.server().getRandomEnchantment(context.getRandom());
            case RANDOM_ENCHANTMENT_FROM_ENABLED_EXCEPT -> {
                List<Holder<Enchantment>> available = new ArrayList<>(
                        CostRegistry.server().getAllEnabledEnchantmentHolders());
                for (String id : rule.enchantments) {
                    available.remove(resolveEnchantment(context, id));
                }
                yield available.isEmpty() ? null : available.get(context.getRandom().nextInt(available.size()));
            }
            case RANDOM_ENCHANTMENT_FROM_LIST ->
                    resolveEnchantment(context, rule.enchantments.get(context.getRandom().nextInt(rule.enchantments.size())));
        };
    }

    private static Holder<Enchantment> resolveEnchantment(LootContext context, String value) {
        Identifier id = Identifier.parse(value);
        ResourceKey<Enchantment> key = ResourceKey.create(Registries.ENCHANTMENT, id);
        return context.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                .get(key)
                .orElseThrow(() -> new IllegalStateException("Unknown enchantment in loot rules: " + id));
    }

    private enum Mode {
        RANDOM_ENCHANTMENT_FROM_ENABLED,
        RANDOM_ENCHANTMENT_FROM_ENABLED_EXCEPT,
        RANDOM_ENCHANTMENT_FROM_LIST
    }

    private record LootRules(List<Rule> rules) {
    }

    private record Rule(String mode, List<String> enchantments, int minRolls, int maxRolls, List<TableChance> tables) {
    }

    private record TableChance(String table, float chance) {
    }
}

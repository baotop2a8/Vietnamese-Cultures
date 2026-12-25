package com.giabao.vietnamesecultures;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.block.Blocks;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;

public class ModLootTableModifiers {
    public static void modifyLootTables() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            boolean isShortGrass = Blocks.SHORT_GRASS.getLootTableKey()
                    .map(grassKey -> grassKey.equals(key))
                    .orElse(false);
            boolean isTallGrass = Blocks.TALL_GRASS.getLootTableKey()
                    .map(grassKey -> grassKey.equals(key))
                    .orElse(false);

            if (source.isBuiltin() && (isShortGrass || isTallGrass)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.12f))
                        .with(ItemEntry.builder(ModItems.HAT_THOC))
                        .with(ItemEntry.builder(ModItems.HAT_CA_PHE_TUOI));
                tableBuilder.pool(poolBuilder);
            }
        });
    }
}

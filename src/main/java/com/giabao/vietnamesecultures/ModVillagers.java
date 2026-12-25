package com.giabao.vietnamesecultures;

import com.google.common.collect.ImmutableSet;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradedItem;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.poi.PointOfInterestType;

import java.util.Optional;

public class ModVillagers {
    public static final Identifier POI_ID = Identifier.of("vietnamese-cultures", "dau_bep_poi");
    public static final RegistryKey<PointOfInterestType> POI_KEY = RegistryKey.of(RegistryKeys.POINT_OF_INTEREST_TYPE, POI_ID);

    public static final Identifier PROFESSION_ID = Identifier.of("vietnamese-cultures", "dau_bep_viet");
    public static final RegistryKey<VillagerProfession> PROFESSION_KEY = RegistryKey.of(RegistryKeys.VILLAGER_PROFESSION, PROFESSION_ID);

    public static void initialize() {
        PointOfInterestHelper.register(POI_ID, 1, 1, ModBlocks.COI_XAY);

        Registry.register(
            Registries.VILLAGER_PROFESSION,
            PROFESSION_KEY,
            new VillagerProfession(
                Text.translatable("entity.minecraft.villager.vietnamese-cultures.dau_bep_viet"),
                entry -> entry.matchesKey(POI_KEY),
                entry -> entry.matchesKey(POI_KEY),
                ImmutableSet.of(),
                ImmutableSet.of(),
                SoundEvents.ENTITY_VILLAGER_WORK_FARMER
            )
        );

        TradeOfferHelper.registerVillagerOffers(PROFESSION_KEY, 1, factories -> {
            factories.add((world, entity, random) -> buyItem(ModItems.LUA_KHO, 16, 1, 16, 3));
            factories.add((world, entity, random) -> buyItem(ModItems.QUA_CA_PHE, 14, 1, 16, 3));
            factories.add((world, entity, random) -> buyItem(ModItems.LA_HANH, 14, 1, 16, 3));
            factories.add((world, entity, random) -> buyItem(ModItems.CU_TOI, 12, 1, 16, 3));
            factories.add((world, entity, random) -> sellItem(1, ModItems.TO_COM, 3, 12, 3));
            factories.add((world, entity, random) -> sellItem(1, ModItems.HAT_OT, 4, 12, 3));
            factories.add((world, entity, random) -> sellItem(1, ModItems.HAT_TIEU, 4, 12, 3));
        });

        TradeOfferHelper.registerVillagerOffers(PROFESSION_KEY, 2, factories -> {
            factories.add((world, entity, random) -> buyItem(ModItems.GAO, 12, 1, 16, 6));
            factories.add((world, entity, random) -> buyItem(ModItems.QUA_OT, 10, 1, 16, 6));
            factories.add((world, entity, random) -> buyItem(ModItems.CU_HANH_TIM, 10, 1, 16, 6));
            factories.add((world, entity, random) -> buyItem(ModItems.LA_HE, 12, 1, 16, 6));
            factories.add((world, entity, random) -> sellItem(1, ModItems.CA_PHE_DEN_NONG, 1, 12, 6));
            factories.add((world, entity, random) -> sellItem(2, ModItems.CA_PHE_DEN_DA, 1, 12, 6));
            factories.add((world, entity, random) -> sellItem(2, ModItems.BANH_MI_THIT_GA, 1, 12, 6));
        });

        TradeOfferHelper.registerVillagerOffers(PROFESSION_KEY, 3, factories -> {
            factories.add((world, entity, random) -> buyItem(ModItems.BOT_GAO, 10, 1, 16, 12));
            factories.add((world, entity, random) -> buyItem(ModItems.HAT_CA_PHE_RANG, 10, 1, 16, 12));
            factories.add((world, entity, random) -> buyItem(ModItems.HAT_TIEU, 10, 1, 16, 12));
            factories.add((world, entity, random) -> sellItem(3, ModItems.BANH_MI_THIT_HEO, 1, 12, 12));
            factories.add((world, entity, random) -> sellItem(3, ModItems.BANH_MI_THIT_BO, 1, 12, 12));
            factories.add((world, entity, random) -> sellItem(3, ModItems.CA_PHE_SUA_NONG, 1, 12, 12));
        });

        TradeOfferHelper.registerVillagerOffers(PROFESSION_KEY, 4, factories -> {
            factories.add((world, entity, random) -> buyItem(ModItems.BOT_CA_PHE, 8, 2, 12, 18));
            factories.add((world, entity, random) -> buyItem(ModItems.BOT_TIEU, 8, 2, 12, 18));
            factories.add((world, entity, random) -> sellItem(3, ModItems.CA_PHE_SUA_DA, 1, 12, 18));
            factories.add((world, entity, random) -> sellItem(4, ModItems.COM_THIT_HEO, 1, 12, 18));
            factories.add((world, entity, random) -> sellItem(4, ModItems.COM_THIT_GA, 1, 12, 18));
            factories.add((world, entity, random) -> sellItem(4, ModItems.PHO_GA, 1, 12, 18));
            factories.add((world, entity, random) -> sellItem(4, ModItems.BUN_GA, 1, 12, 18));
        });

        TradeOfferHelper.registerVillagerOffers(PROFESSION_KEY, 5, factories -> {
            factories.add((world, entity, random) -> sellItem(5, ModItems.PHO_BO, 1, 8, 30));
            factories.add((world, entity, random) -> sellItem(5, ModItems.BUN_BO, 1, 8, 30));
            factories.add((world, entity, random) -> sellItem(5, ModItems.COM_THIT_BO, 1, 8, 30));
            factories.add((world, entity, random) -> sellItem(4, ModItems.PHO_HEO, 1, 8, 30));
            factories.add((world, entity, random) -> sellItem(4, ModItems.BUN_THIT_HEO, 1, 8, 30));
        });
    }

    private static TradeOffer buyItem(Item item, int count, int emeralds, int maxUses, int xp) {
        return new TradeOffer(new TradedItem(item, count), Optional.empty(), new ItemStack(Items.EMERALD, emeralds), maxUses, xp, 0.05f);
    }

    private static TradeOffer sellItem(int emeralds, Item item, int count, int maxUses, int xp) {
        return new TradeOffer(new TradedItem(Items.EMERALD, emeralds), Optional.empty(), new ItemStack(item, count), maxUses, xp, 0.05f);
    }
}

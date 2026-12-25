package com.giabao.vietnamesecultures;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.component.type.*;
import net.minecraft.entity.effect.*;
import com.giabao.vietnamesecultures.item.*;
import net.minecraft.item.*;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.consume.*;
import net.minecraft.registry.*;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.function.Function;

public class ModItems {
    public static final Item HAT_THOC = register("hat_thoc", s -> new BlockItem(ModBlocks.LUA_NUOC, s));
    public static final Item LUA_TUOI = register("lua_tuoi", Item::new);
    public static final Item LUA_KHO = register("lua_kho", Item::new);
    public static final Item GAO = register("gao", Item::new);
    public static final Item BOT_GAO = register("bot_gao", Item::new);
    public static final Item SOI_PHO = register("soi_pho", Item::new);
    public static final Item SOI_BUN = register("soi_bun", Item::new);
    public static final Item HAT_CA_PHE_TUOI = register("hat_ca_phe_tuoi", s -> new BlockItem(ModBlocks.CAY_CA_PHE, s));
    public static final Item QUA_CA_PHE = register("qua_ca_phe", Item::new);
    public static final Item HAT_CA_PHE_RANG = register("hat_ca_phe_rang", Item::new);
    public static final Item BOT_CA_PHE = register("bot_ca_phe", Item::new);
    public static final Item CO_VIET_NAM = register("co_viet_nam", Item::new);

    // VŨ KHÍ TUỔI THƠ & TRANG PHỤC TRUYỀN THỐNG
    public static final Item DEP_TO_ONG = register("dep_to_ong", s -> new DepToOngItem(s.armor(ModArmorMaterials.DEP_TO_ONG, EquipmentType.BOOTS).sword(ToolMaterial.IRON, 3.0f, -2.0f)));
    public static final Item CHOI_LONG_GA = register("choi_long_ga", s -> new ChoiLongGaItem(s.sword(ToolMaterial.WOOD, 2.0f, -1.2f)));
    public static final Item NON_LA = register("non_la", s -> new Item(s.armor(ModArmorMaterials.NON_LA, EquipmentType.HELMET)));
    public static final Item AO_DAI_TRANG = register("ao_dai_trang", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_TRANG, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_CAM = register("ao_dai_cam", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_CAM, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_DO_TUOI = register("ao_dai_do_tuoi", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_DO_TUOI, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_XANH_NUOC_BIEN_NHAT = register("ao_dai_xanh_nuoc_bien_nhat", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_XANH_NUOC_BIEN_NHAT, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_VANG = register("ao_dai_vang", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_VANG, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_XANH_LA_MA = register("ao_dai_xanh_la_ma", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_XANH_LA_MA, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_HONG = register("ao_dai_hong", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_HONG, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_XAM = register("ao_dai_xam", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_XAM, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_XAM_NHAT = register("ao_dai_xam_nhat", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_XAM_NHAT, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_LUC_LAM = register("ao_dai_luc_lam", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_LUC_LAM, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_TIM = register("ao_dai_tim", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_TIM, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_XANH_NUOC_BIEN = register("ao_dai_xanh_nuoc_bien", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_XANH_NUOC_BIEN, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_NAU = register("ao_dai_nau", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_NAU, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_XANH_LA = register("ao_dai_xanh_la", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_XANH_LA, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_DO = register("ao_dai_do", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_DO, EquipmentType.CHESTPLATE)));
    public static final Item AO_DAI_DEN = register("ao_dai_den", s -> new Item(s.armor(ModArmorMaterials.AO_DAI_DEN, EquipmentType.CHESTPLATE)));






    // TRỌN BỘ 6 GIA VỊ (TIÊU, ỚT, TỎI, HÀNH LÁ, HÀNH TÍM, HẸ)
    public static final Item HAT_TIEU = register("hat_tieu", s -> new BlockItem(ModBlocks.CAY_TIEU, s));
    public static final Item BOT_TIEU = register("bot_tieu", Item::new);
    public static final Item HAT_OT = register("hat_ot", s -> new BlockItem(ModBlocks.CAY_OT, s));
    public static final Item QUA_OT = registerFood("qua_ot", 2, 0.3f, List.of(
        new StatusEffectInstance(StatusEffects.SPEED, 200, 0)
    ));
    public static final Item CU_TOI = register("cu_toi", s -> new BlockItem(ModBlocks.CAY_TOI, s.food(
        new FoodComponent.Builder().nutrition(2).saturationModifier(0.3f).build(),
        ConsumableComponent.builder().consumeSeconds(1.4f).useAction(UseAction.EAT).sound(SoundEvents.ENTITY_GENERIC_EAT).consumeEffect(new ApplyEffectsConsumeEffect(List.of(new StatusEffectInstance(StatusEffects.RESISTANCE, 200, 0)))).build()
    )));
    public static final Item HAT_HANH = register("hat_hanh", s -> new BlockItem(ModBlocks.CAY_HANH_LA, s));
    public static final Item LA_HANH = registerFood("la_hanh", 2, 0.3f, List.of());
    public static final Item CU_HANH_TIM = register("cu_hanh_tim", s -> new BlockItem(ModBlocks.CAY_HANH_TIM, s.food(
        new FoodComponent.Builder().nutrition(2).saturationModifier(0.3f).build(),
        ConsumableComponent.builder().consumeSeconds(1.4f).useAction(UseAction.EAT).sound(SoundEvents.ENTITY_GENERIC_EAT).build()
    )));
    public static final Item HAT_HE = register("hat_he", s -> new BlockItem(ModBlocks.CAY_HE, s));
    public static final Item LA_HE = registerFood("la_he", 2, 0.3f, List.of());

    // TÔ GẠO -> TÔ CƠM -> 3 MÓN CƠM THỊT
    public static final Item TO_GAO = register("to_gao", s -> new Item(s.maxCount(16)));
    public static final Item TO_COM = registerBowlFood("to_com", 6, 0.6f, List.of());
    public static final Item COM_THIT_HEO = registerBowlFood("com_thit_heo", 14, 0.9f, List.of(
        new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.SATURATION, 160, 0)));
    public static final Item COM_THIT_BO = registerBowlFood("com_thit_bo", 15, 0.95f, List.of(
        new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1), new StatusEffectInstance(StatusEffects.STRENGTH, 500, 0)));
    public static final Item COM_THIT_GA = registerBowlFood("com_thit_ga", 13, 0.85f, List.of(
        new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.SPEED, 500, 0)));

    // 4 LOẠI CÀ PHÊ
    public static final Item CA_PHE_DEN_NONG = registerDrink("ca_phe_den_nong", 3, List.of(
        new StatusEffectInstance(StatusEffects.SPEED, 600, 0), new StatusEffectInstance(StatusEffects.HASTE, 600, 0)));
    public static final Item CA_PHE_DEN_DA = registerDrink("ca_phe_den_da", 3, List.of(
        new StatusEffectInstance(StatusEffects.SPEED, 900, 1), new StatusEffectInstance(StatusEffects.HASTE, 900, 0)));
    public static final Item CA_PHE_SUA_NONG = registerDrink("ca_phe_sua_nong", 4, List.of(
        new StatusEffectInstance(StatusEffects.SPEED, 900, 0), new StatusEffectInstance(StatusEffects.HASTE, 900, 0), new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0)));
    public static final Item CA_PHE_SUA_DA = registerDrink("ca_phe_sua_da", 4, List.of(
        new StatusEffectInstance(StatusEffects.SPEED, 1200, 1), new StatusEffectInstance(StatusEffects.HASTE, 900, 1), new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0)));

    public static final Item BANH_MI_THIT_HEO = registerFood("banh_mi_thit_heo", 11, 0.85f, List.of(
        new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.SATURATION, 120, 0)));
    public static final Item BANH_MI_THIT_BO = registerFood("banh_mi_thit_bo", 12, 0.9f, List.of(
        new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.STRENGTH, 400, 0)));
    public static final Item BANH_MI_THIT_GA = registerFood("banh_mi_thit_ga", 10, 0.8f, List.of(
        new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.SPEED, 400, 0)));

    public static final Item PHO_BO = registerBowlFood("pho_bo", 14, 0.9f, List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1), new StatusEffectInstance(StatusEffects.ABSORPTION, 600, 0)));
    public static final Item PHO_GA = registerBowlFood("pho_ga", 12, 0.85f, List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.JUMP_BOOST, 600, 0)));
    public static final Item PHO_HEO = registerBowlFood("pho_heo", 13, 0.85f, List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), new StatusEffectInstance(StatusEffects.RESISTANCE, 400, 0)));
    public static final Item BUN_BO = registerBowlFood("bun_bo", 14, 0.9f, List.of(new StatusEffectInstance(StatusEffects.STRENGTH, 500, 0), new StatusEffectInstance(StatusEffects.REGENERATION, 80, 0)));
    public static final Item BUN_GA = registerBowlFood("bun_ga", 12, 0.85f, List.of(new StatusEffectInstance(StatusEffects.SPEED, 600, 0), new StatusEffectInstance(StatusEffects.REGENERATION, 80, 0)));
    public static final Item BUN_THIT_HEO = registerBowlFood("bun_thit_heo", 13, 0.9f, List.of(new StatusEffectInstance(StatusEffects.SATURATION, 200, 0), new StatusEffectInstance(StatusEffects.REGENERATION, 80, 0)));

    private static Item registerDrink(String name, int hunger, List<StatusEffectInstance> effects) {
        return register(name, s -> new Item(s.maxCount(16).food(
            new FoodComponent.Builder().nutrition(hunger).saturationModifier(0.6f).alwaysEdible().build(),
            ConsumableComponent.builder().consumeSeconds(1.6f).useAction(UseAction.DRINK).sound(SoundEvents.ENTITY_GENERIC_DRINK).consumeEffect(new ApplyEffectsConsumeEffect(effects)).build())));
    }
    private static Item registerFood(String name, int hunger, float sat, List<StatusEffectInstance> effects) {
        return register(name, s -> new Item(s.food(
            new FoodComponent.Builder().nutrition(hunger).saturationModifier(sat).build(),
            ConsumableComponent.builder().consumeSeconds(1.6f).useAction(UseAction.EAT).sound(SoundEvents.ENTITY_GENERIC_EAT).consumeEffect(new ApplyEffectsConsumeEffect(effects)).build())));
    }
    private static Item registerBowlFood(String name, int hunger, float sat, List<StatusEffectInstance> effects) {
        return register(name, s -> new Item(s.maxCount(16).useRemainder(Items.BOWL).food(
            new FoodComponent.Builder().nutrition(hunger).saturationModifier(sat).build(),
            ConsumableComponent.builder().consumeSeconds(1.8f).useAction(UseAction.EAT).sound(SoundEvents.ENTITY_GENERIC_EAT).consumeEffect(new ApplyEffectsConsumeEffect(effects)).build())));
    }
    private static final RegistryKey<ItemGroup> GROUP_KEY = RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of("vietnamese-cultures", "vietnam_group"));
    private static final ItemGroup GROUP = FabricItemGroup.builder().icon(() -> new ItemStack(CO_VIET_NAM)).displayName(Text.translatable("itemGroup.vietnamese-cultures.vietnam_group")).entries((ctx, e) -> {
        e.add(HAT_THOC); e.add(LUA_TUOI); e.add(LUA_KHO); e.add(ModBlocks.SAN_PHOI); e.add(ModBlocks.COI_GIA_GAO); e.add(ModBlocks.COI_XAY);
        e.add(GAO); e.add(TO_GAO); e.add(TO_COM); e.add(COM_THIT_HEO); e.add(COM_THIT_BO); e.add(COM_THIT_GA);
        e.add(BOT_GAO); e.add(SOI_PHO); e.add(SOI_BUN); e.add(HAT_CA_PHE_TUOI); e.add(QUA_CA_PHE); e.add(HAT_CA_PHE_RANG); e.add(BOT_CA_PHE);
        e.add(HAT_TIEU); e.add(BOT_TIEU); e.add(HAT_OT); e.add(QUA_OT); e.add(CU_TOI); e.add(HAT_HANH); e.add(LA_HANH); e.add(CU_HANH_TIM); e.add(HAT_HE); e.add(LA_HE);
        e.add(CA_PHE_DEN_NONG); e.add(CA_PHE_DEN_DA); e.add(CA_PHE_SUA_NONG); e.add(CA_PHE_SUA_DA);
        e.add(BANH_MI_THIT_HEO); e.add(BANH_MI_THIT_BO); e.add(BANH_MI_THIT_GA); e.add(PHO_BO); e.add(PHO_GA); e.add(PHO_HEO); e.add(BUN_BO); e.add(BUN_GA); e.add(BUN_THIT_HEO);
        e.add(DEP_TO_ONG); e.add(CHOI_LONG_GA); e.add(NON_LA);
        e.add(AO_DAI_TRANG); e.add(AO_DAI_CAM); e.add(AO_DAI_DO_TUOI); e.add(AO_DAI_XANH_NUOC_BIEN_NHAT); e.add(AO_DAI_VANG); e.add(AO_DAI_XANH_LA_MA); e.add(AO_DAI_HONG); e.add(AO_DAI_XAM); e.add(AO_DAI_XAM_NHAT); e.add(AO_DAI_LUC_LAM); e.add(AO_DAI_TIM); e.add(AO_DAI_XANH_NUOC_BIEN); e.add(AO_DAI_NAU); e.add(AO_DAI_XANH_LA); e.add(AO_DAI_DO); e.add(AO_DAI_DEN); }).build();
    private static Item register(String name, Function<Item.Settings, Item> factory) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of("vietnamese-cultures", name));
        return Registry.register(Registries.ITEM, key, factory.apply(new Item.Settings().registryKey(key)));
    }
    public static void initialize() { Registry.register(Registries.ITEM_GROUP, GROUP_KEY, GROUP); }
}

package com.giabao.vietnamesecultures.item;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import java.util.Map;

public class ModArmorMaterials {
    private static ArmorMaterial makeMat(String assetName) {
        RegistryKey<EquipmentAsset> key = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of("vietnamese-cultures", assetName));
        return new ArmorMaterial(
            15,
            Map.of(EquipmentType.HELMET, 2, EquipmentType.CHESTPLATE, 6, EquipmentType.LEGGINGS, 5, EquipmentType.BOOTS, 2),
            12,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            0.0f, 0.0f,
            ItemTags.WOOL,
            key
        );
    }

    public static final ArmorMaterial NON_LA = makeMat("non_la");
    public static final ArmorMaterial DEP_TO_ONG = makeMat("dep_to_ong");
    public static final ArmorMaterial AO_DAI_TRANG = makeMat("ao_dai_trang");
    public static final ArmorMaterial AO_DAI_CAM = makeMat("ao_dai_cam");
    public static final ArmorMaterial AO_DAI_DO_TUOI = makeMat("ao_dai_do_tuoi");
    public static final ArmorMaterial AO_DAI_XANH_NUOC_BIEN_NHAT = makeMat("ao_dai_xanh_nuoc_bien_nhat");
    public static final ArmorMaterial AO_DAI_VANG = makeMat("ao_dai_vang");
    public static final ArmorMaterial AO_DAI_XANH_LA_MA = makeMat("ao_dai_xanh_la_ma");
    public static final ArmorMaterial AO_DAI_HONG = makeMat("ao_dai_hong");
    public static final ArmorMaterial AO_DAI_XAM = makeMat("ao_dai_xam");
    public static final ArmorMaterial AO_DAI_XAM_NHAT = makeMat("ao_dai_xam_nhat");
    public static final ArmorMaterial AO_DAI_LUC_LAM = makeMat("ao_dai_luc_lam");
    public static final ArmorMaterial AO_DAI_TIM = makeMat("ao_dai_tim");
    public static final ArmorMaterial AO_DAI_XANH_NUOC_BIEN = makeMat("ao_dai_xanh_nuoc_bien");
    public static final ArmorMaterial AO_DAI_NAU = makeMat("ao_dai_nau");
    public static final ArmorMaterial AO_DAI_XANH_LA = makeMat("ao_dai_xanh_la");
    public static final ArmorMaterial AO_DAI_DO = makeMat("ao_dai_do");
    public static final ArmorMaterial AO_DAI_DEN = makeMat("ao_dai_den");
}

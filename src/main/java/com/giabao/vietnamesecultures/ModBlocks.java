package com.giabao.vietnamesecultures;

import com.giabao.vietnamesecultures.block.*;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.*;
import net.minecraft.registry.*;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class ModBlocks {
    public static final Block LUA_NUOC = registerBlockOnly("lua_nuoc", s -> new LuaNuocBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_CA_PHE = registerBlockOnly("cay_ca_phe", s -> new CayCaPheBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_TIEU = registerBlockOnly("cay_tieu", s -> new CayTieuBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_OT = registerBlockOnly("cay_ot", s -> new CayOtBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_TOI = registerBlockOnly("cay_toi", s -> new CayToiBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_HANH_LA = registerBlockOnly("cay_hanh_la", s -> new CayHanhLaBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_HANH_TIM = registerBlockOnly("cay_hanh_tim", s -> new CayHanhTimBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));
    public static final Block CAY_HE = registerBlockOnly("cay_he", s -> new CayHeBlock(s.mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block SAN_PHOI = registerWithItem("san_phoi", s -> new SanPhoiBlock(s.strength(0.5f).sounds(BlockSoundGroup.BAMBOO)));
    public static final Block COI_GIA_GAO = registerWithItem("coi_gia_gao", s -> new CoiGiaGaoBlock(s.strength(1.5f).sounds(BlockSoundGroup.WOOD)));
    public static final Block COI_XAY = registerWithItem("coi_xay", s -> new CoiXayBlock(s.strength(2.0f).sounds(BlockSoundGroup.STONE)));

    private static Block registerBlockOnly(String name, Function<AbstractBlock.Settings, Block> factory) {
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of("vietnamese-cultures", name));
        return Registry.register(Registries.BLOCK, key, factory.apply(AbstractBlock.Settings.create().registryKey(key)));
    }
    private static Block registerWithItem(String name, Function<AbstractBlock.Settings, Block> factory) {
        Block block = registerBlockOnly(name, factory);
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of("vietnamese-cultures", name));
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey()));
        return block;
    }
    public static void initialize() {}
}

package com.giabao.vietnamesecultures;

import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.LanternBlock;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.BedPart;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.village.VillagerData;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

public class ModStructures {

    public static boolean isStallBiome(RegistryEntry<Biome> biome) {
        return biome.matchesKey(BiomeKeys.PLAINS)
            || biome.matchesKey(BiomeKeys.SUNFLOWER_PLAINS)
            || biome.matchesKey(BiomeKeys.MEADOW)
            || biome.matchesKey(BiomeKeys.FOREST)
            || biome.matchesKey(BiomeKeys.BIRCH_FOREST)
            || biome.matchesKey(BiomeKeys.SAVANNA);
    }

    public static boolean tryBuildVietnameseFoodStall(ServerWorld world, int cx, int cz, Random random) {
        int baseY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, cx, cz);
        if (baseY <= world.getSeaLevel()) return false;

        int minH = baseY, maxH = baseY;
        for (int dx = -2; dx <= 2; dx += 4) {
            for (int dz = -2; dz <= 2; dz += 4) {
                int h = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, cx + dx, cz + dz);
                BlockPos groundPos = new BlockPos(cx + dx, h - 1, cz + dz);
                if (!world.getBlockState(groundPos).isSolidBlock(world, groundPos)) return false;
                minH = Math.min(minH, h);
                maxH = Math.max(maxH, h);
            }
        }
        if (maxH - minH > 2) return false;

        // 1. Nền móng & Sàn gỗ/đá cuội 5x5
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                for (int dy = -3; dy <= -2; dy++) {
                    BlockPos p = new BlockPos(cx + dx, baseY + dy, cz + dz);
                    if (world.getBlockState(p).isAir() || !world.getFluidState(p).isEmpty()) {
                        world.setBlockState(p, Blocks.COBBLESTONE.getDefaultState(), Block.NOTIFY_LISTENERS);
                    }
                }
                boolean isBorder = Math.abs(dx) == 2 || Math.abs(dz) == 2;
                Block floorBlock = isBorder ? Blocks.COBBLESTONE : Blocks.OAK_PLANKS;
                world.setBlockState(new BlockPos(cx + dx, baseY - 1, cz + dz), floorBlock.getDefaultState(), Block.NOTIFY_LISTENERS);

                for (int dy = 0; dy <= 4; dy++) {
                    world.setBlockState(new BlockPos(cx + dx, baseY + dy, cz + dz), Blocks.AIR.getDefaultState(), Block.NOTIFY_LISTENERS);
                }
            }
        }

        // 2. Hàng rào tre quây kín chu vi + Cổng rào tre mặt trước
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (Math.abs(dx) == 2 || Math.abs(dz) == 2) {
                    if (dx == 0 && dz == 2) {
                        world.setBlockState(
                            new BlockPos(cx + dx, baseY, cz + dz),
                            Blocks.BAMBOO_FENCE_GATE.getDefaultState().with(FenceGateBlock.FACING, Direction.SOUTH),
                            Block.NOTIFY_LISTENERS
                        );
                    } else {
                        world.setBlockState(new BlockPos(cx + dx, baseY, cz + dz), Blocks.BAMBOO_FENCE.getDefaultState(), Block.NOTIFY_LISTENERS);
                    }
                }
            }
        }

        // 4 cột trụ góc cao 3 ô đỡ mái
        int[][] corners = {{-2, -2}, {-2, 2}, {2, -2}, {2, 2}};
        for (int[] c : corners) {
            for (int dy = 1; dy <= 2; dy++) {
                world.setBlockState(new BlockPos(cx + c[0], baseY + dy, cz + c[1]), Blocks.BAMBOO_FENCE.getDefaultState(), Block.NOTIFY_LISTENERS);
            }
        }

        // 3. Mái tre & Đèn lồng
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                boolean isOuter = Math.abs(dx) == 2 || Math.abs(dz) == 2;
                Block roofBlock = isOuter ? Blocks.BAMBOO_SLAB : Blocks.BAMBOO_PLANKS;
                world.setBlockState(new BlockPos(cx + dx, baseY + 3, cz + dz), roofBlock.getDefaultState(), Block.NOTIFY_LISTENERS);
            }
        }
        world.setBlockState(new BlockPos(cx, baseY + 4, cz), Blocks.BAMBOO_SLAB.getDefaultState(), Block.NOTIFY_LISTENERS);
        world.setBlockState(new BlockPos(cx, baseY + 2, cz), Blocks.LANTERN.getDefaultState().with(LanternBlock.HANGING, true), Block.NOTIFY_LISTENERS);

        // 4. Bày biện dụng cụ chế biến Việt Nam ở hàng sau (dz = -1)
        world.setBlockState(new BlockPos(cx - 1, baseY, cz - 1), ModBlocks.COI_GIA_GAO.getDefaultState(), Block.NOTIFY_LISTENERS);
        world.setBlockState(new BlockPos(cx, baseY, cz - 1), ModBlocks.COI_XAY.getDefaultState(), Block.NOTIFY_LISTENERS);
        world.setBlockState(new BlockPos(cx + 1, baseY, cz - 1), ModBlocks.SAN_PHOI.getDefaultState(), Block.NOTIFY_LISTENERS);

        // Đặt Giường đỏ (2 ô) dọc bên trái (dx = -1, dz = 0 và dz = 1)
        BlockPos bedFootPos = new BlockPos(cx - 1, baseY, cz + 1);
        BlockPos bedHeadPos = new BlockPos(cx - 1, baseY, cz);
        world.setBlockState(bedFootPos, Blocks.RED_BED.getDefaultState().with(BedBlock.FACING, Direction.NORTH).with(BedBlock.PART, BedPart.FOOT), Block.NOTIFY_LISTENERS);
        world.setBlockState(bedHeadPos, Blocks.RED_BED.getDefaultState().with(BedBlock.FACING, Direction.NORTH).with(BedBlock.PART, BedPart.HEAD), Block.NOTIFY_LISTENERS);

        // Đặt Lò nung thường (FURNACE) & Thùng tiếp tế (BARREL) bên phải (không dùng SMOKER để tránh nhận nhầm nghề Thợ giết mổ)
        world.setBlockState(new BlockPos(cx + 1, baseY, cz), Blocks.FURNACE.getDefaultState(), Block.NOTIFY_LISTENERS);
        BlockPos barrelPos = new BlockPos(cx + 1, baseY, cz + 1);
        world.setBlockState(barrelPos, Blocks.BARREL.getDefaultState(), Block.NOTIFY_LISTENERS);
        BlockEntity be = world.getBlockEntity(barrelPos);
        if (be instanceof BarrelBlockEntity barrel) {
            barrel.setStack(0, new ItemStack(ModItems.CA_PHE_SUA_DA, 2));
            barrel.setStack(1, new ItemStack(ModItems.BANH_MI_THIT_HEO, 2));
            barrel.setStack(2, new ItemStack(ModItems.HAT_THOC, 4 + random.nextInt(5)));
            barrel.setStack(3, new ItemStack(Items.EMERALD, 1 + random.nextInt(3)));
        }

        // 5. Triệu hồi chủ quán và gán cứng nghề Đầu Bếp Việt Nam ngay lập tức
        VillagerEntity chef = EntityType.VILLAGER.create(world, SpawnReason.STRUCTURE);
        if (chef != null) {
            chef.refreshPositionAndAngles(cx + 0.5, baseY, cz + 0.5, 0.0f, 0.0f);
            chef.setBaby(false);
            chef.setPersistent();
            Registries.VILLAGER_PROFESSION.getOptional(ModVillagers.PROFESSION_KEY).ifPresent(profEntry -> {
                VillagerData data = chef.getVillagerData().withProfession(profEntry);
                chef.setVillagerData(data);
            });
            world.spawnEntity(chef);
        }

        return true;
    }
}

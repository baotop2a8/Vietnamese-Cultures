package com.giabao.vietnamesecultures;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.chunk.WorldChunk;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ModWorldGen {
    private static final Queue<ChunkPos> PENDING_CHUNKS = new ConcurrentLinkedQueue<>();
    private static final Set<Long> QUEUED_CHUNKS = ConcurrentHashMap.newKeySet();

    public static void initialize() {
        ServerChunkEvents.CHUNK_LOAD.register((ServerWorld world, WorldChunk chunk) -> {
            ChunkPos chunkPos = chunk.getPos();
            if (world.getRegistryKey() == ServerWorld.OVERWORLD && QUEUED_CHUNKS.add(chunkPos.toLong())) {
                PENDING_CHUNKS.add(chunkPos);
            }
        });

        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            PENDING_CHUNKS.clear();
            QUEUED_CHUNKS.clear();
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            ServerWorld world = server.getOverworld();
            if (world == null) return;

            int processed = 0;
            while (!PENDING_CHUNKS.isEmpty() && processed < 10) {
                ChunkPos cp = PENDING_CHUNKS.poll();
                if (cp == null) continue;
                QUEUED_CHUNKS.remove(cp.toLong());
                if (!world.isChunkLoaded(cp.x, cp.z)) continue;
                processed++;

                GeneratedChunkState generatedChunks = GeneratedChunkState.get(world);
                if (!generatedChunks.markProcessed(cp)) continue;

                long seed = world.getSeed() ^ (cp.x * 341873128712L + cp.z * 132897987541L);
                Random random = Random.create(seed);

                int centerX = cp.getStartX() + 8;
                int centerZ = cp.getStartZ() + 8;
                int topY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, centerX, centerZ);
                RegistryEntry<Biome> biome = world.getBiome(new BlockPos(centerX, topY, centerZ));

                // 1. Dựng Chòi Ẩm Thực Việt Nam (~1.5% mỗi chunk bằng phẳng)
                if (random.nextInt(65) == 0
                        && ModStructures.isStallBiome(biome)) {
                    if (ModStructures.tryBuildVietnameseFoodStall(world, centerX, centerZ, random)) {
                        continue;
                    }
                }

                // 2. Mọc khóm cây gia vị/nông sản hoang dã
                if (random.nextFloat() > 0.18f) continue;

                int cropX = cp.getStartX() + random.nextInt(16);
                int cropZ = cp.getStartZ() + random.nextInt(16);
                int cropY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, cropX, cropZ);
                Block chosenCrop = pickCropForBiome(world.getBiome(new BlockPos(cropX, cropY, cropZ)), random);
                if (chosenCrop == null) continue;

                int count = 3 + random.nextInt(4);
                for (int i = 0; i < count; i++) {
                    int x = cropX + random.nextInt(5) - 2;
                    int z = cropZ + random.nextInt(5) - 2;
                    int y = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);
                    BlockPos pos = new BlockPos(x, y, z);
                    BlockPos below = pos.down();

                    if (world.getBlockState(pos).isAir() && world.getBlockState(below).isOf(Blocks.GRASS_BLOCK)) {
                        if (chosenCrop == ModBlocks.LUA_NUOC && !isNearWater(world, below)) {
                            continue;
                        }
                        BlockState state = chosenCrop.getDefaultState();
                        if (state.contains(Properties.AGE_7)) {
                            state = state.with(Properties.AGE_7, 7);
                        }
                        world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
                    }
                }
            }
        });
    }

    private static boolean isNearWater(ServerWorld world, BlockPos groundPos) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (world.getBlockState(groundPos.add(dx, 0, dz)).isOf(Blocks.WATER)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static Block pickCropForBiome(RegistryEntry<Biome> biome, Random random) {
        List<Block> candidates = new ArrayList<>();

        if (biome.matchesKey(BiomeKeys.SWAMP) || biome.matchesKey(BiomeKeys.MANGROVE_SWAMP) || biome.matchesKey(BiomeKeys.RIVER)) {
            candidates.add(ModBlocks.LUA_NUOC);
        }
        if (biome.matchesKey(BiomeKeys.JUNGLE) || biome.matchesKey(BiomeKeys.SPARSE_JUNGLE) || biome.matchesKey(BiomeKeys.BAMBOO_JUNGLE)) {
            candidates.add(ModBlocks.CAY_CA_PHE);
            candidates.add(ModBlocks.CAY_TIEU);
            candidates.add(ModBlocks.CAY_OT);
        }
        if (biome.matchesKey(BiomeKeys.MEADOW) || biome.matchesKey(BiomeKeys.WINDSWEPT_HILLS) || biome.matchesKey(BiomeKeys.WINDSWEPT_FOREST)) {
            candidates.add(ModBlocks.CAY_CA_PHE);
            candidates.add(ModBlocks.CAY_TOI);
            candidates.add(ModBlocks.CAY_HANH_TIM);
        }
        if (biome.matchesKey(BiomeKeys.FOREST) || biome.matchesKey(BiomeKeys.BIRCH_FOREST) || biome.matchesKey(BiomeKeys.SAVANNA)) {
            candidates.add(ModBlocks.CAY_TIEU);
            candidates.add(ModBlocks.CAY_OT);
            candidates.add(ModBlocks.CAY_HE);
        }
        if (biome.matchesKey(BiomeKeys.PLAINS) || biome.matchesKey(BiomeKeys.SUNFLOWER_PLAINS)) {
            candidates.add(ModBlocks.CAY_HANH_LA);
            candidates.add(ModBlocks.CAY_HANH_TIM);
            candidates.add(ModBlocks.CAY_TOI);
            candidates.add(ModBlocks.CAY_HE);
            candidates.add(ModBlocks.CAY_OT);
        }

        if (candidates.isEmpty()) return null;
        return candidates.get(random.nextInt(candidates.size()));
    }

    private static final class GeneratedChunkState extends PersistentState {
        private static final Codec<GeneratedChunkState> CODEC = Codec.LONG.listOf()
                .fieldOf("processed_chunks")
                .codec()
                .xmap(GeneratedChunkState::new, state -> state.processedChunks.stream().sorted().toList());
        private static final PersistentStateType<GeneratedChunkState> TYPE = new PersistentStateType<>(
                "vietnamese_cultures_processed_chunks",
                GeneratedChunkState::new,
                CODEC,
                null
        );

        private final Set<Long> processedChunks = new HashSet<>();

        private GeneratedChunkState() {
        }

        private GeneratedChunkState(List<Long> processedChunks) {
            this.processedChunks.addAll(processedChunks);
        }

        private static GeneratedChunkState get(ServerWorld world) {
            return world.getPersistentStateManager().getOrCreate(TYPE);
        }

        private boolean markProcessed(ChunkPos chunkPos) {
            if (processedChunks.add(chunkPos.toLong())) {
                markDirty();
                return true;
            }
            return false;
        }
    }
}

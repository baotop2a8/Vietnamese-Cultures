package com.giabao.vietnamesecultures.block;

import com.giabao.vietnamesecultures.ModItems;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class SanPhoiBlock extends Block {
    public static final IntProperty TRANG_THAI = IntProperty.of("trang_thai", 0, 2);
    private static final VoxelShape SHAPE = Block.createCuboidShape(1, 0, 1, 15, 2, 15);
    public SanPhoiBlock(Settings settings) {
        super(settings);
        setDefaultState(getDefaultState().with(TRANG_THAI, 0));
    }
    @Override protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }
    @Override protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(TRANG_THAI);
    }
    @Override protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world,
            BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (state.get(TRANG_THAI) == 0 && stack.isOf(ModItems.LUA_TUOI)) {
            if (!world.isClient()) {
                if (!player.isCreative()) stack.decrement(1);
                world.setBlockState(pos, state.with(TRANG_THAI, 1));
                world.scheduleBlockTick(pos, this, 100);
                world.playSound(null, pos, SoundEvents.BLOCK_GRASS_PLACE, SoundCategory.BLOCKS, 1, 1);
            }
            return ActionResult.SUCCESS;
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }
    @Override protected ActionResult onUse(BlockState state, World world, BlockPos pos,
            PlayerEntity player, BlockHitResult hit) {
        if (state.get(TRANG_THAI) == 2) {
            if (!world.isClient()) {
                player.getInventory().offerOrDrop(new ItemStack(ModItems.LUA_KHO));
                world.setBlockState(pos, state.with(TRANG_THAI, 0));
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 1, 1.2f);
            }
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }
    @Override protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (state.get(TRANG_THAI) == 1) {
            if (world.isSkyVisible(pos.up())) {
                world.setBlockState(pos, state.with(TRANG_THAI, 2));
                world.playSound(null, pos, SoundEvents.BLOCK_AZALEA_LEAVES_BREAK, SoundCategory.BLOCKS, .8f, 1.4f);
            } else world.scheduleBlockTick(pos, this, 100);
        }
    }
}

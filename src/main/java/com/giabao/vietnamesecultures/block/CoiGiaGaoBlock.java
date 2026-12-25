package com.giabao.vietnamesecultures.block;

import com.giabao.vietnamesecultures.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CoiGiaGaoBlock extends Block {
    public CoiGiaGaoBlock(Settings settings) { super(settings); }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(ModItems.LUA_KHO)) {
            if (!world.isClient()) {
                if (!player.isCreative()) stack.decrement(1);
                dropStack(world, pos.up(), new ItemStack(ModItems.GAO, 2 + world.random.nextInt(2)));
                if (world.random.nextFloat() < 0.35f) dropStack(world, pos.up(), new ItemStack(ModItems.HAT_THOC, 1));
                world.playSound(null, pos, SoundEvents.BLOCK_WOOD_HIT, SoundCategory.BLOCKS, 1.0f, 0.85f);
            }
            return ActionResult.SUCCESS;
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }
}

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

public class CoiXayBlock extends Block {
    public CoiXayBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(ModItems.GAO) || stack.isOf(ModItems.HAT_CA_PHE_RANG) || stack.isOf(ModItems.HAT_TIEU)) {
            if (!world.isClient()) {
                ItemStack drop;
                if (stack.isOf(ModItems.GAO)) {
                    drop = new ItemStack(ModItems.BOT_GAO, 2);
                } else if (stack.isOf(ModItems.HAT_TIEU)) {
                    drop = new ItemStack(ModItems.BOT_TIEU, 2);
                } else {
                    drop = new ItemStack(ModItems.BOT_CA_PHE, 2);
                }

                if (!player.isCreative()) {
                    stack.decrement(1);
                }
                dropStack(world, pos.up(), drop);
                world.playSound(null, pos, SoundEvents.BLOCK_GRINDSTONE_USE, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
            return ActionResult.SUCCESS;
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }
}

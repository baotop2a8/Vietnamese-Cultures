package com.giabao.vietnamesecultures.block;

import com.giabao.vietnamesecultures.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CayHanhTimBlock extends CropBlock {
    public static final IntProperty AGE = Properties.AGE_7;
    public CayHanhTimBlock(Settings settings) { super(settings); }
    @Override protected ItemConvertible getSeedsItem() { return ModItems.CU_HANH_TIM; }
    @Override public IntProperty getAgeProperty() { return AGE; }
    @Override public int getMaxAge() { return 7; }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (state.get(AGE) == 7 && stack.isOf(Items.SHEARS)) {
            if (!world.isClient()) {
                dropStack(world, pos, new ItemStack(ModItems.CU_HANH_TIM, 2 + world.random.nextInt(3)));
                world.playSound(null, pos, SoundEvents.ENTITY_SHEEP_SHEAR, SoundCategory.BLOCKS, 1.0f, 1.0f);
                world.setBlockState(pos, state.with(AGE, 4), Block.NOTIFY_LISTENERS);
                stack.damage(1, player, hand == Hand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            }
            return ActionResult.SUCCESS;
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }

    @Override protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { builder.add(AGE); }

    @Override
    protected boolean canPlantOnTop(BlockState floor, net.minecraft.world.BlockView world, BlockPos pos) {
        return floor.isOf(net.minecraft.block.Blocks.FARMLAND)
            || floor.isOf(net.minecraft.block.Blocks.GRASS_BLOCK)
            || floor.isOf(net.minecraft.block.Blocks.DIRT)
            || floor.isOf(net.minecraft.block.Blocks.MUD);
    }
}

package com.giabao.vietnamesecultures.block;

import com.giabao.vietnamesecultures.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;

public class LuaNuocBlock extends CropBlock {
    public static final IntProperty AGE = Properties.AGE_7;
    public LuaNuocBlock(Settings settings) { super(settings); }
    @Override protected ItemConvertible getSeedsItem() { return ModItems.HAT_THOC; }
    @Override public IntProperty getAgeProperty() { return AGE; }
    @Override public int getMaxAge() { return 7; }
    @Override protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, net.minecraft.world.BlockView world, BlockPos pos) {
        return floor.isOf(net.minecraft.block.Blocks.FARMLAND)
            || floor.isOf(net.minecraft.block.Blocks.GRASS_BLOCK)
            || floor.isOf(net.minecraft.block.Blocks.DIRT)
            || floor.isOf(net.minecraft.block.Blocks.MUD);
    }
}

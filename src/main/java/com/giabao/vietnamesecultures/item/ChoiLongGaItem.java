package com.giabao.vietnamesecultures.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class ChoiLongGaItem extends Item {
    public ChoiLongGaItem(Settings settings) {
        super(settings);
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        double dx = target.getX() - attacker.getX();
        double dz = target.getZ() - attacker.getZ();
        target.takeKnockback(1.2, -dx, -dz);
        target.getEntityWorld().playSound(null, target.getBlockPos(), SoundEvents.ENTITY_PHANTOM_FLAP, SoundCategory.PLAYERS, 1.0f, 1.4f);
        super.postHit(stack, target, attacker);
    }
}

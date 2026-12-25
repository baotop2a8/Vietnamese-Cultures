package com.giabao.vietnamesecultures.item;

import com.giabao.vietnamesecultures.ModEntities;
import com.giabao.vietnamesecultures.entity.DepToOngProjectile;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class DepToOngItem extends Item {

    private static final int MAX_CHARGE_TICKS = 30;
    private static final int MIN_CHARGE_TICKS = 8;

    public DepToOngItem(Settings settings) {
        super(settings);
    }

    @Override
    public void postHit(
            ItemStack stack,
            LivingEntity target,
            LivingEntity attacker
    ) {
        target.addStatusEffect(
                new StatusEffectInstance(
                        StatusEffects.SLOWNESS,
                        60,
                        1
                )
        );

        target.getEntityWorld().playSound(
                null,
                target.getBlockPos(),
                SoundEvents.ENTITY_SLIME_SQUISH,
                SoundCategory.PLAYERS,
                1.0F,
                1.2F
        );

        super.postHit(stack, target, attacker);
    }

    // Tăng tốc khi mang dép ở chân.
    @Override
    public void inventoryTick(
            ItemStack stack,
            ServerWorld world,
            Entity entity,
            EquipmentSlot slot
    ) {
        super.inventoryTick(stack, world, entity, slot);

        if (entity instanceof PlayerEntity player
                && slot == EquipmentSlot.FEET) {

            player.addStatusEffect(
                    new StatusEffectInstance(
                            StatusEffects.SPEED,
                            3,
                            0,
                            true,
                            false,
                            false
                    )
            );
        }
    }

    @Override
    public ActionResult use(
            World world,
            PlayerEntity user,
            Hand hand
    ) {
        user.setCurrentHand(hand);
        return ActionResult.CONSUME;
    }

    // Giữ chuột bao lâu cũng được, không bị lặp tư thế
    @Override
    public int getMaxUseTime(
            ItemStack stack,
            LivingEntity user
    ) {
        return 72000;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.TRIDENT;
    }

    @Override
    public boolean onStoppedUsing(
            ItemStack stack,
            World world,
            LivingEntity user,
            int remainingUseTicks
    ) {
        if (!(user instanceof PlayerEntity player)) {
            return false;
        }

        int chargedTicks = Math.min(
                MAX_CHARGE_TICKS,
                getMaxUseTime(stack, user) - remainingUseTicks
        );

        if (chargedTicks < MIN_CHARGE_TICKS) {
            return false;
        }

        float charge = (float) (chargedTicks - MIN_CHARGE_TICKS)
                / (MAX_CHARGE_TICKS - MIN_CHARGE_TICKS);

        charge = Math.max(0.0F, Math.min(1.0F, charge));

        float velocity = 1.0F + 1.6F * charge;

        if (!world.isClient()) {
            DepToOngProjectile projectile =
                    new DepToOngProjectile(
                            ModEntities.DEP_TO_ONG_PROJECTILE,
                            player,
                            world,
                            stack.copyWithCount(1)
                    );

            projectile.setVelocity(
                    player,
                    player.getPitch(),
                    player.getYaw(),
                    0.0F,
                    velocity,
                    0.5F
            );

            world.spawnEntity(projectile);
        }

        world.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.ENTITY_SNOWBALL_THROW,
                SoundCategory.NEUTRAL,
                0.8F,
                0.8F + 0.3F * charge
        );

        player.incrementStat(Stats.USED.getOrCreateStat(this));
        player.getItemCooldownManager().set(stack, 15);

        return true;
    }
}
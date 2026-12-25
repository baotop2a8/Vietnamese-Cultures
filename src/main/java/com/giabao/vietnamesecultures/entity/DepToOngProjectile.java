package com.giabao.vietnamesecultures.entity;

import com.giabao.vietnamesecultures.ModItems;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class DepToOngProjectile extends ThrownItemEntity {

    private static final float DAMAGE = 9.0F;

    public DepToOngProjectile(
            EntityType<? extends DepToOngProjectile> type,
            World world
    ) {
        super(type, world);
    }

    public DepToOngProjectile(
            EntityType<? extends DepToOngProjectile> type,
            LivingEntity owner,
            World world,
            ItemStack stack
    ) {
        super(type, owner, world, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.DEP_TO_ONG;
    }

    // Gây 9 sát thương khi trúng sinh vật
    @Override
    protected void onEntityHit(EntityHitResult hitResult) {
        super.onEntityHit(hitResult);

        if (getEntityWorld() instanceof ServerWorld serverWorld
                && hitResult.getEntity() instanceof LivingEntity target) {

            DamageSource source = serverWorld.getDamageSources()
                    .thrown(this, getOwner());

            target.damage(serverWorld, source, DAMAGE);
        }
    }

    // Trúng sinh vật hoặc đất đều biến mất
    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);

        if (!getEntityWorld().isClient()) {
            discard();
        }
    }
}
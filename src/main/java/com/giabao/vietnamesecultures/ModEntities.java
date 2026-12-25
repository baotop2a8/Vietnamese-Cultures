
package com.giabao.vietnamesecultures;

import com.giabao.vietnamesecultures.entity.DepToOngProjectile;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModEntities {

    public static final RegistryKey<EntityType<?>> DEP_TO_ONG_KEY =
            RegistryKey.of(
                    RegistryKeys.ENTITY_TYPE,
                    Identifier.of(VietnameseCultures.MOD_ID, "dep_to_ong_projectile")
            );

    public static final EntityType<DepToOngProjectile> DEP_TO_ONG_PROJECTILE =
            Registry.register(
                    Registries.ENTITY_TYPE,
                    DEP_TO_ONG_KEY,
                    EntityType.Builder.<DepToOngProjectile>create(
                                    (type, world) -> new DepToOngProjectile(type, world),
                                    SpawnGroup.MISC
                            )
                            .dimensions(0.5F, 0.25F)
                            .maxTrackingRange(8)
                            .trackingTickInterval(1)
                            .build(DEP_TO_ONG_KEY)
            );

    public static void initialize() {
    }

    private ModEntities() {
    }
}

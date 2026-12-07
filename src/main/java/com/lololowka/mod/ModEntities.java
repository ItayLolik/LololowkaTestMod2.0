package com.lololowka.mod;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, LololowkaMod.MODID);

    public static final Supplier<EntityType<PersikEntity>> PERSIK = ENTITIES.register("persik",
            () -> EntityType.Builder.of(PersikEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.6f).eyeHeight(0.4f).clientTrackingRange(10)
                    .build("persik"));
}

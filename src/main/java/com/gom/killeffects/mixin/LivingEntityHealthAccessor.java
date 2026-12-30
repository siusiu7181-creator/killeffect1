package com.gom.killeffects.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.LivingEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={LivingEntity.class})
public interface LivingEntityHealthAccessor {
    @Accessor(value="DATA_HEALTH_ID")
    public static EntityDataAccessor<Float> killeffect$getHealthData() {
        throw new AssertionError("Mixin accessor was not transformed");
    }
}


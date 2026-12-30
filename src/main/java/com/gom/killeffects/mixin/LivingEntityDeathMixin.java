package com.gom.killeffects.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.LivingEntity;

import com.gom.killeffects.client.KillEffectsClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={LivingEntity.class})
public abstract class LivingEntityDeathMixin {
    @Shadow
    @Final
    private static EntityDataAccessor<Float> DATA_HEALTH_ID;
    @Unique
    private boolean killeffect$wasDead;

    @Inject(method={"onSyncedDataUpdated(Lnet/minecraft/network/syncher/EntityDataAccessor;)V"}, at={@At(value="TAIL")})
    private void killeffects$onTrackedDataSet(EntityDataAccessor<?> data, CallbackInfo ci) {
        LivingEntity self = (LivingEntity)(Object)this;
        if (self.level().isClientSide() && data.equals(DATA_HEALTH_ID)) {
            if (self.getHealth() <= 0.0f) {
                this.killeffect$wasDead = true;
                KillEffectsClient.KILL_DETECTOR.onVictimDeath(self);
            } else if (this.killeffect$wasDead) {
                this.killeffect$wasDead = false;
                KillEffectsClient.KILL_DETECTOR.onHealthRestored(self);
            }
        }
    }

    @Inject(method={"handleEntityEvent"}, at={@At(value="TAIL")})
    private void killeffect$onDeathStatus(byte status, CallbackInfo ci) {
        LivingEntity self = (LivingEntity)(Object)this;
        if (self.level().isClientSide() && status == 3) {
            this.killeffect$wasDead = true;
            KillEffectsClient.KILL_DETECTOR.onVictimDeath(self);
        }
    }
}


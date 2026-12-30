package com.gom.killeffects.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;

import com.gom.killeffects.client.KillEffectsClient;
import com.gom.killeffects.mixin.EntityStatusPacketAccessor;
import com.gom.killeffects.mixin.LivingEntityHealthAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientPacketListener.class})
public abstract class ClientPlayNetworkHandlerMixin {
    @Inject(method={"handleDamageEvent"}, at={@At(value="RETURN")})
    private void killeffect$recordServerDamage(ClientboundDamageEventPacket packet, CallbackInfo ci) {
        KillEffectsClient.KILL_DETECTOR.onDamage(packet);
    }

    @Inject(method={"handleEntityEvent"}, at={@At(value="RETURN")})
    private void killeffect$recordRemovedDeath(ClientboundEntityEventPacket packet, CallbackInfo ci) {
        if (packet.getEventId() == 3) {
            KillEffectsClient.KILL_DETECTOR.onRemovedDeath(((EntityStatusPacketAccessor)packet).killeffect$getEntityId());
        }
    }

    @Inject(method={"handleSetEntityData"}, at={@At(value="RETURN")})
    private void killeffect$recordRemovedHealth(ClientboundSetEntityDataPacket packet, CallbackInfo ci) {
        EntityDataAccessor<Float> health = LivingEntityHealthAccessor.killeffect$getHealthData();
        for (SynchedEntityData.DataValue<?> value : packet.packedItems()) {
            Float amount;
            Object object;
            if (value.id() != health.id() || !((object = value.value()) instanceof Float) || !((amount = (Float)object).floatValue() <= 0.0f)) continue;
            KillEffectsClient.KILL_DETECTOR.onRemovedDeath(packet.id());
            return;
        }
    }
}


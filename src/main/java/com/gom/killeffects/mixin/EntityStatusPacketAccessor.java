package com.gom.killeffects.mixin;

import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientboundEntityEventPacket.class})
public interface EntityStatusPacketAccessor {
    @Accessor(value="entityId")
    public int killeffect$getEntityId();
}


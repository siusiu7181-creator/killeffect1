package com.gom.killeffects.mixin;

import net.minecraft.client.Minecraft;

import com.gom.killeffects.client.KillEffectsClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Minecraft.class})
public abstract class MinecraftClientMixin {
    @Inject(method={"startAttack"}, at={@At(value="HEAD")}, cancellable=true)
    private void killeffect$attackPreview(CallbackInfoReturnable<Boolean> cir) {
        if (KillEffectsClient.ANIMATIONS.attackPreview((Minecraft)(Object)this, KillEffectsClient.EFFECT_MANAGER)) {
            cir.setReturnValue(true);
        }
    }
}


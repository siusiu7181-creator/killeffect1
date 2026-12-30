package com.gom.killeffects.mixin;
import net.minecraft.world.entity.Entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import com.gom.killeffects.client.ThunderSuppressor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Level.class})
public class WorldPlaySoundMixin {
    @Inject(method={"playSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void killeffects$muteCosmeticThunder(Entity source, double x, double y, double z, SoundEvent sound, SoundSource category, float volume, float pitch, CallbackInfo ci) {
        if (sound == SoundEvents.LIGHTNING_BOLT_THUNDER && ThunderSuppressor.isSuppressed()) {
            ci.cancel();
        }
    }
}


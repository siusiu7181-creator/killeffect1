package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class TotemEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.TOTEM_OF_UNDYING, 90, 0.5, 0.65);
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.HAPPY_VILLAGER, 16, 1.0, 0.2);
        EffectParticles.play(world, pos, SoundEvents.TOTEM_USE, 1.0f, 1.0f);
    }
}


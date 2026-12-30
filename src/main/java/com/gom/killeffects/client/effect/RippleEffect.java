package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class RippleEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.SPLASH, 28, 1.2, 0.1);
        EffectParticles.burst(world, pos.add(0.0, 0.4, 0.0), (ParticleOptions)ParticleTypes.BUBBLE_POP, 40, 0.8, 0.2);
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.DOLPHIN, 30, 0.9, 1.8);
        EffectParticles.play(world, pos, SoundEvents.PLAYER_SPLASH_HIGH_SPEED, 1.0f, 1.25f);
        EffectParticles.play(world, pos, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, 1.1f, 1.0f);
    }
}


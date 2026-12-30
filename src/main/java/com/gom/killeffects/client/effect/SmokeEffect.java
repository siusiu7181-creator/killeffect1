package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class SmokeEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.burst(world, pos.add(0.0, 0.8, 0.0), (ParticleOptions)ParticleTypes.WHITE_SMOKE, 55, 0.7, 0.18);
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.POOF, 25, 0.5, 0.12);
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.CAMPFIRE_COSY_SMOKE, 20, 0.4, 1.8);
        EffectParticles.play(world, pos, SoundEvents.FIRE_EXTINGUISH, 1.0f, 1.4f);
        EffectParticles.play(world, pos, SoundEvents.ENDERMAN_TELEPORT, 0.45f, 1.5f);
    }
}


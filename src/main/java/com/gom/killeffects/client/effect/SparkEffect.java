package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class SparkEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.ELECTRIC_SPARK, 70, 0.55, 0.55);
        EffectParticles.burst(world, pos.add(0.0, 0.9, 0.0), (ParticleOptions)ParticleTypes.FIREWORK, 18, 0.3, 0.2);
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.ELECTRIC_SPARK, 20, 1.1, 0.2);
        EffectParticles.play(world, pos, SoundEvents.COPPER_BULB_TURN_ON, 1.1f, 1.6f);
        EffectParticles.play(world, pos, SoundEvents.LIGHTNING_BOLT_IMPACT, 0.45f, 1.8f);
    }
}


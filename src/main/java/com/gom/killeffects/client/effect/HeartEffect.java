package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class HeartEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.HEART, 28, 1.0, 2.0);
        EffectParticles.burst(world, pos.add(0.0, 0.5, 0.0), (ParticleOptions)ParticleTypes.HAPPY_VILLAGER, 18, 0.8, 0.05);
        EffectParticles.play(world, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.9f, 1.6f);
    }
}


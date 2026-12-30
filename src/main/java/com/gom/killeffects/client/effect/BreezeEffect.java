package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class BreezeEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.add(world, (ParticleOptions)ParticleTypes.GUST_EMITTER_LARGE, pos.x, pos.y + 0.4, pos.z, 0.0, 0.0, 0.0);
        EffectParticles.burst(world, pos.add(0.0, 0.6, 0.0), (ParticleOptions)ParticleTypes.SMALL_GUST, 35, 1.0, 0.2);
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.CLOUD, 18, 1.4, 0.15);
        EffectParticles.play(world, pos, SoundEvents.BREEZE_SHOOT, 1.1f, 1.15f);
        EffectParticles.play(world, pos, (Holder<SoundEvent>)SoundEvents.BREEZE_WIND_CHARGE_BURST, 0.9f, 1.0f);
    }
}


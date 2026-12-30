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

public class CrimsonEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.CRIMSON_SPORE, 90, 1.3, 2.5);
        EffectParticles.burst(world, pos.add(0.0, 0.8, 0.0), (ParticleOptions)ParticleTypes.ASH, 30, 0.7, 0.08);
        EffectParticles.burst(world, pos, (ParticleOptions)ParticleTypes.SMOKE, 15, 0.5, 0.06);
        EffectParticles.play(world, pos, SoundEvents.NETHER_WART_BREAK, 1.15f, 0.75f);
        EffectParticles.play(world, pos, (Holder<SoundEvent>)SoundEvents.SOUL_ESCAPE, 0.7f, 0.65f);
    }
}


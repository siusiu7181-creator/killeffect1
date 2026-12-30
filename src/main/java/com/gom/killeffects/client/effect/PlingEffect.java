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

public class PlingEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.NOTE, 36, 1.0, 2.0);
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.FIREWORK, 20, 0.35, 0.25);
        EffectParticles.play(world, pos, (Holder<SoundEvent>)SoundEvents.NOTE_BLOCK_PLING, 1.2f, 1.4f);
        EffectParticles.play(world, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.55f);
    }
}


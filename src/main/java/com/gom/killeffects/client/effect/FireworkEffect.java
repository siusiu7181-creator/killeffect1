package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class FireworkEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.add(world, (ParticleOptions)ParticleTypes.FLASH, pos.x, pos.y + 1.0, pos.z, 0.0, 0.0, 0.0);
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.FIREWORK, 80, 0.4, 0.55);
        EffectParticles.burst(world, pos.add(0.0, 0.8, 0.0), (ParticleOptions)ParticleTypes.END_ROD, 20, 0.3, 0.25);
        EffectParticles.play(world, pos, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.1f);
    }
}


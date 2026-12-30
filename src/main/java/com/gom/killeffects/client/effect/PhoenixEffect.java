package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class PhoenixEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.FLAME, 55, 1.0, 2.4);
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.SMALL_FLAME, 40, 0.7, 2.0);
        for (int i = 0; i < 18; ++i) {
            EffectParticles.add(world, (ParticleOptions)ParticleTypes.LAVA, pos.x + (random.nextDouble() - 0.5), pos.y + random.nextDouble() * 1.5, pos.z + (random.nextDouble() - 0.5), 0.0, 0.0, 0.0);
        }
        EffectParticles.burst(world, pos, (ParticleOptions)ParticleTypes.SMOKE, 15, 0.5, 0.08);
        EffectParticles.play(world, pos, SoundEvents.FIRECHARGE_USE, 1.0f, 0.75f);
    }
}


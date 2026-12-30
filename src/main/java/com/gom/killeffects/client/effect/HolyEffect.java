package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class HolyEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.END_ROD, 40, 0.55, 3.0);
        EffectParticles.burst(world, pos.add(0.0, 1.2, 0.0), (ParticleOptions)ParticleTypes.GLOW, 25, 0.5, 0.08);
        for (int i = 0; i < 35; ++i) {
            EffectParticles.add(world, (ParticleOptions)new DustParticleOptions(16770442, 1.2f), pos.x + (random.nextDouble() - 0.5) * 1.2, pos.y + random.nextDouble() * 2.5, pos.z + (random.nextDouble() - 0.5) * 1.2, 0.0, 0.05, 0.0);
        }
        EffectParticles.play(world, pos, SoundEvents.BELL_BLOCK, 0.85f, 1.35f);
        EffectParticles.play(world, pos, SoundEvents.PLAYER_LEVELUP, 0.55f, 1.7f);
    }
}


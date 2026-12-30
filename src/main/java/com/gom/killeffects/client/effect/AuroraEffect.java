package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.DustColorTransitionOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class AuroraEffect
implements KillEffect {
    private static final int[] FROM = new int[]{2555788, 4230399, 14244351, 3407846};
    private static final int[] TO = new int[]{1726975, 0xB333FF, 0x33FFB3, 8447743};

    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        for (int i = 0; i < 70; ++i) {
            int color = i % FROM.length;
            double t = (double)i / 70.0;
            double angle = t * Math.PI * 8.0;
            double radius = 0.4 + t * 1.1;
            DustColorTransitionOptions dust = new DustColorTransitionOptions(FROM[color], TO[color], 1.2f);
            EffectParticles.add(world, (ParticleOptions)dust, pos.x + Math.cos(angle) * radius, pos.y + t * 2.8, pos.z + Math.sin(angle) * radius, (random.nextDouble() - 0.5) * 0.02, 0.04 + random.nextDouble() * 0.06, (random.nextDouble() - 0.5) * 0.02);
        }
        EffectParticles.burst(world, pos.add(0.0, 1.5, 0.0), (ParticleOptions)ParticleTypes.GLOW, 15, 0.6, 0.05);
        EffectParticles.play(world, pos, SoundEvents.AMETHYST_BLOCK_CHIME, 1.2f, 0.8f);
    }
}


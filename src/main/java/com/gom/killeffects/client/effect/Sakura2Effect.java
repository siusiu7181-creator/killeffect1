package com.gom.killeffects.client.effect;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class Sakura2Effect
implements KillEffect {
    private static final int[] PINKS = new int[]{16752328, 16732067, 14684511, 13047173, 16738740};

    @Override
    public void play(ClientLevel world, Vec3 pos) {
        int i;
        RandomSource random = world.getRandom();
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.CHERRY_LEAVES, 36, 1.55, 0.05);
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.CHERRY_LEAVES, 120, 1.65, 2.9);
        for (i = 0; i < 70; ++i) {
            double t = (double)i / 70.0;
            double angle = t * Math.PI * 12.0 + random.nextDouble();
            double radius = 1.55 * (1.0 - t * 0.5) * (0.5 + random.nextDouble() * 0.5);
            int color = PINKS[i % PINKS.length];
            EffectParticles.add(world, (ParticleOptions)new DustParticleOptions(color, 1.15f + random.nextFloat() * 0.35f), pos.x + Math.cos(angle) * radius, pos.y + t * 2.8 + random.nextDouble() * 0.1, pos.z + Math.sin(angle) * radius, (random.nextDouble() - 0.5) * 0.03, 0.03 + random.nextDouble() * 0.08, (random.nextDouble() - 0.5) * 0.03);
        }
        for (i = 0; i < 40; ++i) {
            double angle = random.nextDouble() * Math.PI * 2.0;
            double radius = 0.15 + random.nextDouble() * 1.25;
            EffectParticles.add(world, (ParticleOptions)(i % 2 == 0 ? ParticleTypes.CRIT : ParticleTypes.ENCHANTED_HIT), pos.x + Math.cos(angle) * radius, pos.y + 0.15 + random.nextDouble() * 2.2, pos.z + Math.sin(angle) * radius, (random.nextDouble() - 0.5) * 0.2, 0.08 + random.nextDouble() * 0.22, (random.nextDouble() - 0.5) * 0.2);
        }
        EffectParticles.play(world, pos, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.cherry_leaves.break")), 1.35f, 1.15f);
        EffectParticles.play(world, pos, SoundEvents.PLAYER_ATTACK_CRIT, 0.55f, 1.45f);
    }
}


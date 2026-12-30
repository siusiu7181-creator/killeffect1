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

public class GalaxyEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        for (int i = 0; i < 65; ++i) {
            double t = (double)i / 65.0;
            double angle = t * Math.PI * 10.0;
            double radius = 0.35 + t * 1.3;
            EffectParticles.add(world, (ParticleOptions)new DustColorTransitionOptions(7024127, 16730840, 1.25f), pos.x + Math.cos(angle) * radius, pos.y + t * 2.6, pos.z + Math.sin(angle) * radius, (random.nextDouble() - 0.5) * 0.02, 0.05, (random.nextDouble() - 0.5) * 0.02);
        }
        EffectParticles.burst(world, pos.add(0.0, 1.2, 0.0), (ParticleOptions)ParticleTypes.END_ROD, 28, 0.5, 0.22);
        EffectParticles.burst(world, pos.add(0.0, 0.8, 0.0), (ParticleOptions)ParticleTypes.REVERSE_PORTAL, 35, 0.7, 0.1);
        EffectParticles.play(world, pos, SoundEvents.BEACON_ACTIVATE, 0.7f, 1.55f);
        EffectParticles.play(world, pos, SoundEvents.ENDERMAN_TELEPORT, 0.8f, 0.7f);
    }
}


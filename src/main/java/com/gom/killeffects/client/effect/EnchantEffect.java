package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class EnchantEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        for (int i = 0; i < 60; ++i) {
            double angle = (double)i * 0.28;
            double radius = 1.2;
            double x = pos.x + Math.cos(angle) * radius;
            double z = pos.z + Math.sin(angle) * radius;
            double y = pos.y + 0.3 + (double)i / 60.0 * 2.0;
            EffectParticles.add(world, (ParticleOptions)ParticleTypes.ENCHANT, x, y, z, (pos.x - x) * 0.1, (pos.y + 1.2 - y) * 0.1, (pos.z - z) * 0.1);
        }
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.END_ROD, 25, 0.4, 0.2);
        EffectParticles.burst(world, pos.add(0.0, 0.8, 0.0), (ParticleOptions)ParticleTypes.ENCHANTED_HIT, 20, 0.6, 0.15);
        EffectParticles.play(world, pos, SoundEvents.ENCHANTMENT_TABLE_USE, 1.0f, 1.2f);
    }
}


package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class EnderEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        for (int i = 0; i < 70; ++i) {
            double angle = random.nextDouble() * Math.PI * 2.0;
            double radius = 0.4 + random.nextDouble() * 1.6;
            double y = pos.y + random.nextDouble() * 2.0;
            double x = pos.x + Math.cos(angle) * radius;
            double z = pos.z + Math.sin(angle) * radius;
            double inward = -0.08 - random.nextDouble() * 0.08;
            EffectParticles.add(world, (ParticleOptions)(i % 3 == 0 ? ParticleTypes.REVERSE_PORTAL : ParticleTypes.PORTAL), x, y, z, Math.cos(angle) * inward, (pos.y + 1.0 - y) * 0.05, Math.sin(angle) * inward);
        }
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.WITCH, 20, 0.6, 0.1);
        EffectParticles.play(world, pos, SoundEvents.ENDERMAN_TELEPORT, 1.0f, 0.85f);
    }
}


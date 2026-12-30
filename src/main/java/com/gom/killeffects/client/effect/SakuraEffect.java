package com.gom.killeffects.client.effect;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class SakuraEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        RandomSource random = world.getRandom();
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.CHERRY_LEAVES, 24, 1.35, 0.05);
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.CHERRY_LEAVES, 90, 1.45, 2.6);
        for (int i = 0; i < 28; ++i) {
            double angle = random.nextDouble() * Math.PI * 2.0;
            double radius = 0.2 + random.nextDouble() * 1.1;
            EffectParticles.add(world, (ParticleOptions)ParticleTypes.CRIT, pos.x + Math.cos(angle) * radius, pos.y + 0.2 + random.nextDouble() * 1.8, pos.z + Math.sin(angle) * radius, (random.nextDouble() - 0.5) * 0.15, 0.05 + random.nextDouble() * 0.2, (random.nextDouble() - 0.5) * 0.15);
        }
        EffectParticles.play(world, pos, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.cherry_leaves.break")), 1.2f, 1.35f);
    }
}


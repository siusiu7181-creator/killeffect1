package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class SlashEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        Vec3 center = pos.add(0.0, 1.0, 0.0);
        EffectParticles.burst(world, center, (ParticleOptions)ParticleTypes.SWEEP_ATTACK, 8, 0.2, 0.01);
        EffectParticles.burst(world, center, (ParticleOptions)ParticleTypes.CRIT, 45, 0.55, 0.45);
        EffectParticles.burst(world, center, (ParticleOptions)ParticleTypes.DAMAGE_INDICATOR, 18, 0.4, 0.25);
        EffectParticles.play(world, pos, SoundEvents.PLAYER_ATTACK_CRIT, 1.15f, 1.05f);
        EffectParticles.play(world, pos, SoundEvents.PLAYER_ATTACK_STRONG, 0.9f, 1.2f);
    }
}


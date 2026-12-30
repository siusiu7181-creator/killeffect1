package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class RageEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.burst(world, pos.add(0.0, 1.1, 0.0), (ParticleOptions)ParticleTypes.ANGRY_VILLAGER, 24, 0.7, 0.15);
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.DAMAGE_INDICATOR, 40, 0.6, 0.35);
        EffectParticles.burst(world, pos, (ParticleOptions)ParticleTypes.LAVA, 12, 0.4, 0.01);
        EffectParticles.play(world, pos, SoundEvents.WARDEN_ATTACK_IMPACT, 0.85f, 1.35f);
        EffectParticles.play(world, pos, SoundEvents.PLAYER_ATTACK_CRIT, 1.1f, 0.85f);
    }
}


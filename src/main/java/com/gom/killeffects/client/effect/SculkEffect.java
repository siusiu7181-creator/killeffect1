package com.gom.killeffects.client.effect;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class SculkEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.add(world, (ParticleOptions)ParticleTypes.SONIC_BOOM, pos.x, pos.y + 1.0, pos.z, 0.0, 0.0, 0.0);
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.SCULK_SOUL, 45, 1.0, 2.0);
        EffectParticles.burst(world, pos.add(0.0, 0.5, 0.0), (ParticleOptions)ParticleTypes.SCULK_CHARGE_POP, 25, 0.7, 0.12);
        EffectParticles.burst(world, pos, (ParticleOptions)ParticleTypes.SQUID_INK, 12, 0.5, 0.05);
        EffectParticles.play(world, pos, SoundEvents.SCULK_SHRIEKER_SHRIEK, 0.7f, 1.4f);
    }
}


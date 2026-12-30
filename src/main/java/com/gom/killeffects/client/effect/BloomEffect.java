package com.gom.killeffects.client.effect;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.effect.EffectParticles;

public class BloomEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.SPORE_BLOSSOM_AIR, 80, 1.4, 2.4);
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.FALLING_SPORE_BLOSSOM, 40, 0.9, 0.05);
        EffectParticles.burst(world, pos, (ParticleOptions)ParticleTypes.COMPOSTER, 20, 0.7, 0.08);
        EffectParticles.play(world, pos, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.spore_blossom.break")), 1.1f, 1.2f);
        EffectParticles.play(world, pos, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.moss.break")), 0.8f, 1.4f);
    }
}


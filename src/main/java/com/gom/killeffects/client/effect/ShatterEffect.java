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

public class ShatterEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.FIREWORK, 50, 0.45, 0.4);
        EffectParticles.burst(world, pos.add(0.0, 1.0, 0.0), (ParticleOptions)ParticleTypes.END_ROD, 20, 0.35, 0.2);
        EffectParticles.burst(world, pos, (ParticleOptions)ParticleTypes.GLOW, 15, 0.6, 0.05);
        EffectParticles.play(world, pos, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.amethyst_block.break")), 1.25f, 1.35f);
        EffectParticles.play(world, pos, SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.1f);
    }
}


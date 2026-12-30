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

public class FrostEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        EffectParticles.fountain(world, pos, (ParticleOptions)ParticleTypes.SNOWFLAKE, 70, 1.3, 2.3);
        EffectParticles.burst(world, pos.add(0.0, 0.4, 0.0), (ParticleOptions)ParticleTypes.WHITE_ASH, 40, 1.0, 0.06);
        EffectParticles.ring(world, pos, (ParticleOptions)ParticleTypes.SNOWFLAKE, 12, 1.1, 0.1);
        EffectParticles.play(world, pos, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.powder_snow.break")), 1.1f, 1.4f);
    }
}


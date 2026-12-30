package com.gom.killeffects.client.effect;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;


final class EffectParticles {
    private EffectParticles() {
    }

    static void add(ClientLevel world, ParticleOptions particle, double x, double y, double z, double vx, double vy, double vz) {
        world.addParticle(particle, true, true, x, y, z, vx, vy, vz);
    }

    static void burst(ClientLevel world, Vec3 pos, ParticleOptions particle, int count, double spread, double speed) {
        RandomSource random = world.getRandom();
        for (int i = 0; i < count; ++i) {
            double vx = (random.nextDouble() - 0.5) * speed;
            double vy = random.nextDouble() * speed;
            double vz = (random.nextDouble() - 0.5) * speed;
            EffectParticles.add(world, particle, pos.x + (random.nextDouble() - 0.5) * spread, pos.y + random.nextDouble() * spread, pos.z + (random.nextDouble() - 0.5) * spread, vx, vy, vz);
        }
    }

    static void fountain(ClientLevel world, Vec3 pos, ParticleOptions particle, int count, double maxRadius, double height) {
        RandomSource random = world.getRandom();
        for (int i = 0; i < count; ++i) {
            double t = (double)i / (double)count;
            double angle = t * Math.PI * 10.0 + random.nextDouble();
            double radius = maxRadius * (1.0 - t * 0.55) * (0.55 + random.nextDouble() * 0.45);
            double y = pos.y + t * height + random.nextDouble() * 0.15;
            double x = pos.x + Math.cos(angle) * radius;
            double z = pos.z + Math.sin(angle) * radius;
            double up = 0.02 + random.nextDouble() * 0.08;
            EffectParticles.add(world, particle, x, y, z, (random.nextDouble() - 0.5) * 0.02, up, (random.nextDouble() - 0.5) * 0.02);
        }
    }

    static void ring(ClientLevel world, Vec3 pos, ParticleOptions particle, int count, double radius, double yOffset) {
        for (int i = 0; i < count; ++i) {
            double angle = Math.PI * 2 * (double)i / (double)count;
            EffectParticles.add(world, particle, pos.x + Math.cos(angle) * radius, pos.y + yOffset, pos.z + Math.sin(angle) * radius, Math.cos(angle) * 0.05, 0.05, Math.sin(angle) * 0.05);
        }
    }

    static void play(ClientLevel world, Vec3 pos, SoundEvent sound, float volume, float pitch) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            return;
        }
        world.playSound((Player)client.player, pos.x, pos.y, pos.z, sound, SoundSource.PLAYERS, volume, pitch);
    }

    static void play(ClientLevel world, Vec3 pos, Holder<SoundEvent> sound, float volume, float pitch) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            return;
        }
        world.playSound((Player)client.player, pos.x, pos.y, pos.z, sound, SoundSource.PLAYERS, volume, pitch);
    }
}


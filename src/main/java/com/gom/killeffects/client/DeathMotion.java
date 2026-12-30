package com.gom.killeffects.client;

import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.AnimationMode;

public final class DeathMotion {
    public static final int DURATION_TICKS = 20;
    private static final double HORIZONTAL_IMPULSE = 0.7;
    private static final double UPWARD_IMPULSE = 0.4;
    private static final double AIR_DRAG = 0.91;
    private static final double GROUND_DRAG = 0.546;
    private static final double GRAVITY = 0.08;
    private static final double VERTICAL_DRAG = 0.98;
    private static final double STOP_SPEED = 0.003;

    private DeathMotion() {
    }

    public static Vec3 direction(Vec3 away, float fallbackYaw) {
        double length = Math.hypot(away.x, away.z);
        double x = length > 1.0E-6 ? away.x / length : -Math.sin(Math.toRadians(fallbackYaw));
        double z = length > 1.0E-6 ? away.z / length : Math.cos(Math.toRadians(fallbackYaw));
        return new Vec3(x, 0.0, z);
    }

    public static Vec3 initialVelocity(AnimationMode mode, Vec3 direction) {
        return mode != AnimationMode.FALLING ? Vec3.ZERO : direction.scale(0.7).add(0.0, 0.4, 0.0);
    }

    public static Vec3 nextVelocity(Vec3 attempted, Vec3 moved, boolean wasOnGround) {
        double drag = wasOnGround ? 0.546 : 0.91;
        double x = DeathMotion.blocked(attempted.x, moved.x) ? 0.0 : attempted.x;
        double y = DeathMotion.blocked(attempted.y, moved.y) ? 0.0 : attempted.y;
        double z = DeathMotion.blocked(attempted.z, moved.z) ? 0.0 : attempted.z;
        return new Vec3(DeathMotion.stopSmall(x * drag), DeathMotion.stopSmall((y - 0.08) * 0.98), DeathMotion.stopSmall(z * drag));
    }

    public static boolean landed(Vec3 attempted, Vec3 moved) {
        return attempted.y < 0.0 && moved.y > attempted.y + 1.0E-7;
    }

    private static boolean blocked(double attempted, double moved) {
        return Math.abs(attempted - moved) > 1.0E-7;
    }

    private static double stopSmall(double speed) {
        return Math.abs(speed) < 0.003 ? 0.0 : speed;
    }
}


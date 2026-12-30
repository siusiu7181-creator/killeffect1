package com.gom.killeffects.client;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

public final class PreviewTargeting {
    private PreviewTargeting() {
    }

    public static boolean hits(AABB body, Vec3 eye, Vec3 direction, double reach, double obstructionDistance) {
        if (!(reach <= 0.0) && !(direction.lengthSqr() < 1.0E-12)) {
            Vec3 end = eye.add(direction.normalize().scale(reach));
            Optional<Vec3> hit = body.clip(eye, end);
            double distance = body.contains(eye) ? 0.0 : hit.map(point -> eye.distanceTo(point)).orElse(Double.POSITIVE_INFINITY);
            return distance <= reach && distance + 1.0E-5 < obstructionDistance;
        }
        return false;
    }
}


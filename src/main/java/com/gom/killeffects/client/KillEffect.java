package com.gom.killeffects.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;


public interface KillEffect {
    public void play(ClientLevel var1, Vec3 var2);
}


package com.gom.killeffects.client.effect;
import net.minecraft.world.entity.EntityTypes;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.ThunderSuppressor;
import java.util.concurrent.atomic.AtomicInteger;

public class LightningEffect
implements KillEffect {
    private static final AtomicInteger NEXT_LOCAL_ENTITY_ID = new AtomicInteger(-1);

    @Override
    public void play(ClientLevel world, Vec3 pos) {
        LightningBolt bolt = new LightningBolt(EntityTypes.LIGHTNING_BOLT, (Level)world);
        bolt.setId(LightningEffect.nextLocalEntityId(world));
        bolt.setPos(pos.x, pos.y, pos.z);
        bolt.setVisualOnly(true);
        world.addEntity((Entity)bolt);
        ThunderSuppressor.suppressNextThunder();
        Minecraft client = Minecraft.getInstance();
        world.playSound((Player)client.player, pos.x, pos.y, pos.z, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.PLAYERS, 1.0f, 1.0f);
        world.playSound((Player)client.player, pos.x, pos.y, pos.z, (Holder)SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 1.0f, 1.0f);
    }

    private static int nextLocalEntityId(ClientLevel world) {
        int id;
        while (world.getEntity(id = NEXT_LOCAL_ENTITY_ID.getAndDecrement()) != null) {
        }
        return id;
    }
}


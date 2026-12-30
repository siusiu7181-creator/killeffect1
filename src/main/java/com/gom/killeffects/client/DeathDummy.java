package com.gom.killeffects.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.PlayerSnapshot;
import com.mojang.authlib.GameProfile;
import java.util.Set;
import java.util.UUID;

public final class DeathDummy
extends RemotePlayer {
    private final PlayerSkin skin;
    private final Set<PlayerModelPart> visibleParts;

    public DeathDummy(ClientLevel world, AbstractClientPlayer source, Vec3 position) {
        this(world, PlayerSnapshot.capture(source), position, true);
    }

    public DeathDummy(ClientLevel world, PlayerSnapshot source, Vec3 position, boolean dying) {
        super(world, new GameProfile(UUID.randomUUID(), source.name()));
        this.skin = source.skin();
        this.visibleParts = source.visibleParts();
        this.setPos(position);
        this.setYRot(source.yaw());
        this.setXRot(source.pitch());
        this.yBodyRot = this.yBodyRotO = source.bodyYaw();
        this.yHeadRot = this.yHeadRotO = source.headYaw();
        this.setMainArm(source.mainArm());
        source.equipment().forEach((slot, stack) -> this.setItemSlot((EquipmentSlot)slot, stack.copy()));
        this.setDeltaMovement(Vec3.ZERO);
        this.setHealth(dying ? 0.0f : this.getMaxHealth());
        this.deathTime = dying ? 1 : 0;
        this.snapshotPosition();
    }

    public void face(Vec3 target) {
        Vec3 delta = target.subtract(this.getEyePosition());
        float yaw = (float)Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0f;
        float pitch = (float)(-Math.toDegrees(Math.atan2(delta.y, Math.hypot(delta.x, delta.z))));
        this.setYRot(this.getYRot() + Mth.wrapDegrees((float)(yaw - this.getYRot())));
        this.setXRot(pitch);
        this.yHeadRot = this.yBodyRot = this.getYRot();
    }

    public void startDeath() {
        this.setHealth(0.0f);
        this.deathTime = 1;
    }

    public PlayerSkin getSkin() {
        return this.skin;
    }

    public boolean isSpectator() {
        return false;
    }

    public boolean isCreative() {
        return false;
    }

    public boolean isModelPartShown(PlayerModelPart modelPart) {
        return this.visibleParts.contains(modelPart);
    }

    public void snapshotPosition() {
        this.xo = this.xOld = this.getX();
        this.yo = this.yOld = this.getY();
        this.zo = this.zOld = this.getZ();
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
        this.yBodyRotO = this.yBodyRot;
        this.yHeadRotO = this.yHeadRot;
        this.avatarState().tick(this.position(), Vec3.ZERO);
    }
}


package com.gom.killeffects.client;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public record PlayerSnapshot(String name, PlayerSkin skin, Vec3 position, float yaw, float pitch, float bodyYaw, float headYaw, HumanoidArm mainArm, Set<PlayerModelPart> visibleParts, Map<EquipmentSlot, ItemStack> equipment) {
    public static PlayerSnapshot capture(AbstractClientPlayer player) {
        EnumSet<PlayerModelPart> parts = EnumSet.noneOf(PlayerModelPart.class);
        for (PlayerModelPart part : PlayerModelPart.values()) {
            if (!player.isModelPartShown(part)) continue;
            parts.add(part);
        }
        EnumMap<EquipmentSlot, ItemStack> items = new EnumMap<EquipmentSlot, ItemStack>(EquipmentSlot.class);
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot == EquipmentSlot.BODY) continue;
            items.put(slot, player.getItemBySlot(slot).copy());
        }
        return new PlayerSnapshot(player.getGameProfile().name(), player.getSkin(), player.position(), player.getYRot(), player.getXRot(), player.yBodyRot, player.yHeadRot, player.getMainArm(), Set.copyOf(parts), Map.copyOf(items));
    }
}


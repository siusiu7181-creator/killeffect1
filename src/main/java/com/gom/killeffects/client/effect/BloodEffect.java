package com.gom.killeffects.client.effect;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;

public class BloodEffect
implements KillEffect {
    @Override
    public void play(ClientLevel world, Vec3 pos) {
        BlockPos base = BlockPos.containing((double)pos.x, (double)pos.y, (double)pos.z);
        world.addDestroyBlockEffect(base, Blocks.REDSTONE_BLOCK.defaultBlockState());
        world.addDestroyBlockEffect(base.above(), Blocks.REDSTONE_BLOCK.defaultBlockState());
        world.addDestroyBlockEffect(base.south(), Blocks.REDSTONE_BLOCK.defaultBlockState());
        Minecraft client = Minecraft.getInstance();
        world.playSound((Player)client.player, pos.x, pos.y, pos.z, SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace("block.metal.break")), SoundSource.PLAYERS, 10.0f, 0.8f);
    }
}


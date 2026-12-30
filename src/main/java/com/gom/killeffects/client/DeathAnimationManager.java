package com.gom.killeffects.client;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelSubmitContext;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.component.SwingAnimation;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.AnimationMode;
import com.gom.killeffects.client.DeathDummy;
import com.gom.killeffects.client.DeathMotion;
import com.gom.killeffects.client.EffectManager;
import com.gom.killeffects.client.PlayerSnapshot;
import com.gom.killeffects.client.PreviewTargeting;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class DeathAnimationManager {
    private static final int MAX_DUMMIES = 32;
    private static final int PREVIEW_RESPAWN_TICKS = 18;
    private final List<Animation> active = new ArrayList<Animation>();
    private final Map<Player, Integer> hiddenVictims = new IdentityHashMap<Player, Integer>();
    private ClientLevel world;
    private AnimationMode mode = AnimationMode.IDLE;
    private DeathDummy previewDummy;
    private boolean previewLoop;
    private Vec3 previewAnchor;
    private int previewRespawnTicks = -1;

    public void setMode(AnimationMode mode) {
        this.mode = mode;
        this.active.clear();
    }

    public void onKill(Player victim, PlayerSnapshot appearance, Vec3 position, boolean alreadyRestored, Minecraft client) {
        this.useWorld(client.level);
        if (!alreadyRestored && victim.position().distanceToSqr(position) < 4.0) {
            this.hiddenVictims.put(victim, 0);
        }
        if (this.mode != AnimationMode.NONE && appearance != null) {
            this.add(new DeathDummy(this.world, appearance, position, true), position.subtract(client.player.position()), client.player.getYRot());
        }
    }

    public boolean shouldHide(Entity entity) {
        Player player;
        return entity instanceof Player && this.hiddenVictims.containsKey(player = (Player)entity) ? this.hiddenVictims.get(player) < 20 || player.getHealth() <= 0.0f || player.deathTime > 0 || player.isRemoved() : false;
    }

    public void revive(Player victim) {
        this.hiddenVictims.remove(victim);
    }

    public void preview(Minecraft client) {
        this.previewLoop = true;
        this.previewRespawnTicks = -1;
        this.spawnPreview(client);
    }

    public void stopPreview() {
        this.previewLoop = false;
        this.previewDummy = null;
        this.previewAnchor = null;
        this.previewRespawnTicks = -1;
    }

    public boolean isPreviewLoop() {
        return this.previewLoop;
    }

    private void spawnPreview(Minecraft client) {
        Vec3 position;
        this.useWorld(client.level);
        if (client.player == null || this.world == null) {
            return;
        }
        if (this.previewAnchor != null) {
            position = this.previewAnchor;
        } else {
            BlockHitResult ground;
            Vec3 direction = DeathMotion.direction(Vec3.ZERO, client.player.getYRot());
            position = client.player.position().add(direction.scale(2.5));
            BlockHitResult wall = this.world.clip(new ClipContext(client.player.getEyePosition(), position.add(0.0, (double)client.player.getEyeHeight(), 0.0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)client.player));
            if (wall.getType() == HitResult.Type.BLOCK) {
                position = wall.getLocation().subtract(direction.scale(0.65));
                position = new Vec3(position.x, client.player.getY(), position.z);
            }
            if ((ground = this.world.clip(new ClipContext(position.add(0.0, 1.0, 0.0), position.add(0.0, -3.0, 0.0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)client.player))).getType() == HitResult.Type.BLOCK) {
                position = ground.getLocation().add(0.0, 0.01, 0.0);
            }
            this.previewAnchor = position;
        }
        this.previewDummy = new DeathDummy(this.world, PlayerSnapshot.capture((AbstractClientPlayer)client.player), position, false);
        this.previewDummy.face(client.player.getEyePosition());
        this.previewDummy.snapshotPosition();
    }

    public boolean attackPreview(Minecraft client, EffectManager effects) {
        if (this.previewDummy != null && this.world != null && client.level == this.world && client.player != null && client.gui.screen() == null && !client.isPaused() && !client.player.isUsingItem()) {
            double obstruction;
            double reach;
            Vec3 direction;
            Vec3 eye = client.player.getEyePosition();
            BlockHitResult wall = this.world.clip(new ClipContext(eye, eye.add((direction = client.player.getViewVector(1.0f)).scale(reach = client.player.entityInteractionRange())), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)client.player));
            double d = obstruction = wall.getType() == HitResult.Type.BLOCK ? eye.distanceTo(wall.getLocation()) : Double.POSITIVE_INFINITY;
            if (client.hitResult != null && client.hitResult.getType() != HitResult.Type.MISS) {
                obstruction = Math.min(obstruction, eye.distanceTo(client.hitResult.getLocation()));
            }
            if (!PreviewTargeting.hits(this.previewDummy.getBoundingBox(), eye, direction, reach, obstruction)) {
                return false;
            }
            DeathDummy hit = this.previewDummy;
            this.previewDummy = null;
            client.player.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, false);
            effects.trigger(this.world, hit.position());
            if (this.mode != AnimationMode.NONE) {
                hit.startDeath();
                this.add(hit, hit.position().subtract(client.player.position()), client.player.getYRot());
            }
            if (this.previewLoop) {
                this.previewRespawnTicks = 18;
            }
            return true;
        }
        return false;
    }

    private void add(DeathDummy dummy, Vec3 away, float yaw) {
        if (this.active.size() >= 32) {
            this.active.removeFirst();
        }
        this.active.add(new Animation(dummy, this.mode, DeathMotion.direction(away, yaw)));
    }

    public void tick(Minecraft client) {
        this.useWorld(client.level);
        if (this.world != null && !client.isPaused()) {
            if (this.previewRespawnTicks >= 0) {
                --this.previewRespawnTicks;
                if (this.previewRespawnTicks < 0 && this.previewLoop && client.player != null) {
                    this.spawnPreview(client);
                }
            }
            if (this.previewDummy != null) {
                if (client.player != null && this.world.getChunkSource().hasChunk(this.previewDummy.getBlockX() >> 4, this.previewDummy.getBlockZ() >> 4)) {
                    this.previewDummy.snapshotPosition();
                    this.previewDummy.face(client.player.getEyePosition());
                    ++this.previewDummy.tickCount;
                } else {
                    this.previewDummy = null;
                    if (this.previewLoop) {
                        this.previewRespawnTicks = 5;
                    }
                }
            }
            this.hiddenVictims.replaceAll((victim, age) -> age + 1);
            this.hiddenVictims.entrySet().removeIf(entry -> ((Player)entry.getKey()).isRemoved() || (Integer)entry.getValue() >= 20 && ((Player)entry.getKey()).getHealth() > 0.0f && ((Player)entry.getKey()).deathTime == 0 || (Integer)entry.getValue() > 200);
            this.active.removeIf(animation -> !animation.tick());
        }
    }

    public void render(LevelSubmitContext context) {
        if (this.world == null || Minecraft.getInstance().level != this.world) {
            return;
        }
        if (this.previewDummy != null) {
            this.renderDummy(context, this.previewDummy);
        }
        for (Animation animation : this.active) {
            this.renderDummy(context, animation.dummy);
        }
    }

    private void renderDummy(LevelSubmitContext context, DeathDummy dummy) {
        EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        CameraRenderState camera = context.levelState().cameraRenderState;
        float delta = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        EntityRenderState state = dispatcher.extractEntity(dummy, delta);
        state.nameTag = null;
        state.scoreText = null;
        Vec3 position = dummy.getPosition(delta).subtract(camera.pos);
        dispatcher.submit(state, camera, position.x, position.y, position.z, context.poseStack(), context.submitNodeCollector());
    }

    private void useWorld(ClientLevel next) {
        if (this.world != next) {
            this.clear();
            this.world = next;
        }
    }

    public void clear() {
        this.active.clear();
        this.hiddenVictims.clear();
        this.previewDummy = null;
        this.previewLoop = false;
        this.previewAnchor = null;
        this.previewRespawnTicks = -1;
    }

    private static final class Animation {
        final DeathDummy dummy;
        final AnimationMode mode;
        Vec3 velocity;
        boolean onGround = true;
        int age;

        Animation(DeathDummy dummy, AnimationMode mode, Vec3 direction) {
            this.dummy = dummy;
            this.mode = mode;
            this.velocity = DeathMotion.initialVelocity(mode, direction);
        }

        boolean tick() {
            if (++this.age >= 20) {
                return false;
            }
            this.dummy.snapshotPosition();
            this.dummy.deathTime = this.age + 1;
            ++this.dummy.tickCount;
            if (this.mode == AnimationMode.FALLING) {
                Vec3 moved = Entity.collideBoundingBox((Entity)this.dummy, (Vec3)this.velocity, (AABB)this.dummy.getBoundingBox(), (Level)this.dummy.level(), List.of());
                this.dummy.setPos(this.dummy.position().add(moved));
                Vec3 nextVelocity = DeathMotion.nextVelocity(this.velocity, moved, this.onGround);
                this.onGround = DeathMotion.landed(this.velocity, moved);
                this.velocity = nextVelocity;
            }
            return true;
        }
    }
}


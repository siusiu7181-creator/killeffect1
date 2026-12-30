package com.gom.killeffects.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.DamageAttribution;
import com.gom.killeffects.client.DeathAnimationManager;
import com.gom.killeffects.client.DeathDummy;
import com.gom.killeffects.client.DeathMessageDetector;
import com.gom.killeffects.client.EffectManager;
import com.gom.killeffects.client.KillEvidence;
import com.gom.killeffects.client.PlayerSnapshot;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

public final class KillDetector {
    private final DeathMessageDetector messages;
    private final EffectManager effects;
    private final DeathAnimationManager animations;
    private final KillEvidence<Player> evidence = new KillEvidence();
    private final Map<Player, Candidate> candidates = new IdentityHashMap<Player, Candidate>();
    private final Map<Player, RememberedPlayer> remembered = new IdentityHashMap<Player, RememberedPlayer>();
    private final Set<Player> restored = Collections.newSetFromMap(new IdentityHashMap());
    private int snapshotTick;
    private ClientLevel world;

    public KillDetector(DeathMessageDetector messages, EffectManager effects, DeathAnimationManager animations) {
        this.messages = messages;
        this.effects = effects;
        this.animations = animations;
    }

    public void onDamage(ClientboundDamageEventPacket packet) {
        Minecraft client = Minecraft.getInstance();
        this.syncWorld(client.level);
        if (this.world != null && client.player != null) {
            Player victim;
            long now = System.currentTimeMillis();
            Entity entity = this.world.getEntity(packet.entityId());
            if (entity == null) {
                entity = this.removedCandidate(packet.entityId(), now);
            }
            if (entity instanceof Player && this.valid(victim = (Player)entity, client)) {
                if (this.restored.contains(victim) && !this.candidates.containsKey(victim)) {
                    this.evidence.revived(victim);
                    this.restored.remove(victim);
                }
                DamageAttribution attribution = DamageAttribution.fromEntityIds(client.player.getId(), packet.sourceCauseId(), packet.sourceDirectId());
                this.evidence.damage(victim, attribution, now);
                if (attribution == DamageAttribution.LOCAL && victim instanceof AbstractClientPlayer) {
                    AbstractClientPlayer player = (AbstractClientPlayer)victim;
                    if (!victim.isRemoved()) {
                        this.remembered.put(victim, new RememberedPlayer(PlayerSnapshot.capture(player), now));
                    }
                }
            }
        }
    }

    public void onVictimDeath(LivingEntity entity) {
        this.observe((Entity)entity, true);
    }

    public void onRemovedDeath(int entityId) {
        long now;
        Player victim;
        Minecraft client = Minecraft.getInstance();
        this.syncWorld(client.level);
        if (this.world != null && client.player != null && this.world.getEntity(entityId) == null && (victim = this.removedCandidate(entityId, now = System.currentTimeMillis())) != null && this.valid(victim, client)) {
            this.evidence.death(victim, now);
        }
    }

    private Player removedCandidate(int entityId, long now) {
        return this.candidates.entrySet().stream().filter(entry -> ((Player)entry.getKey()).getId() == entityId && ((Player)entry.getKey()).isRemoved() && now - ((Candidate)entry.getValue()).created <= 3000L).map(Map.Entry::getKey).findFirst().orElse(null);
    }

    public void onVictimRemoved(Entity entity) {
        LivingEntity living;
        this.observe(entity, entity instanceof LivingEntity && (living = (LivingEntity)entity).getHealth() <= 0.0f);
    }

    public void onHealthRestored(LivingEntity entity) {
        if (entity instanceof Player) {
            Player victim = (Player)entity;
            if (!(entity instanceof DeathDummy)) {
                if (this.candidates.containsKey(victim)) {
                    this.candidates.get((Object)victim).restored = true;
                    this.restored.add(victim);
                } else {
                    this.evidence.revived(victim);
                    this.messages.forget(victim.getGameProfile().name());
                }
                this.animations.revive(victim);
            }
        }
    }

    public void onKillMessage(String name) {
        Minecraft client = Minecraft.getInstance();
        this.syncWorld(client.level);
        if (this.world != null && client.player != null) {
            long now = System.currentTimeMillis();
            Player victim = null;
            RememberedPlayer saved = null;
            for (Map.Entry<Player, Candidate> entry : this.candidates.entrySet()) {
                if (!entry.getKey().getGameProfile().name().equals(name) || now - entry.getValue().created > 3000L) continue;
                entry.getValue().chatConfirmed = true;
                this.evidence.death(entry.getKey(), now);
                return;
            }
            for (Map.Entry<Player, RememberedPlayer> entry : this.remembered.entrySet()) {
                if (!((RememberedPlayer)entry.getValue()).appearance.name().equals(name) || now - ((RememberedPlayer)entry.getValue()).time > 3000L || saved != null && ((RememberedPlayer)entry.getValue()).time <= saved.time) continue;
                victim = entry.getKey();
                saved = (RememberedPlayer)entry.getValue();
            }
            if (victim == null) {
                for (AbstractClientPlayer other : this.world.players()) {
                    if (!other.getGameProfile().name().equals(name) || !this.valid((Player)other, client)) continue;
                    victim = other;
                    saved = new RememberedPlayer(PlayerSnapshot.capture(other), now);
                    break;
                }
            }
            if (victim != null && saved != null) {
                this.evidence.death(victim, now);
                this.candidates.putIfAbsent(victim, new Candidate(saved.appearance.position(), saved.appearance, now));
                this.candidates.get((Object)victim).chatConfirmed = true;
            }
        }
    }

    private void observe(Entity entity, boolean deathConfirmed) {
        Player victim;
        Minecraft client = Minecraft.getInstance();
        this.syncWorld(client.level);
        if (entity instanceof Player && this.valid(victim = (Player)entity, client)) {
            PlayerSnapshot playerSnapshot;
            long now = System.currentTimeMillis();
            if (deathConfirmed) {
                this.evidence.death(victim, now);
            } else {
                this.evidence.removed(victim, now);
            }
            if (victim instanceof AbstractClientPlayer) {
                AbstractClientPlayer player = (AbstractClientPlayer)victim;
                playerSnapshot = PlayerSnapshot.capture(player);
            } else {
                playerSnapshot = null;
            }
            PlayerSnapshot appearance = playerSnapshot;
            Vec3 position = victim.position();
            RememberedPlayer saved = this.remembered.get(victim);
            if (!deathConfirmed && saved != null && now - saved.time <= 3000L) {
                appearance = saved.appearance;
                position = appearance.position();
            }
            this.candidates.putIfAbsent(victim, new Candidate(position, appearance, now));
        }
    }

    private boolean valid(Player victim, Minecraft client) {
        return !(victim instanceof DeathDummy) && client.player != null && this.world != null && victim != client.player && victim.level() == this.world;
    }

    public void tick(Minecraft client) {
        this.syncWorld(client.level);
        if (this.world != null && client.player != null) {
            long now = System.currentTimeMillis();
            this.candidates.entrySet().removeIf(entry -> {
                Player victim = (Player)entry.getKey();
                Candidate candidate = (Candidate)entry.getValue();
                if (now - candidate.created > 3000L) {
                    return true;
                }
                boolean chat = candidate.chatConfirmed || this.messages.isConfirmedKill(victim.getGameProfile().name());
                int x = (int)Math.floor(candidate.position.x) >> 4;
                int z = (int)Math.floor(candidate.position.z) >> 4;
                boolean loaded = this.world.getChunkSource().hasChunk(x, z);
                boolean play = this.evidence.consumeKill(victim, chat, loaded, now);
                if (!this.evidence.isConsumed(victim)) {
                    return false;
                }
                this.messages.forget(victim.getGameProfile().name());
                if (play) {
                    this.effects.trigger(this.world, candidate.position);
                    this.animations.onKill(victim, candidate.appearance, candidate.position, candidate.restored, client);
                }
                return true;
            });
            this.evidence.prune(now);
            this.remembered.entrySet().removeIf(entry -> now - ((RememberedPlayer)entry.getValue()).time > 3000L);
            this.restored.removeIf(victim -> !this.candidates.containsKey(victim) && !this.remembered.containsKey(victim));
            if (++this.snapshotTick % 5 == 0) {
                for (AbstractClientPlayer player : this.world.players()) {
                    if (!this.valid((Player)player, client) || !player.isAlive() || player.isSpectator() || this.candidates.containsKey(player) || !(player.distanceToSqr((Entity)client.player) < 16384.0)) continue;
                    this.remembered.put((Player)player, new RememberedPlayer(PlayerSnapshot.capture(player), now));
                }
            }
        }
    }

    private void syncWorld(ClientLevel next) {
        if (this.world != next) {
            this.evidence.clear();
            this.candidates.clear();
            this.remembered.clear();
            this.restored.clear();
            this.messages.clear();
            this.animations.clear();
            this.world = next;
        }
    }

    private record RememberedPlayer(PlayerSnapshot appearance, long time) {
    }

    private static final class Candidate {
        final Vec3 position;
        final PlayerSnapshot appearance;
        final long created;
        boolean restored;
        boolean chatConfirmed;

        Candidate(Vec3 position, PlayerSnapshot appearance, long created) {
            this.position = position;
            this.appearance = appearance;
            this.created = created;
        }
    }
}


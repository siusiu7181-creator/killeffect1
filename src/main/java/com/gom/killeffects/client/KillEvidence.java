package com.gom.killeffects.client;


import com.gom.killeffects.client.DamageAttribution;
import java.util.IdentityHashMap;
import java.util.Map;

public final class KillEvidence<K> {
    private static final long ATTRIBUTION_WINDOW_MS = 5000L;
    public static final long PACKET_GRACE_MS = 3000L;
    private final Map<K, Evidence> entries = new IdentityHashMap<K, Evidence>();

    public void damage(K victim, DamageAttribution attribution, long now) {
        Evidence entry = this.entry(victim, now);
        if (attribution == DamageAttribution.LOCAL) {
            entry.localDamage = now;
        } else if (attribution == DamageAttribution.OTHER) {
            entry.localDamage = -1L;
        }
    }

    public void death(K victim, long now) {
        Evidence entry = this.entry(victim, now);
        if (entry.death < 0L) {
            entry.death = now;
        }
    }

    public void removed(K victim, long now) {
        this.entry(victim, now);
    }

    public boolean consumeKill(K victim, boolean chatConfirmed, boolean chunkLoaded, long now) {
        Evidence entry = this.entries.get(victim);
        if (entry != null && !entry.emitted) {
            boolean ourDamage;
            boolean dead = KillEvidence.fresh(entry.death, now);
            boolean bl = entry.localDamage >= 0L && entry.localDamage <= now && entry.death >= 0L && (entry.localDamage <= entry.death ? entry.death - entry.localDamage <= 5000L : entry.localDamage - entry.death <= 3000L) ? true : (ourDamage = false);
            if (chatConfirmed || dead && ourDamage) {
                entry.emitted = true;
                return chunkLoaded;
            }
            return false;
        }
        return false;
    }

    public void revived(K victim) {
        this.entries.remove(victim);
    }

    public boolean isConsumed(K victim) {
        Evidence entry = this.entries.get(victim);
        return entry != null && entry.emitted;
    }

    public void clear() {
        this.entries.clear();
    }

    public void prune(long now) {
        this.entries.values().removeIf(entry -> now - entry.touched > 10000L);
    }

    private Evidence entry(K victim, long now) {
        Evidence entry = this.entries.computeIfAbsent(victim, ignored -> new Evidence());
        entry.touched = now;
        return entry;
    }

    private static boolean fresh(long timestamp, long now) {
        return timestamp >= 0L && now >= timestamp && now - timestamp <= 3000L;
    }

    private static final class Evidence {
        long localDamage = -1L;
        long death = -1L;
        long touched;
        boolean emitted;

        private Evidence() {
        }
    }
}


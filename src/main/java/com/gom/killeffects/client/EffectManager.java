package com.gom.killeffects.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;

import com.gom.killeffects.client.KillEffect;
import com.gom.killeffects.client.KillEffectConfig;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class EffectManager {
    private final Map<String, KillEffect> effects = new LinkedHashMap<String, KillEffect>();
    private String active = "lightning";
    private final Set<String> plus = new LinkedHashSet<String>();

    public void register(String name, KillEffect effect) {
        this.effects.put(name, effect);
    }

    public void trigger(ClientLevel world, Vec3 pos) {
        if (!this.isEnabled()) {
            return;
        }
        KillEffect primary = this.effects.get(this.active);
        if (primary != null) {
            primary.play(world, pos);
        }
        for (String name : this.plus) {
            KillEffect extra = this.effects.get(name);
            if (extra == null) continue;
            extra.play(world, pos);
        }
    }

    public Iterable<String> names() {
        return KillEffectConfig.EFFECT_NAMES;
    }

    public boolean isRegistered(String name) {
        String key = EffectManager.normalizeName(name);
        return "none".equals(key) || this.effects.containsKey(key);
    }

    public boolean isEnabled() {
        return !"none".equals(this.active) || !this.plus.isEmpty();
    }

    public String getActive() {
        return this.active;
    }

    public List<String> getPlus() {
        return List.copyOf(this.plus);
    }

    public String describeSelection() {
        if ("none".equals(this.active) && this.plus.isEmpty()) {
            return "none";
        }
        if (this.plus.isEmpty()) {
            return this.active;
        }
        return this.active + " + " + String.join((CharSequence)" + ", this.plus);
    }

    public void setActive(String name) {
        this.active = EffectManager.normalizeName(name);
        this.plus.remove(this.active);
    }

    public boolean addPlus(String name) {
        String key = EffectManager.normalizeName(name);
        if ("none".equals(key)) {
            this.active = "none";
            this.plus.clear();
            return true;
        }
        if (!this.effects.containsKey(key)) {
            return false;
        }
        if (key.equals(this.active)) {
            return true;
        }
        this.plus.add(key);
        return true;
    }

    public void setPlus(List<String> names) {
        this.plus.clear();
        if (names == null) {
            return;
        }
        for (String name : names) {
            String key = EffectManager.normalizeName(name);
            if (!this.effects.containsKey(key) || key.equals(this.active) || "none".equals(key)) continue;
            this.plus.add(key);
        }
    }

    static String normalizeName(String name) {
        String key;
        String string = key = name == null ? "none" : name.toLowerCase(Locale.ROOT);
        if ("sakura".equals(key)) {
            return "sakura1";
        }
        return key;
    }
}


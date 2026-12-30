package com.gom.killeffects.client;


import com.gom.killeffects.client.AnimationMode;
import com.gom.killeffects.client.EffectManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class KillEffectConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Logger LOGGER = LoggerFactory.getLogger((String)"killeffect");
    public static final List<String> EFFECT_NAMES = List.of("lightning", "blood", "explosive", "sakura1", "sakura2", "soul", "firework", "ender", "heart", "totem", "phoenix", "frost", "enchant", "sculk", "aurora", "slash", "pling", "spark", "holy", "bloom", "crimson", "breeze", "shatter", "smoke", "galaxy", "rage", "ripple", "none");
    private String activeEffect = "lightning";
    private List<String> plusEffects = new ArrayList<String>();
    private String animation = "idle";

    public String getActiveEffect() {
        return this.activeEffect;
    }

    public void setActiveEffect(String value) {
        this.activeEffect = EffectManager.normalizeName(value);
    }

    public List<String> getPlusEffects() {
        return List.copyOf(this.plusEffects);
    }

    public void setPlusEffects(List<String> values) {
        this.plusEffects = new ArrayList<String>();
        if (values == null) {
            return;
        }
        for (String value : values) {
            String key = EffectManager.normalizeName(value);
            if (!EFFECT_NAMES.contains(key) || "none".equals(key) || this.plusEffects.contains(key) || key.equals(this.activeEffect)) continue;
            this.plusEffects.add(key);
        }
    }

    public AnimationMode getAnimation() {
        AnimationMode mode = AnimationMode.parse(this.animation);
        return mode == null ? AnimationMode.IDLE : mode;
    }

    public void setAnimation(AnimationMode value) {
        this.animation = value.id();
    }

    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve("killeffectsbygom.json");
    }

    public static KillEffectConfig load() {
        return KillEffectConfig.load(KillEffectConfig.path());
    }

        static KillEffectConfig load(Path file) {
        if (!Files.exists(file, new LinkOption[0])) return new KillEffectConfig();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);){
            KillEffectConfig config = (KillEffectConfig)GSON.fromJson((Reader)reader, KillEffectConfig.class);
            if (config == null) return new KillEffectConfig();
            config.normalize();
            KillEffectConfig killEffectConfig = config;
            return killEffectConfig;
        }
        catch (JsonParseException | IOException e) {
            LOGGER.warn("Could not read killeffect config; using defaults", e);
        }
        return new KillEffectConfig();
    }

    private void normalize() {
        String string = this.activeEffect = this.activeEffect == null ? "lightning" : EffectManager.normalizeName(this.activeEffect);
        if (!EFFECT_NAMES.contains(this.activeEffect)) {
            this.activeEffect = "lightning";
        }
        if (this.plusEffects == null) {
            this.plusEffects = new ArrayList<String>();
        } else {
            ArrayList<String> cleaned = new ArrayList<String>();
            for (String value : this.plusEffects) {
                String key = EffectManager.normalizeName(value);
                if (!EFFECT_NAMES.contains(key) || "none".equals(key) || key.equals(this.activeEffect) || cleaned.contains(key)) continue;
                cleaned.add(key);
            }
            this.plusEffects = cleaned;
        }
        this.animation = this.getAnimation().id();
    }

    public boolean save() {
        return this.save(KillEffectConfig.path());
    }

    boolean save(Path file) {
        try {
            Files.createDirectories(file.toAbsolutePath().getParent(), new FileAttribute[0]);
            try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8, new OpenOption[0]);){
                GSON.toJson((Object)this, (Appendable)writer);
            }
            return true;
        }
        catch (IOException e) {
            LOGGER.warn("Could not save killeffect config", (Throwable)e);
            return false;
        }
    }
}


package com.gom.killeffects.client;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;


import com.gom.killeffects.client.DeathAnimationManager;
import com.gom.killeffects.client.DeathMessageDetector;
import com.gom.killeffects.client.EffectManager;
import com.gom.killeffects.client.KillDetector;
import com.gom.killeffects.client.KillEffectCommand;
import com.gom.killeffects.client.KillEffectConfig;
import com.gom.killeffects.client.effect.AuroraEffect;
import com.gom.killeffects.client.effect.BloodEffect;
import com.gom.killeffects.client.effect.BloomEffect;
import com.gom.killeffects.client.effect.BreezeEffect;
import com.gom.killeffects.client.effect.CrimsonEffect;
import com.gom.killeffects.client.effect.EnchantEffect;
import com.gom.killeffects.client.effect.EnderEffect;
import com.gom.killeffects.client.effect.ExplosiveEffect;
import com.gom.killeffects.client.effect.FireworkEffect;
import com.gom.killeffects.client.effect.FrostEffect;
import com.gom.killeffects.client.effect.GalaxyEffect;
import com.gom.killeffects.client.effect.HeartEffect;
import com.gom.killeffects.client.effect.HolyEffect;
import com.gom.killeffects.client.effect.LightningEffect;
import com.gom.killeffects.client.effect.PhoenixEffect;
import com.gom.killeffects.client.effect.PlingEffect;
import com.gom.killeffects.client.effect.RageEffect;
import com.gom.killeffects.client.effect.RippleEffect;
import com.gom.killeffects.client.effect.Sakura2Effect;
import com.gom.killeffects.client.effect.SakuraEffect;
import com.gom.killeffects.client.effect.SculkEffect;
import com.gom.killeffects.client.effect.ShatterEffect;
import com.gom.killeffects.client.effect.SlashEffect;
import com.gom.killeffects.client.effect.SmokeEffect;
import com.gom.killeffects.client.effect.SoulEffect;
import com.gom.killeffects.client.effect.SparkEffect;
import com.gom.killeffects.client.effect.TotemEffect;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;

public final class KillEffectsClient
implements ClientModInitializer {
    public static final DeathMessageDetector DEATH_MESSAGE_DETECTOR = new DeathMessageDetector();
    public static final EffectManager EFFECT_MANAGER = new EffectManager();
    public static final DeathAnimationManager ANIMATIONS = new DeathAnimationManager();
    public static final KillDetector KILL_DETECTOR = new KillDetector(DEATH_MESSAGE_DETECTOR, EFFECT_MANAGER, ANIMATIONS);

    public void onInitializeClient() {
        EFFECT_MANAGER.register("lightning", new LightningEffect());
        EFFECT_MANAGER.register("blood", new BloodEffect());
        EFFECT_MANAGER.register("explosive", new ExplosiveEffect());
        EFFECT_MANAGER.register("sakura1", new SakuraEffect());
        EFFECT_MANAGER.register("sakura2", new Sakura2Effect());
        EFFECT_MANAGER.register("soul", new SoulEffect());
        EFFECT_MANAGER.register("firework", new FireworkEffect());
        EFFECT_MANAGER.register("ender", new EnderEffect());
        EFFECT_MANAGER.register("heart", new HeartEffect());
        EFFECT_MANAGER.register("totem", new TotemEffect());
        EFFECT_MANAGER.register("phoenix", new PhoenixEffect());
        EFFECT_MANAGER.register("frost", new FrostEffect());
        EFFECT_MANAGER.register("enchant", new EnchantEffect());
        EFFECT_MANAGER.register("sculk", new SculkEffect());
        EFFECT_MANAGER.register("aurora", new AuroraEffect());
        EFFECT_MANAGER.register("slash", new SlashEffect());
        EFFECT_MANAGER.register("pling", new PlingEffect());
        EFFECT_MANAGER.register("spark", new SparkEffect());
        EFFECT_MANAGER.register("holy", new HolyEffect());
        EFFECT_MANAGER.register("bloom", new BloomEffect());
        EFFECT_MANAGER.register("crimson", new CrimsonEffect());
        EFFECT_MANAGER.register("breeze", new BreezeEffect());
        EFFECT_MANAGER.register("shatter", new ShatterEffect());
        EFFECT_MANAGER.register("smoke", new SmokeEffect());
        EFFECT_MANAGER.register("galaxy", new GalaxyEffect());
        EFFECT_MANAGER.register("rage", new RageEffect());
        EFFECT_MANAGER.register("ripple", new RippleEffect());
        KillEffectConfig config = KillEffectConfig.load();
        EFFECT_MANAGER.setActive(config.getActiveEffect());
        EFFECT_MANAGER.setPlus(config.getPlusEffects());
        ANIMATIONS.setMode(config.getAnimation());
        KillEffectCommand.register(EFFECT_MANAGER, config, ANIMATIONS);
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            String victim;
            if (!overlay && (victim = DEATH_MESSAGE_DETECTOR.onChatMessage(message)) != null) {
                KILL_DETECTOR.onKillMessage(victim);
            }
        });
        ClientEntityEvents.ENTITY_UNLOAD.register((entity, world) -> KILL_DETECTOR.onVictimRemoved(entity));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            DEATH_MESSAGE_DETECTOR.prune();
            ANIMATIONS.tick(client);
            KILL_DETECTOR.tick(client);
        });
        LevelRenderEvents.COLLECT_SUBMITS.register(ANIMATIONS::render);
    }
}


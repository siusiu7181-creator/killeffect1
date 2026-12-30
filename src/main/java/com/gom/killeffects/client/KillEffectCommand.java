package com.gom.killeffects.client;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import java.util.concurrent.CompletableFuture;
import com.mojang.brigadier.suggestion.Suggestions;

import net.minecraft.client.Minecraft;

import com.gom.killeffects.client.AnimationMode;
import com.gom.killeffects.client.CommandMessages;
import com.gom.killeffects.client.DeathAnimationManager;
import com.gom.killeffects.client.EffectManager;
import com.gom.killeffects.client.KillEffectConfig;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public final class KillEffectCommand {
    private KillEffectCommand() {
    }

    public static void register(EffectManager effects, KillEffectConfig config, DeathAnimationManager animations) {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registry) -> KillEffectCommand.registerCommands((CommandDispatcher<FabricClientCommandSource>)dispatcher, effects, config, animations));
    }

    static void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher, EffectManager effects, KillEffectConfig config, DeathAnimationManager animations) {
        LiteralArgumentBuilder root = (LiteralArgumentBuilder)ClientCommands.literal((String)"killeffect").executes(ctx -> {
            ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.help(effects.describeSelection(), config.getAnimation().id()));
            return 1;
        });
        root.then(ClientCommands.literal((String)"set").then(ClientCommands.argument((String)"effect", (ArgumentType)StringArgumentType.word()).suggests((ctx, builder) -> suggest(effects.names(), (SuggestionsBuilder)builder)).executes(ctx -> {
            String name = EffectManager.normalizeName(StringArgumentType.getString((CommandContext)ctx, (String)"effect"));
            if (!effects.isRegistered(name)) {
                ((FabricClientCommandSource)ctx.getSource()).sendError(CommandMessages.invalidEffect(name));
                return 0;
            }
            effects.setActive(name);
            config.setActiveEffect(name);
            config.setPlusEffects(effects.getPlus());
            KillEffectCommand.save((FabricClientCommandSource)ctx.getSource(), config);
            ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.effectSet(effects.describeSelection()));
            return 1;
        })));
        root.then(ClientCommands.literal((String)"plus").then(ClientCommands.argument((String)"effect", (ArgumentType)StringArgumentType.word()).suggests((ctx, builder) -> suggest(effects.names(), (SuggestionsBuilder)builder)).executes(ctx -> {
            String name = EffectManager.normalizeName(StringArgumentType.getString((CommandContext)ctx, (String)"effect"));
            if (!effects.isRegistered(name)) {
                ((FabricClientCommandSource)ctx.getSource()).sendError(CommandMessages.invalidEffect(name));
                return 0;
            }
            effects.addPlus(name);
            config.setActiveEffect(effects.getActive());
            config.setPlusEffects(effects.getPlus());
            KillEffectCommand.save((FabricClientCommandSource)ctx.getSource(), config);
            if ("none".equals(name)) {
                ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.plusCleared());
            } else {
                ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.plusAdded(name, effects.describeSelection()));
            }
            return 1;
        })));
        root.then(ClientCommands.literal((String)"animation").then(ClientCommands.argument((String)"mode", (ArgumentType)StringArgumentType.word()).suggests((ctx, builder) -> suggest(AnimationMode.names(), (SuggestionsBuilder)builder)).executes(ctx -> {
            String value = StringArgumentType.getString((CommandContext)ctx, (String)"mode");
            AnimationMode mode = AnimationMode.parse(value);
            if (mode == null) {
                ((FabricClientCommandSource)ctx.getSource()).sendError(CommandMessages.invalidAnimation(value));
                return 0;
            }
            config.setAnimation(mode);
            animations.setMode(mode);
            KillEffectCommand.save((FabricClientCommandSource)ctx.getSource(), config);
            ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.animationSet(mode.id()));
            return 1;
        })));
        root.then(((LiteralArgumentBuilder)ClientCommands.literal((String)"preview").executes(ctx -> {
            Minecraft client = ((FabricClientCommandSource)ctx.getSource()).getClient();
            if (client.player == null || client.level == null) {
                ((FabricClientCommandSource)ctx.getSource()).sendError(CommandMessages.worldRequired());
                return 0;
            }
            animations.preview(client);
            ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.dummySpawned());
            return 1;
        })).then(ClientCommands.literal((String)"none").executes(ctx -> {
            animations.stopPreview();
            ((FabricClientCommandSource)ctx.getSource()).sendFeedback(CommandMessages.previewStopped());
            return 1;
        })));
        dispatcher.register(root);
    }

    private static void save(FabricClientCommandSource source, KillEffectConfig config) {
        if (!config.save()) {
            source.sendError(CommandMessages.configSaveFailed());
        }
    }

    private static CompletableFuture<Suggestions> suggest(Iterable<String> names, SuggestionsBuilder builder) {
        for (String name : names) {
            if (name.startsWith(builder.getRemainingLowerCase())) {
                builder.suggest(name);
            }
        }
        return builder.buildFuture();
    }
}

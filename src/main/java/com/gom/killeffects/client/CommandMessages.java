package com.gom.killeffects.client;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;


public final class CommandMessages {
    private CommandMessages() {
    }

    public static Component help(String effect, String animation) {
        return Component.empty().append((Component)Component.literal((String)"-".repeat(58)).withStyle(ChatFormatting.STRIKETHROUGH)).append("\n").append((Component)Component.literal((String)"Killeffect").withStyle(ChatFormatting.LIGHT_PURPLE)).append((Component)Component.literal((String)" - ").withStyle(ChatFormatting.GRAY)).append((Component)Component.literal((String)"made by \uc131\uc694\ud55c").withStyle(new ChatFormatting[]{ChatFormatting.YELLOW, ChatFormatting.ITALIC})).append((Component)Component.literal((String)" [ ").withStyle(ChatFormatting.GRAY)).append((Component)Component.literal((String)"Effect: ").withStyle(ChatFormatting.DARK_GRAY)).append((Component)Component.literal((String)("(" + effect + ") / ")).withStyle(ChatFormatting.AQUA)).append((Component)Component.literal((String)"Animation: ").withStyle(ChatFormatting.DARK_GRAY)).append((Component)Component.literal((String)("(" + animation + ") ]")).withStyle(ChatFormatting.AQUA)).append((Component)Component.literal((String)"\n/killeffect set <effect|none>\n/killeffect plus <effect|none>\n/killeffect animation <falling|idle|none>\n/killeffect preview\n/killeffect preview none\n").withStyle(ChatFormatting.YELLOW)).append((Component)Component.literal((String)"-".repeat(58)).withStyle(ChatFormatting.STRIKETHROUGH));
    }

    public static MutableComponent prefix() {
        return Component.empty().append((Component)Component.literal((String)"[").withStyle(ChatFormatting.GRAY)).append((Component)Component.literal((String)"KillEffect").withStyle(ChatFormatting.LIGHT_PURPLE)).append((Component)Component.literal((String)"] ").withStyle(ChatFormatting.GRAY));
    }

    public static Component effectSet(String name) {
        return CommandMessages.selection("Effect", name);
    }

    public static Component plusAdded(String name, String selection) {
        return CommandMessages.prefix().append((Component)Component.literal((String)"Stacked ").withStyle(ChatFormatting.GREEN)).append((Component)Component.literal((String)("[" + name + "]")).withStyle(new ChatFormatting[]{ChatFormatting.GREEN, ChatFormatting.BOLD})).append((Component)Component.literal((String)" \u2192 ").withStyle(ChatFormatting.GRAY)).append((Component)Component.literal((String)selection).withStyle(ChatFormatting.AQUA));
    }

    public static Component plusCleared() {
        return CommandMessages.prefix().append((Component)Component.literal((String)"All kill effects cleared.").withStyle(ChatFormatting.GREEN));
    }

    public static Component animationSet(String name) {
        return CommandMessages.selection("Animation", name);
    }

    private static Component selection(String label, String name) {
        return CommandMessages.prefix().append((Component)Component.literal((String)(label + " has been set to ")).withStyle(ChatFormatting.GREEN)).append((Component)Component.literal((String)("[" + name + "]")).withStyle(new ChatFormatting[]{ChatFormatting.GREEN, ChatFormatting.BOLD}));
    }

    public static Component dummySpawned() {
        return CommandMessages.prefix().append((Component)Component.literal((String)"Preview dummy ready (auto-respawns until /killeffect preview none).").withStyle(ChatFormatting.GREEN));
    }

    public static Component previewStopped() {
        return CommandMessages.prefix().append((Component)Component.literal((String)"Preview cleared.").withStyle(ChatFormatting.GREEN));
    }

    public static Component invalidEffect(String name) {
        return CommandMessages.error("Unknown effect: ").append((Component)Component.literal((String)("[" + name + "]")).withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})).append((Component)Component.literal((String)". Use tab-complete or /killeffect for the list.").withStyle(ChatFormatting.RED));
    }

    public static Component invalidAnimation(String name) {
        return CommandMessages.invalidSelection("animation", name, "falling, idle, none");
    }

    private static Component invalidSelection(String label, String name, String choices) {
        return CommandMessages.error("Unknown " + label + ": ").append((Component)Component.literal((String)("[" + name + "]")).withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})).append((Component)Component.literal((String)(". Choose from: " + choices + ".")).withStyle(ChatFormatting.RED));
    }

    public static Component worldRequired() {
        return CommandMessages.error("Join a world before using this command.");
    }

    public static Component configSaveFailed() {
        return CommandMessages.error("Settings have been applied, but could not be saved to file.");
    }

    private static MutableComponent error(String message) {
        return CommandMessages.prefix().append((Component)Component.literal((String)message).withStyle(ChatFormatting.RED));
    }
}


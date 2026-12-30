package com.gom.killeffects.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DeathMessageDetector {
    private static final long CONFIRM_WINDOW_MS = 3000L;
    private static final Pattern[] KILL_PATTERNS = new Pattern[]{Pattern.compile("^(.+?) was slain by (.+?)(?: using .+)?$"), Pattern.compile("^(.+?) was shot by (.+?)(?: using .+)?$"), Pattern.compile("^(.+?) was fireballed by (.+?)$"), Pattern.compile("^(.+?) was killed by (.+?)$"), Pattern.compile("^(.+?) was killed trying to hurt (.+?)$"), Pattern.compile("^(.+?) walked into (.+?)'s attack$"), Pattern.compile("^(.+?) was impaled by (.+?)$"), Pattern.compile("^(.+?) was skewered by (.+?)'s trident$")};
    private final Map<String, Long> confirmedVictimNames = new ConcurrentHashMap<String, Long>();

    public String onChatMessage(Component message) {
        TranslatableContents translated;
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            return null;
        }
        String localName = client.player.getGameProfile().name();
        if (message.getContents() instanceof TranslatableContents translated && translated.getKey().startsWith("death.") && translated.getArgs().length >= 2) {
            Object[] args = translated.getArgs();
            String victim = args[0] instanceof Component c ? c.getString() : String.valueOf(args[0]);
            String killer = args[1] instanceof Component c ? c.getString() : String.valueOf(args[1]);
            if (localName.equals(killer)) {
                this.confirmedVictimNames.put(victim, System.currentTimeMillis());
                return victim;
            }
        }
        String text = message.getString();
        for (Pattern pattern : KILL_PATTERNS) {
            Matcher matcher = pattern.matcher(text);
            if (!matcher.matches()) continue;
            String victimName = matcher.group(1).trim();
            String killerName = matcher.group(2).trim();
            if (killerName.equals(localName)) {
                this.confirmedVictimNames.put(victimName, System.currentTimeMillis());
                return victimName;
            }
            return null;
        }
        return null;
    }

    public boolean isConfirmedKill(String victimName) {
        Long timestamp = this.confirmedVictimNames.get(victimName);
        return timestamp != null && System.currentTimeMillis() - timestamp <= 3000L;
    }

    public void forget(String victimName) {
        this.confirmedVictimNames.remove(victimName);
    }

    public void clear() {
        this.confirmedVictimNames.clear();
    }

    public void prune() {
        long now = System.currentTimeMillis();
        this.confirmedVictimNames.entrySet().removeIf(entry -> now - (Long)entry.getValue() > 3000L);
    }
}


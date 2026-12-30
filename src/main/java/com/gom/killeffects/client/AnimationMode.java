package com.gom.killeffects.client;


import java.util.List;
import java.util.Locale;

public enum AnimationMode {
    FALLING,
    IDLE,
    NONE;


    public String id() {
        return this.name().toLowerCase(Locale.ROOT);
    }

    public static List<String> names() {
        return List.of("falling", "idle", "none");
    }

    public static AnimationMode parse(String value) {
        if (value == null) {
            return null;
        }
        for (AnimationMode mode : AnimationMode.values()) {
            if (!mode.id().equalsIgnoreCase(value)) continue;
            return mode;
        }
        return null;
    }
}


package com.gom.killeffects.client;


public enum DamageAttribution {
    LOCAL,
    OTHER,
    ENVIRONMENT;


    public static DamageAttribution fromEntityIds(int localPlayer, int cause, int direct) {
        if (cause != localPlayer && direct != localPlayer) {
            return cause < 0 && direct < 0 ? ENVIRONMENT : OTHER;
        }
        return LOCAL;
    }
}


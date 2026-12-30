package com.gom.killeffects.client;


public final class ThunderSuppressor {
    private static final long WINDOW_MS = 500L;
    private static volatile long suppressUntil = 0L;

    private ThunderSuppressor() {
    }

    public static void suppressNextThunder() {
        suppressUntil = System.currentTimeMillis() + 500L;
    }

    public static boolean isSuppressed() {
        return System.currentTimeMillis() <= suppressUntil;
    }
}


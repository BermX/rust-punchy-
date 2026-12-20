package dev.punchy;

import java.nio.file.Files;
import java.nio.file.Path;

public final class NativePunch {
    private static boolean loaded = false;

    private NativePunch() {}

    public static void loadIfPresent(Path dll) {
        try {
            Files.createDirectories(dll.getParent());
            if (Files.isRegularFile(dll)) {
                System.load(dll.toAbsolutePath().toString());
                loaded = true;
                PunchyLog.info("Rust core loaded.");
            } else {
                PunchyLog.info("Rust DLL not found; Java fallback enabled.");
            }
        } catch (Throwable error) {
            loaded = false;
            PunchyLog.warn("Could not load Rust core; Java fallback enabled: " + error);
        }
    }

    public static float curve(float progress, float intensity) {
        if (loaded) {
            try {
                return curveNative(progress, intensity);
            } catch (Throwable ignored) {
                loaded = false;
            }
        }
        float t = Math.max(0.0f, Math.min(1.0f, progress));
        float attack = 1.0f - (float)Math.pow(1.0f - t, 3.0);
        return Math.max(0.0f, Math.min(1.0f, attack * (1.0f - t) * intensity));
    }

    private static native float curveNative(float progress, float intensity);
}

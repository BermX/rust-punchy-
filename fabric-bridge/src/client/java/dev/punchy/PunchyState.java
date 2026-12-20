package dev.punchy;

public final class PunchyState {
    private static volatile float progress = 1.0f;

    private PunchyState() {}

    public static void setProgress(float value) {
        progress = Math.max(0.0f, Math.min(1.0f, value));
    }

    public static float getProgress() {
        return progress;
    }

    public static float getPunchOffset(float progressValue, float intensity) {
        return NativePunch.curve(progressValue, intensity);
    }
}

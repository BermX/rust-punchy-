package dev.punchy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public final class PunchyClient implements ClientModInitializer {
    private static boolean wasAttackDown = false;
    private static float animationTicks = 1.0f;

    @Override
    public void onInitializeClient() {
        NativePunch.loadIfPresent(
            FabricLoader.getInstance().getConfigDir().resolve("punchy").resolve("punchy_core.dll")
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) {
                wasAttackDown = false;
                animationTicks = 1.0f;
                return;
            }

            boolean down = client.options.keyAttack.isDown();
            if (down && !wasAttackDown) {
                animationTicks = 0.0f;
            }
            wasAttackDown = down;
            animationTicks = Math.min(1.0f, animationTicks + 0.12f);
            PunchyState.setProgress(animationTicks);
        });
    }
}

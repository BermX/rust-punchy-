package dev.punchy.mixin;

import dev.punchy.PunchyState;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * First-person hook: smooths the swingProgress argument before vanilla renders
 * the arm. If the target method signature differs in a later 26.3 mapping,
 * update the method selector after inspecting ItemInHandRenderer.
 */
@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {
    @ModifyVariable(
        method = "renderPlayerArm",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 0,
        require = 0
    )
    private float punchy$smoothFirstPersonSwing(float swingProgress) {
        float p = Math.max(0.0f, Math.min(1.0f, swingProgress));
        float eased = p * p * (3.0f - 2.0f * p);
        return Math.max(0.0f, Math.min(1.0f, eased));
    }
}

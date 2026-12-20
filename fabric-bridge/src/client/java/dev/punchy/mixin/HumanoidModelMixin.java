package dev.punchy.mixin;

import dev.punchy.PunchyState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds a subtle shoulder/arm follow-through to the normal third-person swing.
 * The target signature may need updating if 26.3 mappings rename setupAnim.
 */
@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin<T extends LivingEntity> {
    @Shadow public net.minecraft.client.model.geom.ModelPart rightArm;
    @Shadow public net.minecraft.client.model.geom.ModelPart leftArm;

    @Inject(method = "setupAnim", at = @At("TAIL"), require = 0)
    private void punchy$afterSetup(T entity, CallbackInfo ci) {
        if (!(entity instanceof Player) || !entity.swinging) return;

        float swing = entity.getAttackAnim(1.0f);
        float envelope = (float)Math.sin(Math.sqrt(Math.max(0.0f, swing)) * Math.PI);
        float smooth = PunchyState.getPunchOffset(1.0f - Math.max(0.0f, Math.min(1.0f, swing)), 1.0f);
        float amount = envelope * (0.08f + smooth * 0.12f);

        this.rightArm.xRot -= amount;
        this.rightArm.zRot -= amount * 0.18f;
    }
}

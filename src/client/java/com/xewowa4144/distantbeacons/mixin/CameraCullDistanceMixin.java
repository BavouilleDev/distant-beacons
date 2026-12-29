package com.xewowa4144.distantbeacons.mixin;

import com.xewowa4144.distantbeacons.DistantBeaconsConfig;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Extend only the culling projection, not the actual vanilla view distance. */
@Mixin(GameRenderer.class)
public abstract class CameraCullDistanceMixin {
    @Inject(method = "getProjectionMatrixForCulling", at = @At("RETURN"))
    private void distantbeacons$extendCullDistance(float fov, CallbackInfoReturnable<Matrix4f> cir) {
        Matrix4f projection = cir.getReturnValue();
        float near = GameRenderer.PROJECTION_Z_NEAR;
        float far = Math.max(((GameRenderer)(Object)this).getDepthFar(), DistantBeaconsConfig.cullDistance);
        projection.m22(-(far + near) / (far - near));
        projection.m32(-(2.0f * far * near) / (far - near));
    }
}

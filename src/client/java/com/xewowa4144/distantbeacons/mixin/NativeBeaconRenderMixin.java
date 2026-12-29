package com.xewowa4144.distantbeacons.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.xewowa4144.distantbeacons.BeaconBeamRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.blockentity.state.BeaconRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Never assume that a loaded beacon's vanilla state contains beam sections. */
@Mixin(BeaconRenderer.class)
public abstract class NativeBeaconRenderMixin {
    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/BeaconRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
    private void distantbeacons$avoidDuplicate(BeaconRenderState state, PoseStack poses, SubmitNodeCollector queue, CameraRenderState camera, CallbackInfo ci) {
        if (BeaconBeamRenderer.wasSubmitted(state.blockPos)) ci.cancel();
    }
}

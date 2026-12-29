package com.xewowa4144.distantbeacons.mixin.voxy;

import com.xewowa4144.distantbeacons.VoxyBeaconRenderer;
import me.cortex.voxy.client.core.RenderProperties;
import me.cortex.voxy.client.core.rendering.section.backend.mdic.MDICViewport;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Voxy 0.2.16's MDIC pass also covers deferred Iris translucency. */
@Pseudo
@Mixin(targets = "me.cortex.voxy.client.core.rendering.section.backend.mdic.MDICSectionRenderer", remap = false)
public abstract class VoxyBeaconRenderMixin {
    @Inject(method = "renderTranslucent(Lme/cortex/voxy/client/core/rendering/section/backend/mdic/MDICViewport;)V",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/ARBIndirectParameters;glMultiDrawElementsIndirectCountARB(IIJJII)V", shift = At.Shift.AFTER),
        require = 0)
    private void distantbeacons$renderVoxyBeams(MDICViewport viewport, CallbackInfo ci) {
        VoxyBeaconRenderer.render(viewport, RenderProperties.getRenderProperties().closerEqualDepthCompare());
    }
}

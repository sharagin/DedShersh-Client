package com.dedshersh.client.mixin;

import com.dedshersh.client.DedShershClient;
import com.dedshersh.client.module.impl.NoHurtCamModule;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void onHurtCam(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        if (DedShershClient.MODULE_MANAGER == null) return;
        NoHurtCamModule mod = DedShershClient.MODULE_MANAGER.getModule(NoHurtCamModule.class);
        if (mod != null && mod.isEnabled()) {
            ci.cancel();
        }
    }
}

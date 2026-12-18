package com.dedshersh.client.mixin;

import com.dedshersh.client.DedShershClient;
import com.dedshersh.client.module.impl.FastPlaceModule;
import com.dedshersh.client.ui.HoneyTitleScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @Shadow
    private int itemUseCooldown;

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        if (DedShershClient.MODULE_MANAGER == null) return;
        FastPlaceModule fastPlace = DedShershClient.MODULE_MANAGER.getModule(FastPlaceModule.class);
        if (fastPlace != null && fastPlace.isEnabled()) {
            this.itemUseCooldown = 0;
        }
    }

    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen replaceTitleScreen(Screen screen) {
        if (screen instanceof TitleScreen) {
            return new HoneyTitleScreen();
        }
        return screen;
    }
}

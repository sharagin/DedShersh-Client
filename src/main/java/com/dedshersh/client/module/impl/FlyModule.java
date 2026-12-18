package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class FlyModule extends Module {
    public final NumberSetting speed = addSetting(new NumberSetting("Speed", 0.08, 0.05, 0.5, 0.01));

    public FlyModule() {
        super("Fly", "Свободный полёт с настройкой скорости", Category.MOVEMENT, GLFW.GLFW_KEY_G);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) return;
        client.player.getAbilities().allowFlying = true;
        client.player.getAbilities().flying = true;
        client.player.getAbilities().setFlySpeed(speed.getValue().floatValue());
    }

    @Override
    public void onDisable() {
        if (mc.player != null && !mc.player.isCreative() && !mc.player.isSpectator()) {
            mc.player.getAbilities().flying = false;
            mc.player.getAbilities().allowFlying = false;
            mc.player.getAbilities().setFlySpeed(0.05f);
        }
    }
}

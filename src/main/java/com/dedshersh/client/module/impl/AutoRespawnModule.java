package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class AutoRespawnModule extends Module {
    public AutoRespawnModule() {
        super("AutoRespawn", "Мгновенное возрождение после смерти", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player != null && client.player.isDead()) {
            client.player.requestRespawn();
            client.setScreen(null);
        }
    }
}

package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class AntiAfkModule extends Module {
    private int ticks = 0;

    public AntiAfkModule() {
        super("AntiAFK", "Не даёт серверу кикнуть за бездействие", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) return;
        ticks++;
        if (ticks >= 100) {
            ticks = 0;
            client.player.swingHand(Hand.MAIN_HAND);
            if (client.player.isOnGround()) {
                client.player.jump();
            }
        }
    }
}

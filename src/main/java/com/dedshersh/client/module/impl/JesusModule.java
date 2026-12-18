package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class JesusModule extends Module {
    public JesusModule() {
        super("Jesus", "Позволяет держаться и бегать по воде", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) return;
        if (client.player.isTouchingWater() && !client.player.isSneaking()) {
            Vec3d vel = client.player.getVelocity();
            client.player.setVelocity(vel.x, 0.11, vel.z);
        }
    }
}

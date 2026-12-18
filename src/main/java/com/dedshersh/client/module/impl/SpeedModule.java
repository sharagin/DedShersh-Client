package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class SpeedModule extends Module {
    public final NumberSetting multiplier = addSetting(new NumberSetting("Boost", 1.25, 1.05, 2.5, 0.05));

    public SpeedModule() {
        super("Speed", "Ускоряет горизонтальное передвижение", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || !client.player.isOnGround()) return;
        if (client.player.forwardSpeed != 0 || client.player.sidewaysSpeed != 0) {
            Vec3d vel = client.player.getVelocity();
            double boost = multiplier.getValue();
            client.player.setVelocity(vel.x * boost, vel.y, vel.z * boost);
        }
    }
}

package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.lwjgl.glfw.GLFW;

public class CriticalsModule extends Module {
    public CriticalsModule() {
        super("Criticals", "Отправляет пакеты крита при ударе с земли", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.getNetworkHandler() == null) return;
        if (client.options.attackKey.isPressed() && client.player.isOnGround() && client.player.handSwinging) {
            double x = client.player.getX();
            double y = client.player.getY();
            double z = client.player.getZ();
            boolean hc = client.player.horizontalCollision;
            client.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y + 0.0625, z, false, hc));
            client.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y, z, false, hc));
        }
    }
}

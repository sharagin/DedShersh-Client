package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.BooleanSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.lwjgl.glfw.GLFW;

public class EspModule extends Module {
    public final BooleanSetting players = addSetting(new BooleanSetting("Players", true));
    public final BooleanSetting hostiles = addSetting(new BooleanSetting("Hostiles", true));

    public EspModule() {
        super("ESP", "Простая подсветка контуров игроков и мобов", Category.RENDER, GLFW.GLFW_KEY_H);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.world == null || client.player == null) return;
        for (Entity entity : client.world.getEntities()) {
            if (entity == client.player) continue;
            boolean shouldGlow = (entity instanceof PlayerEntity && players.getValue())
                    || (entity instanceof HostileEntity && hostiles.getValue());
            entity.setGlowing(shouldGlow);
        }
    }

    @Override
    public void onDisable() {
        if (mc.world == null) return;
        for (Entity entity : mc.world.getEntities()) {
            entity.setGlowing(false);
        }
    }
}

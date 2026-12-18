package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.BooleanSetting;
import com.dedshersh.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

import java.util.Comparator;
import java.util.stream.StreamSupport;

public class KillAuraModule extends Module {
    public final NumberSetting range = addSetting(new NumberSetting("Range", 4.2, 2.5, 6.0, 0.1));
    public final BooleanSetting players = addSetting(new BooleanSetting("Players", true));
    public final BooleanSetting mobs = addSetting(new BooleanSetting("Hostiles", true));
    public final BooleanSetting crits = addSetting(new BooleanSetting("AutoCrit", false));

    public KillAuraModule() {
        super("KillAura", "Автоматически атакует ближайшие цели", Category.COMBAT, GLFW.GLFW_KEY_R);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null || client.interactionManager == null) return;
        if (client.player.getAttackCooldownProgress(0.5f) < 1.0f) return;

        double maxRange = range.getValue();

        Entity target = StreamSupport.stream(client.world.getEntities().spliterator(), false)
                .filter(e -> e instanceof LivingEntity)
                .filter(e -> e != client.player && e.isAlive())
                .filter(e -> client.player.distanceTo(e) <= maxRange)
                .filter(this::isValidTarget)
                .min(Comparator.comparingDouble(e -> client.player.distanceTo(e)))
                .orElse(null);

        if (target != null) {
            if (crits.getValue() && client.player.isOnGround() && client.getNetworkHandler() != null) {
                double x = client.player.getX();
                double y = client.player.getY();
                double z = client.player.getZ();
                boolean hc = client.player.horizontalCollision;
                client.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y + 0.0625, z, false, hc));
                client.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y, z, false, hc));
            }
            client.interactionManager.attackEntity(client.player, target);
            client.player.swingHand(Hand.MAIN_HAND);
        }
    }

    private boolean isValidTarget(Entity entity) {
        if (entity instanceof PlayerEntity && players.getValue()) return true;
        return entity instanceof HostileEntity && mobs.getValue();
    }
}

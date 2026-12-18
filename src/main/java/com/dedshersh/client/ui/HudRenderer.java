package com.dedshersh.client.ui;

import com.dedshersh.client.DedShershClient;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.impl.HudModule;
import com.dedshersh.client.module.impl.TargetHudModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

import java.util.Comparator;
import java.util.List;

public final class HudRenderer {
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD
    };

    private HudRenderer() {}

    public static void render(DrawContext ctx, MinecraftClient mc) {
        HudModule hud = DedShershClient.MODULE_MANAGER.getModule(HudModule.class);
        TextRenderer tr = mc.textRenderer;
        int screenWidth = mc.getWindow().getScaledWidth();
        int screenHeight = mc.getWindow().getScaledHeight();

        if (hud != null && hud.isEnabled()) {
            // 1. Watermark Pill with Logo
            boolean showLogo = hud.showLogo.getValue();
            String title = DedShershClient.NAME + " ";
            String ver = DedShershClient.VERSION;
            String extra = "";
            if (hud.showFps.getValue()) {
                extra += " | " + mc.getCurrentFps() + " FPS";
            }
            if (hud.showCoords.getValue() && mc.player != null) {
                extra += String.format(" | XYZ: %d %d %d",
                        (int) mc.player.getX(), (int) mc.player.getY(), (int) mc.player.getZ());
            }

            int logoPad = showLogo ? 22 : 0;
            int totalW = HoneyTheme.width(tr, title + ver + extra) + 16 + logoPad;
            int boxX = 8;
            int boxY = 8;
            int boxH = 22;

            HoneyTheme.drawGlassPanel(ctx, boxX, boxY, totalW, boxH, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_GLASS);
            ctx.fill(boxX, boxY, boxX + 3, boxY + boxH, HoneyTheme.getAnimatedHoneyColor(0));

            int textX = boxX + 8;
            if (showLogo) {
                HoneyTheme.drawLogo(ctx, DedShershClient.LOGO_TEXTURE, boxX + 6, boxY + 3, 16);
                textX = boxX + 26;
            }

            int textY = boxY + 7;
            HoneyTheme.drawText(ctx, tr, title, textX, textY, HoneyTheme.HONEY_NECTAR);
            textX += HoneyTheme.width(tr, title);
            HoneyTheme.drawText(ctx, tr, ver, textX, textY, HoneyTheme.HONEY_GOLD);
            textX += HoneyTheme.width(tr, ver);
            if (!extra.isEmpty()) {
                HoneyTheme.drawText(ctx, tr, extra, textX, textY, HoneyTheme.TEXT_PRIMARY);
            }

            // 2. ArrayList (Top-Right)
            if (hud.showArrayList.getValue()) {
                List<Module> active = DedShershClient.MODULE_MANAGER.getEnabledModules();
                active.sort(Comparator.comparingInt((Module m) -> HoneyTheme.width(tr, m.getName())).reversed());

                int yOffset = 8;
                int idx = 0;
                for (Module mod : active) {
                    String name = mod.getName();
                    int w = HoneyTheme.width(tr, name) + 12;
                    int x = screenWidth - w - 8;
                    int accent = HoneyTheme.getAnimatedHoneyColor(idx);

                    ctx.fill(x, yOffset, x + w, yOffset + 14, HoneyTheme.PANEL_BG);
                    ctx.fill(x + w - 2, yOffset, x + w, yOffset + 14, accent);
                    HoneyTheme.drawText(ctx, tr, name, x + 5, yOffset + 3, accent);

                    yOffset += 15;
                    idx++;
                }
            }

            // 3. Simple ArmorHUD (Bottom-Right)
            if (hud.showArmor.getValue() && mc.player != null) {
                int ax = screenWidth - 78;
                int ay = screenHeight - 26;
                HoneyTheme.drawGlassPanel(ctx, ax - 4, ay - 3, 74, 22, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_SUBTLE);
                int slotX = ax;
                for (EquipmentSlot slot : ARMOR_SLOTS) {
                    ItemStack armor = mc.player.getEquippedStack(slot);
                    if (!armor.isEmpty()) {
                        ctx.drawItem(armor, slotX, ay);
                        ctx.drawStackOverlay(tr, armor, slotX, ay);
                    }
                    slotX += 17;
                }
            }
        }

        // 4. TargetHUD (Center-Bottom-Right)
        TargetHudModule targetHud = DedShershClient.MODULE_MANAGER.getModule(TargetHudModule.class);
        if (targetHud != null && targetHud.isEnabled() && mc.player != null) {
            LivingEntity target = getTarget(mc);
            if (target != null) {
                int w = 136;
                int h = 38;
                int x = screenWidth / 2 + 18;
                int y = screenHeight / 2 + 16;

                HoneyTheme.drawGlassPanel(ctx, x, y, w, h, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_GLASS);
                ctx.fill(x, y, x + 3, y + h, HoneyTheme.HONEY_GOLD);

                String name = target.getName().getString();
                if (name.length() > 16) name = name.substring(0, 16);
                float hp = Math.max(0, target.getHealth());
                float maxHp = Math.max(1, target.getMaxHealth());
                float ratio = Math.min(1.0f, hp / maxHp);

                HoneyTheme.drawText(ctx, tr, name, x + 8, y + 6, HoneyTheme.HONEY_NECTAR);
                String info = String.format("HP: %.1f  |  %.1fm", hp, mc.player.distanceTo(target));
                HoneyTheme.drawText(ctx, tr, info, x + 8, y + 17, HoneyTheme.TEXT_MUTED);

                int barX = x + 8;
                int barY = y + 29;
                int barW = w - 16;
                ctx.fill(barX, barY, barX + barW, barY + 4, 0x88000000);
                ctx.fill(barX, barY, barX + (int) (barW * ratio), barY + 4, HoneyTheme.HONEY_GOLD);
            }
        }
    }

    private static LivingEntity getTarget(MinecraftClient mc) {
        if (mc.crosshairTarget != null && mc.crosshairTarget.getType() == HitResult.Type.ENTITY) {
            Entity e = ((EntityHitResult) mc.crosshairTarget).getEntity();
            if (e instanceof LivingEntity && e.isAlive() && e != mc.player) {
                return (LivingEntity) e;
            }
        }
        return null;
    }
}

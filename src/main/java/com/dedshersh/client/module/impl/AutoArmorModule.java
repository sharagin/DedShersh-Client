package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class AutoArmorModule extends Module {
    private int timer = 0;

    public AutoArmorModule() {
        super("AutoArmor", "Автоматически надевает броню из инвентаря", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null || client.currentScreen != null) return;
        if (timer++ < 6) return;
        timer = 0;

        for (int i = 0; i < 36; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            EquippableComponent equip = stack.get(DataComponentTypes.EQUIPPABLE);
            if (equip == null) continue;

            EquipmentSlot slot = equip.slot();
            if (!slot.isArmorSlot()) continue;

            ItemStack equipped = client.player.getEquippedStack(slot);
            if (equipped.isEmpty()) {
                int invSlot = i < 9 ? i + 36 : i;
                client.interactionManager.clickSlot(
                        client.player.playerScreenHandler.syncId,
                        invSlot,
                        0,
                        SlotActionType.QUICK_MOVE,
                        client.player
                );
                return;
            }
        }
    }
}

package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import org.lwjgl.glfw.GLFW;

public class AutoEatModule extends Module {
    public final NumberSetting minHunger = addSetting(new NumberSetting("Hunger", 14.0, 4.0, 19.0, 1.0));
    private int previousSlot = -1;
    private boolean eating = false;

    public AutoEatModule() {
        super("AutoEat", "Автоматически ест еду из хотбара при голоде", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) return;

        if (client.player.getHungerManager().getFoodLevel() <= minHunger.getValue()) {
            int foodSlot = findFoodSlot(client);
            if (foodSlot != -1) {
                if (!eating) {
                    previousSlot = client.player.getInventory().getSelectedSlot();
                    eating = true;
                }
                client.player.getInventory().setSelectedSlot(foodSlot);
                client.options.useKey.setPressed(true);
            }
        } else if (eating) {
            client.options.useKey.setPressed(false);
            if (previousSlot != -1) {
                client.player.getInventory().setSelectedSlot(previousSlot);
            }
            eating = false;
        }
    }

    private int findFoodSlot(MinecraftClient client) {
        for (int i = 0; i < 9; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            if (stack.contains(DataComponentTypes.FOOD)) return i;
        }
        return -1;
    }

    @Override
    public void onDisable() {
        if (eating && mc.options != null) {
            mc.options.useKey.setPressed(false);
            eating = false;
        }
    }
}

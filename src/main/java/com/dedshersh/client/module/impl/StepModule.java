package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import org.lwjgl.glfw.GLFW;

public class StepModule extends Module {
    public final NumberSetting height = addSetting(new NumberSetting("Height", 1.5, 1.0, 2.5, 0.5));

    public StepModule() {
        super("Step", "Зашагивание на высокие блоки без прыжка", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) return;
        EntityAttributeInstance attr = client.player.getAttributeInstance(EntityAttributes.STEP_HEIGHT);
        if (attr != null) {
            attr.setBaseValue(height.getValue());
        }
    }

    @Override
    public void onDisable() {
        if (mc.player == null) return;
        EntityAttributeInstance attr = mc.player.getAttributeInstance(EntityAttributes.STEP_HEIGHT);
        if (attr != null) {
            attr.setBaseValue(0.6);
        }
    }
}

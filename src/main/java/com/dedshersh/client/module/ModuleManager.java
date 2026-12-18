package com.dedshersh.client.module;

import com.dedshersh.client.module.impl.*;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    private final Map<Integer, Boolean> keyStates = new HashMap<>();

    public ModuleManager() {
        // Combat
        modules.add(new KillAuraModule());
        modules.add(new TriggerBotModule());
        modules.add(new CriticalsModule());
        modules.add(new AutoArmorModule());

        // Movement
        modules.add(new AutoSprintModule());
        modules.add(new FlyModule());
        modules.add(new SpeedModule());
        modules.add(new NoFallModule());
        modules.add(new StepModule());
        modules.add(new JesusModule());

        // Render
        modules.add(new HudModule());
        modules.add(new TargetHudModule());
        modules.add(new EspModule());
        modules.add(new FullbrightModule());
        modules.add(new NoHurtCamModule());

        // Player
        modules.add(new FastPlaceModule());
        modules.add(new AutoRespawnModule());
        modules.add(new AutoEatModule());
        modules.add(new AntiAfkModule());
    }

    public void onTick(MinecraftClient client) {
        long window = client.getWindow().getHandle();

        for (Module module : modules) {
            int key = module.getKeyCode();
            if (key != GLFW.GLFW_KEY_UNKNOWN && client.currentScreen == null) {
                boolean pressed = GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;
                boolean wasPressed = keyStates.getOrDefault(key, false);
                if (pressed && !wasPressed) {
                    module.toggle();
                }
                keyStates.put(key, pressed);
            }

            if (module.isEnabled()) {
                module.onTick(client);
            }
        }
    }

    public List<Module> getModules() { return modules; }

    public List<Module> getByCategory(Category category) {
        return modules.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public List<Module> getEnabledModules() {
        return modules.stream().filter(Module::isEnabled).collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public <T extends Module> T getModule(Class<T> clazz) {
        for (Module module : modules) {
            if (module.getClass() == clazz) return (T) module;
        }
        return null;
    }
}

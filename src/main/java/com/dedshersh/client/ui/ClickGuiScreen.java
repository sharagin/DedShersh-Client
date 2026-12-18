package com.dedshersh.client.ui;

import com.dedshersh.client.DedShershClient;
import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.BooleanSetting;
import com.dedshersh.client.module.setting.NumberSetting;
import com.dedshersh.client.module.setting.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 132;
    private static final int HEADER_HEIGHT = 21;
    private static final int ROW_HEIGHT = 18;
    private static final int SETTING_HEIGHT = 16;

    private final List<CategoryPanel> panels = new ArrayList<>();
    private final Set<Module> expandedModules = new HashSet<>();
    private String hoveredDescription = "";

    public ClickGuiScreen() {
        super(Text.literal(DedShershClient.NAME));

        int startX = 24;
        for (Category category : Category.values()) {
            panels.add(new CategoryPanel(category, startX, 46));
            startX += PANEL_WIDTH + 14;
        }
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, HoneyTheme.SCREEN_TINT);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        hoveredDescription = "";

        String hint = DedShershClient.NAME + " " + DedShershClient.VERSION + "  •  ЛКМ: Вкл/Выкл  |  ПКМ: Настройки";
        int hintW = HoneyTheme.width(this.textRenderer, hint) + 42;
        int hintX = (this.width - hintW) / 2;
        int hintY = 8;
        int hintH = 26;

        HoneyTheme.drawGlassPanel(context, hintX, hintY, hintW, hintH, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_GLASS);
        HoneyTheme.drawLogo(context, DedShershClient.LOGO_TEXTURE, hintX + 6, hintY + 3, 20);
        HoneyTheme.drawText(context, this.textRenderer, hint, hintX + 32, hintY + 9, HoneyTheme.HONEY_NECTAR);

        for (CategoryPanel panel : panels) {
            panel.render(context, mouseX, mouseY);
        }

        if (!hoveredDescription.isEmpty()) {
            int dw = HoneyTheme.width(this.textRenderer, hoveredDescription) + 20;
            int dx = (this.width - dw) / 2;
            int dy = this.height - 26;
            HoneyTheme.drawGlassPanel(context, dx, dy, dw, 18, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_SUBTLE);
            HoneyTheme.drawCenteredText(context, this.textRenderer, hoveredDescription, this.width / 2, dy + 5, HoneyTheme.TEXT_PRIMARY);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (CategoryPanel panel : panels) {
            if (panel.mouseClicked(mouseX, mouseY, button)) return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (CategoryPanel panel : panels) panel.dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        for (CategoryPanel panel : panels) {
            if (panel.dragging) {
                panel.x = (int) (mouseX - panel.dragOffsetX);
                panel.y = (int) (mouseY - panel.dragOffsetY);
                return true;
            }
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private class CategoryPanel {
        final Category category;
        int x, y;
        boolean dragging = false;
        double dragOffsetX, dragOffsetY;

        CategoryPanel(Category category, int x, int y) {
            this.category = category;
            this.x = x;
            this.y = y;
        }

        void render(DrawContext ctx, int mouseX, int mouseY) {
            List<Module> mods = DedShershClient.MODULE_MANAGER.getByCategory(category);

            int totalHeight = HEADER_HEIGHT;
            for (Module mod : mods) {
                totalHeight += ROW_HEIGHT;
                if (expandedModules.contains(mod)) {
                    totalHeight += mod.getSettings().size() * SETTING_HEIGHT;
                }
            }

            HoneyTheme.drawGlassPanel(ctx, x, y, PANEL_WIDTH, totalHeight, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_GLASS);

            ctx.fill(x + 1, y + 1, x + PANEL_WIDTH - 1, y + HEADER_HEIGHT, HoneyTheme.HEADER_BG);
            ctx.fill(x + 1, y + HEADER_HEIGHT - 1, x + PANEL_WIDTH - 1, y + HEADER_HEIGHT, HoneyTheme.HONEY_AMBER);
            HoneyTheme.drawText(ctx, textRenderer, category.getTitle().toUpperCase(), x + 8, y + 6, HoneyTheme.HONEY_NECTAR);

            int curY = y + HEADER_HEIGHT;
            for (Module mod : mods) {
                boolean hovered = isInside(mouseX, mouseY, x, curY, PANEL_WIDTH, ROW_HEIGHT);
                if (hovered) hoveredDescription = mod.getName() + " — " + mod.getDescription();

                int rowBg = mod.isEnabled()
                        ? HoneyTheme.MODULE_ACTIVE_BG
                        : (hovered ? HoneyTheme.MODULE_HOVER_BG : HoneyTheme.MODULE_IDLE_BG);

                ctx.fill(x + 1, curY, x + PANEL_WIDTH - 1, curY + ROW_HEIGHT, rowBg);

                if (mod.isEnabled()) {
                    ctx.fill(x + 1, curY, x + 3, curY + ROW_HEIGHT, HoneyTheme.HONEY_GOLD);
                }

                int textColor = mod.isEnabled() ? HoneyTheme.HONEY_NECTAR : HoneyTheme.TEXT_PRIMARY;
                HoneyTheme.drawText(ctx, textRenderer, mod.getName(), x + 8, curY + 5, textColor);

                if (!mod.getSettings().isEmpty()) {
                    String icon = expandedModules.contains(mod) ? "-" : "+";
                    HoneyTheme.drawText(ctx, textRenderer, icon, x + PANEL_WIDTH - 12, curY + 5, HoneyTheme.HONEY_AMBER);
                }

                curY += ROW_HEIGHT;

                if (expandedModules.contains(mod)) {
                    for (Setting<?> setting : mod.getSettings()) {
                        ctx.fill(x + 2, curY, x + PANEL_WIDTH - 2, curY + SETTING_HEIGHT, HoneyTheme.SETTING_BG);
                        HoneyTheme.drawText(ctx, textRenderer, formatSetting(setting), x + 10, curY + 4, HoneyTheme.TEXT_MUTED);
                        curY += SETTING_HEIGHT;
                    }
                }
            }
        }

        boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (isInside(mouseX, mouseY, x, y, PANEL_WIDTH, HEADER_HEIGHT) && button == 0) {
                dragging = true;
                dragOffsetX = mouseX - x;
                dragOffsetY = mouseY - y;
                return true;
            }

            List<Module> mods = DedShershClient.MODULE_MANAGER.getByCategory(category);
            int curY = y + HEADER_HEIGHT;

            for (Module mod : mods) {
                if (isInside(mouseX, mouseY, x, curY, PANEL_WIDTH, ROW_HEIGHT)) {
                    if (button == 0) {
                        mod.toggle();
                    } else if (button == 1 && !mod.getSettings().isEmpty()) {
                        if (expandedModules.contains(mod)) expandedModules.remove(mod);
                        else expandedModules.add(mod);
                    }
                    return true;
                }
                curY += ROW_HEIGHT;

                if (expandedModules.contains(mod)) {
                    for (Setting<?> setting : mod.getSettings()) {
                        if (isInside(mouseX, mouseY, x, curY, PANEL_WIDTH, SETTING_HEIGHT)) {
                            if (setting instanceof BooleanSetting bs) {
                                bs.toggle();
                            } else if (setting instanceof NumberSetting ns) {
                                if (button == 0) ns.increment();
                                else if (button == 1) ns.decrement();
                            }
                            return true;
                        }
                        curY += SETTING_HEIGHT;
                    }
                }
            }
            return false;
        }

        private String formatSetting(Setting<?> setting) {
            if (setting instanceof BooleanSetting bs) {
                return bs.getName() + ": " + (bs.getValue() ? "ON" : "OFF");
            } else if (setting instanceof NumberSetting ns) {
                return ns.getName() + ": " + ns.getValue();
            }
            return setting.getName() + ": " + setting.getValue();
        }

        private boolean isInside(double mx, double my, int rx, int ry, int rw, int rh) {
            return mx >= rx && mx <= rx + rw && my >= ry && my <= ry + rh;
        }
    }
}

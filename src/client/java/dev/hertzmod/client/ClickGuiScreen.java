package dev.hertzmod.client;

import dev.hertzmod.module.Module;
import dev.hertzmod.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClickGuiScreen extends Screen {

    private int panelX = 200;
    private int panelY = 120;

    private boolean draggingWindow = false;
    private int dragX, dragY;

    private boolean draggingSlider = false;
    private Module sliderModule = null;

    private Module.Category currentCategory = Module.Category.MISC;

    public ClickGuiScreen() {
        super(Text.literal("ClickGUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {

        context.fill(0, 0, width, height, 0x22000000);

        int x1 = panelX;
        int y1 = panelY;

        context.fill(x1, y1, x1 + 320, y1 + 240, 0xFF1E1E1E);

        // 标题栏
        context.fill(x1, y1, x1 + 320, y1 + 15, 0xFF121212);
        context.drawTextWithShadow(textRenderer, "HertzMod", x1 + 5, y1 + 4, 0xFFFFFF);

        // 分类
        int catY = y1 + 20;
        for (Module.Category cat : Module.Category.values()) {

            if (cat == currentCategory) {
                context.fill(x1 + 2, catY, x1 + 70, catY + 12, 0xFF00FFAA);
            }

            context.drawTextWithShadow(textRenderer, cat.name(), x1 + 5, catY, 0xFFFFFF);
            catY += 14;
        }

        int moduleX = x1 + 80;
        int moduleY = y1 + 20;

        for (Module m : ModuleManager.getModulesByCategory(currentCategory)) {

            if (m == null) continue;

            int sx = moduleX + 5;

            // ===== 模块按钮 =====
            context.fill(moduleX, moduleY, moduleX + 140, moduleY + 12,
                    m.isEnabled() ? 0x6600FFAA : 0x33000000);

            context.drawTextWithShadow(textRenderer, m.getName(), moduleX + 4, moduleY + 2, 0xFFFFFF);

            moduleY += 14;

            // ===== Speed =====
            if (m.getName().equals("Speed")) {

                int sy = moduleY;

                context.fill(sx, sy, sx + 100, sy + 4, 0xFF444444);

                int fill = (int) (100 * (m.getValue() / 10.0));
                context.fill(sx, sy, sx + fill, sy + 4, 0xFF00FFAA);

                context.drawTextWithShadow(textRenderer,
                        "Speed: " + String.format("%.1f", m.getValue()),
                        sx, sy + 6, 0xFFFFFF);

                moduleY += 18;
            }

            // ===== Bind =====
            String keyName = m.getKeyBind() == -1
                    ? "NONE"
                    : GLFW.glfwGetKeyName(m.getKeyBind(), 0);

            if (keyName == null) keyName = "KEY_" + m.getKeyBind();

            context.drawTextWithShadow(
                    textRenderer,
                    m.isWaitingBind() ? "Bind: ..." : "Bind: " + keyName,
                    sx,
                    moduleY,
                    m.isWaitingBind() ? 0x00FFFF : 0xAAAAAA
            );

            moduleY += 12;
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        // ===== 拖动窗口 =====
        if (mouseX >= panelX && mouseX <= panelX + 320 &&
                mouseY >= panelY && mouseY <= panelY + 15) {

            draggingWindow = true;
            dragX = (int) mouseX - panelX;
            dragY = (int) mouseY - panelY;
            return true;
        }

        // ===== 分类 =====
        int catY = panelY + 20;
        for (Module.Category cat : Module.Category.values()) {

            if (mouseX >= panelX && mouseX <= panelX + 70 &&
                    mouseY >= catY && mouseY <= catY + 12) {

                currentCategory = cat;
                return true;
            }

            catY += 14;
        }

        int moduleX = panelX + 80;
        int moduleY = panelY + 20;

        for (Module m : ModuleManager.getModulesByCategory(currentCategory)) {

            if (m == null) continue;

            int sx = moduleX + 5;

            // ===== 模块点击（最优先处理）=====
            if (mouseX >= moduleX && mouseX <= moduleX + 140 &&
                    mouseY >= moduleY && mouseY <= moduleY + 12) {

                if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    m.toggle();
                }

                if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    System.out.println("Right click on: " + m.getName());
                    m.setExpanded(!m.isExpanded());
                }

                return true;
            }

            moduleY += 14;

            // ===== Speed =====
            if (m.getName().equals("Speed")) {

                if (mouseX >= sx && mouseX <= sx + 100 &&
                        mouseY >= moduleY && mouseY <= moduleY + 6) {

                    draggingSlider = true;
                    sliderModule = m;
                    return true;
                }

                moduleY += 18;
            }

            moduleY += 14;
        }
        return false;
    }}
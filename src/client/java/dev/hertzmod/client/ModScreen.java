package dev.hertzmod.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ModScreen extends Screen {

    public ModScreen() {
        super(Text.literal("HertzMod GUI"));
    }

    @Override
    protected void init() {
        super.init();

        // 按钮：effects
        this.addDrawableChild(
                net.minecraft.client.gui.widget.ButtonWidget.builder(
                        Text.literal("Effects: ON"),
                        button -> {
                            // 点击切换逻辑（后面扩展）
                            button.setMessage(Text.literal("Effects: OFF"));
                        }
                ).dimensions(this.width / 2 - 50, this.height / 2 - 10, 100, 20).build()
        );
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "HertzMod Menu",
                this.width / 2,
                this.height / 2 - 40,
                0xFFFFFF
        );

        context.fill(0, 0, width, height, 0x22000000);

    }

    private void renderBackground(DrawContext context) {

    }
}

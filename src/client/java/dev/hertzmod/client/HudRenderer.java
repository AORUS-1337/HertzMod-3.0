package dev.hertzmod.client;

import dev.hertzmod.module.Module;
import dev.hertzmod.module.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public class HudRenderer {

    public static void init() {

        HudRenderCallback.EVENT.register((context, tickDelta) -> {

            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;

            int y = 10;

            for (Module m : ModuleManager.MODULES) {

                if (!m.isEnabled()) continue;

                String text = m.getName();

                int width = client.textRenderer.getWidth(text);
                int x = context.getScaledWindowWidth() - width - 8;

                // 背景
                context.fill(x - 3, y - 2, x + width + 3, y + 10, 0x66000000);

                // 文字
                context.drawTextWithShadow(
                        client.textRenderer,
                        text,
                        x,
                        y,
                        0xFFFFFF
                );

                y += 12;
            }
        });
    }
}
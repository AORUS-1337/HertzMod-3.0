package dev.hertzmod.client;

import dev.hertzmod.module.Module;
import dev.hertzmod.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class HertzmodClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ModuleManager.init();
        HudRenderer.init();
        ModKeyBindings.register();

        System.out.println("Client loaded!");

        // ⭐ 唯一 Tick（所有逻辑都在这里）
        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            // ===== 打开GUI =====
            while (ModKeyBindings.OPEN_GUI.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }

            if (client.player == null || client.world == null) return;

            // ===== 按键绑定 =====
            for (Module m : ModuleManager.MODULES) {

                if (m.getKeyBind() != -1) {

                    if (org.lwjgl.glfw.GLFW.glfwGetKey(
                            client.getWindow().getHandle(),
                            m.getKeyBind()
                    ) == 1) {

                        if (!KeyState.isPressed(m.getKeyBind())) {
                            m.toggle();
                            KeyState.setPressed(m.getKeyBind(), true);
                        }

                    } else {
                        KeyState.setPressed(m.getKeyBind(), false);
                    }
                }
            }
        });
    }}
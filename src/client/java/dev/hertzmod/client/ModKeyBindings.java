package dev.hertzmod.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class ModKeyBindings {

    public static KeyBinding OPEN_GUI;

    public static void register() {
        OPEN_GUI = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.hertzmod.open_gui", // 语言key
                        GLFW.GLFW_KEY_I,         // 默认按键 I
                        "category.hertzmod.keys" // 分类
                )
        );
    }
}

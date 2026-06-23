package dev.hertzmod.client;

import java.util.HashMap;

public class KeyState {

    private static final HashMap<Integer, Boolean> map = new HashMap<>();

    public static boolean isPressed(int key) {
        return map.getOrDefault(key, false);
    }

    public static void setPressed(int key, boolean state) {
        map.put(key, state);
    }
}
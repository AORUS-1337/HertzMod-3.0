package dev.hertzmod.module;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    public static final List<Module> MODULES = new ArrayList<>();
    private static boolean initialized = false;

    public static void init() {
        if (initialized) return;
        initialized = true;

        MODULES.clear();

        // ===== MOVEMENT =====
        MODULES.add(new Module("Sprint", Module.Category.MOVEMENT));
    }

    public static List<Module> getModulesByCategory(Module.Category category) {
        List<Module> list = new ArrayList<>();
        for (Module m : MODULES) {
            if (m.getCategory() == category) {
                list.add(m);
            }
        }
        return list;
    }
}
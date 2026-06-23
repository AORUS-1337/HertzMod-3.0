package dev.hertzmod;

import dev.hertzmod.item.MI;
import net.fabricmc.api.ModInitializer;

public class HertzMod implements ModInitializer {

    @Override
    public void onInitialize() {
        MI.registerItems();
    }
}

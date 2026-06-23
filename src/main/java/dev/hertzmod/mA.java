package dev.hertzmod;

import dev.hertzmod.block.MB;
import dev.hertzmod.item.MIG;
import dev.hertzmod.item.MI;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class mA implements ModInitializer {
	public static final String MOD_ID = "hertzmod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

        MI.registerModItems();
        MIG.registerModItemGroups();
        MB.registerModBlocks();

		LOGGER.info("Hello Fabric world!");
        LOGGER.warn("Hello Fabric world!!");
        LOGGER.debug("Hello Fabric world!!!");
        LOGGER.error("Hello Fabric world!!!!");
        LOGGER.info("Hello Fabric world!!!!!");
        LOGGER.warn("Hello Fabric world!!!!!!");
        LOGGER.debug("Hello Fabric world!!!!!!!");
        LOGGER.error("Hello Fabric world!!!!!!!!");
        LOGGER.info("Hello Fabric world!!!!!!!!!");
        LOGGER.warn("Hello Fabric world!!!!!!!!!!");
        LOGGER.debug("Hello Fabric world!!!!!!!!!!!");
        LOGGER.error("Hello Fabric world!!!!!!!!!!");
        LOGGER.info("Hello Fabric world!!!!!!!!!");
        LOGGER.warn("Hello Fabric world!!!!!!!!");
        LOGGER.debug("Hello Fabric world!!!!!!!");
        LOGGER.error("Hello Fabric world!!!!!!");
        LOGGER.info("Hello Fabric world!!!!!");
        LOGGER.warn("Hello Fabric world!!!!");
        LOGGER.debug("Hello Fabric world!!!");
        LOGGER.error("Hello Fabric world!!");
        LOGGER.info("Hello Fabric world!");
	}
}
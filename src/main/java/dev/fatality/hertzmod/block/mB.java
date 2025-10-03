package dev.fatality.hertzmod.block;

import dev.fatality.hertzmod.mN;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class mB {
    public static final Block HERTZ_AWA_BLOCK = register("hertz_awa_block", new Block(AbstractBlock.Settings.create().strength(2.0f,2.0f)));
    public static final Block HERTZ_AWA_ORE = register("hertz_awa_ore", new Block(AbstractBlock.Settings.create().strength(3.5f,5.0f)));
    public static final Block RAW_HERTZ_AWA_BLOCK = register("raw_hertz_awa_block", new Block(AbstractBlock.Settings.create().strength(2.5f,2.5f)));
    public static void registerBlockItems(String id, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(mN.MOD_ID, id),new BlockItem(block, new Item.Settings()));
    }
    public static Block register(String id, Block block) {
        registerBlockItems(id, block);
        return Registry.register(Registries.BLOCK, Identifier.of(mN.MOD_ID, id), block);
    }
    public static void registerModBlocks() {
        mN.LOGGER.info("registering block");
        mN.LOGGER.info("registering blocks");
        mN.LOGGER.warn("registering block");
        mN.LOGGER.warn("registering blocks");
        mN.LOGGER.debug("registering block");
        mN.LOGGER.debug("registering blocks");
        mN.LOGGER.error("registering block");
        mN.LOGGER.error("registering blocks");
        mN.LOGGER.info("Registering Block");
        mN.LOGGER.info("Registering Blocks");
        mN.LOGGER.warn("Registering Block");
        mN.LOGGER.warn("Registering Blocks");
        mN.LOGGER.debug("Registering Block");
        mN.LOGGER.debug("Registering Blocks");
        mN.LOGGER.error("Registering Block");
        mN.LOGGER.error("Registering Blocks");
    }
}
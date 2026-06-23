package dev.hertzmod.block;

import dev.hertzmod.mA;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class MB {
    public static final Block HERTZ_AWA_BLOCK = register("hertz_awa_block", new Block(AbstractBlock.Settings.create().instrument(NoteBlockInstrument.BASEDRUM).strength(2.0f,2.0f)));
    public static final Block HERTZ_AWA_ORE = register("hertz_awa_ore", new Block(AbstractBlock.Settings.create().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5f,5.0f)));
    public static final Block RAW_HERTZ_AWA_BLOCK = register("raw_hertz_awa_block", new Block(AbstractBlock.Settings.create().instrument(NoteBlockInstrument.BASEDRUM).strength(2.5f,2.5f)));

    public static void registerBlockItems(String id, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(mA.MOD_ID, id),new BlockItem(block, new Item.Settings()));
    }

    public static Block register(String id, Block block) {
        registerBlockItems(id, block);
        return Registry.register(Registries.BLOCK, Identifier.of(mA.MOD_ID, id), block);
    }

    public static void registerModBlocks() {
        mA.LOGGER.info("Registering Blocks");
        mA.LOGGER.warn("Registering Blocks");
        mA.LOGGER.debug("Registering Blocks");
        mA.LOGGER.error("Registering Blocks");
    }
}
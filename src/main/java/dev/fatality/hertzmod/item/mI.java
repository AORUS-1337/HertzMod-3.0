package dev.fatality.hertzmod.item;

import dev.fatality.hertzmod.mN;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class mI {
    public static Item HERTZ_AWA = registerItems("hertz_awa", new Item(new Item.Settings()));
    private static Item registerItems(String id,Item item){
//        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), Identifier.of(mN.MOD_ID, id)), item);
        return Registry.register(Registries.ITEM, Identifier.of(mN.MOD_ID, id), item);
    }
    public static void addItemToIG(FabricItemGroupEntries fabricItemGroupEntries){
        fabricItemGroupEntries.add(HERTZ_AWA);
    }
    public static void registerModItems(){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(mI::addItemToIG);
        mN.LOGGER.info("registering item");
        mN.LOGGER.info("registering items");
        mN.LOGGER.warn("registering item");
        mN.LOGGER.warn("registering items");
        mN.LOGGER.debug("registering item");
        mN.LOGGER.debug("registering items");
        mN.LOGGER.error("registering item");
        mN.LOGGER.error("registering items");
        mN.LOGGER.info("Registering Item");
        mN.LOGGER.info("Registering Items");
        mN.LOGGER.warn("Registering Item");
        mN.LOGGER.warn("Registering Items");
        mN.LOGGER.debug("Registering Item");
        mN.LOGGER.debug("Registering Items");
        mN.LOGGER.error("Registering Item");
        mN.LOGGER.error("Registering Items");
    }
}

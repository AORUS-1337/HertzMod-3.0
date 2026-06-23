package dev.hertzmod.item;

import dev.hertzmod.mA;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MI {
    public static final Item MIE = registerItems(
            "mie",
            new MIE(new Item.Settings().maxCount(64))
    );
    public static final Item HERTZ_AWA = registerItems(
            "hertz_awa",
            new MIE(new Item.Settings().maxCount(64))
    );
    public static Item registerItems(String id, Item item){
//        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), Identifier.of(mA.MOD_ID, id)), item);
    return Registry.register(Registries.ITEM, Identifier.of(mA.MOD_ID, id), item);
}

public static void addItemToIG(FabricItemGroupEntries fabricItemGroupEntries){
    fabricItemGroupEntries.add(HERTZ_AWA);
    fabricItemGroupEntries.add(MIE);
}
public static void registerModItems(){
    ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(MI::addItemToIG);
    mA.LOGGER.info("Registering Items");
    mA.LOGGER.warn("Registering Items");
    mA.LOGGER.debug("Registering Items");
    mA.LOGGER.error("Registering Items");
}

    public static void registerItems() {
    }
}


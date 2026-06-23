package dev.hertzmod.item;

import dev.hertzmod.mA;
import dev.hertzmod.block.MB;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class MIG {
//    public static final RegistryKey<ItemGroup> HERTZ_GROUP = register("hertz_group");
//    private static RegistryKey<ItemGroup> register(String id) {
//        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(mA.MOD_ID, id));
//    }
//    public static void registerModItemGroup() {
//        Registry.register(Registries.ITEM_GROUP, HERTZ_GROUP,
//                ItemGroup.create(ItemGroup.Row.TOP,7)
//                                .displayName(Text.translatable("itemGroup.hertz_group"))
//                                        .icon(() -> new ItemStack(mI.HERTZ_AWA))
//                        .entries((displayContext, entries) -> {
//                            entries.add(mI.HERTZ_AWA);
//                        }).build());
//        mA.LOGGER.info("Registering Item Groups");
//    }
    public static final ItemGroup HERTZ_GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(mA.MOD_ID, "hertz_group"),
        ItemGroup.create(null,-1).displayName(Text.translatable("itemGroup.hertz_group"))
                .icon(() -> new ItemStack(MI.HERTZ_AWA))
                .entries((displayContext, entries) -> {
                    entries.add(MI.HERTZ_AWA);

                    entries.add(MB.HERTZ_AWA_BLOCK);
                    entries.add(MB.HERTZ_AWA_ORE);
                    entries.add(MB.RAW_HERTZ_AWA_BLOCK);
                }).build());
    public static void registerModItemGroups() {
        mA.LOGGER.info("Registering Item Groups");
        mA.LOGGER.warn("Registering Item Groups");
        mA.LOGGER.debug("Registering Item Groups");
        mA.LOGGER.error("Registering Item Groups");
    }
}
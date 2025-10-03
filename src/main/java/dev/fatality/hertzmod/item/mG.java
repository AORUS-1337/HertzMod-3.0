package dev.fatality.hertzmod.item;

import dev.fatality.hertzmod.mN;
import dev.fatality.hertzmod.block.mB;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class mG {
//    public static final RegistryKey<ItemGroup> HERTZ_GROUP = register("hertz_group");
//    private static RegistryKey<ItemGroup> register(String id) {
//        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(mN.MOD_ID, id));
//    }
//    public static void registerModItemGroup() {
//        Registry.register(Registries.ITEM_GROUP, HERTZ_GROUP,
//                ItemGroup.create(ItemGroup.Row.TOP,7)
//                                .displayName(Text.translatable("itemGroup.hertz_group"))
//                                        .icon(() -> new ItemStack(mI.HERTZ_AWA))
//                        .entries((displayContext, entries) -> {
//                            entries.add(mI.HERTZ_AWA);
//                        }).build());
//        mN.LOGGER.info("Registering Item Groups");
//    }
    public static final ItemGroup HERTZ_GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(mN.MOD_ID, "hertz_group"),
        ItemGroup.create(null,-1).displayName(Text.translatable("itemGroup.hertz_group"))
                .icon(() -> new ItemStack(mI.HERTZ_AWA))
                .entries((displayContext, entries) -> {
                    entries.add(mI.HERTZ_AWA);

                    entries.add(mB.HERTZ_AWA_BLOCK);
                    entries.add(mB.HERTZ_AWA_ORE);
                    entries.add(mB.RAW_HERTZ_AWA_BLOCK);
                }).build());
    public static void registerModItemGroups() {
        mN.LOGGER.info("registering item group");
        mN.LOGGER.info("registering item groups");
        mN.LOGGER.warn("registering item group");
        mN.LOGGER.warn("registering item groups");
        mN.LOGGER.debug("registering item group");
        mN.LOGGER.debug("registering item groups");
        mN.LOGGER.error("registering item group");
        mN.LOGGER.error("registering item groups");
        mN.LOGGER.info("Registering Item Group");
        mN.LOGGER.info("Registering Item Groups");
        mN.LOGGER.warn("Registering Item Group");
        mN.LOGGER.warn("Registering Item Groups");
        mN.LOGGER.debug("Registering Item Group");
        mN.LOGGER.debug("Registering Item Groups");
        mN.LOGGER.error("Registering Item Group");
        mN.LOGGER.error("Registering Item Groups");
    }
}
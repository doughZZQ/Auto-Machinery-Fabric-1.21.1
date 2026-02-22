package washer.test0mod.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import washer.test0mod.Test0Mod;
import washer.test0mod.block.Test0ModBlocks;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public final class Test0ModItemGroups {

    public static final RegistryKey<ItemGroup> CUSTOM_ITEM_GROUP_KEY =
            RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(Test0Mod.MOD_ID, "item_group"));

    public static final ItemGroup CUSTOM_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(Test0ModItems.CUSTOM_ITEM))
            .displayName(Text.translatable("itemGroup.test0mod.custom_item_group"))
            .build();

    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);
        ItemGroupEvents.modifyEntriesEvent(CUSTOM_ITEM_GROUP_KEY).register(itemGroup -> {
            //物品
            itemGroup.add(Test0ModItems.CUSTOM_ITEM);
            itemGroup.add(Test0ModItems.CAULIFLOWER);
            //工具
            itemGroup.add(Test0ModItems.ENDER_STEEL_PICKAXE);
            itemGroup.add(Test0ModItems.LIGHTNING_STICK);
            itemGroup.add(Test0ModItems.CHISEL);
            //盔甲
            itemGroup.add(Test0ModItems.GUIDITE_HELMET);
            itemGroup.add(Test0ModItems.GUIDITE_CHESTPLATE);
            itemGroup.add(Test0ModItems.GUIDITE_LEGGINGS);
            itemGroup.add(Test0ModItems.GUIDITE_BOOTS);
            //方块
            itemGroup.add(Test0ModBlocks.CONDENSED_DIRT);
            itemGroup.add(Test0ModBlocks.OPAL_BLOCK);
            itemGroup.add(Test0ModBlocks.BATTERY_BLOCK);
            itemGroup.add(Test0ModBlocks.POLISHED_ANDESITE_VERTICAL_SLAB);
            itemGroup.add(Test0ModBlocks.TEXT_BLOCK);
            itemGroup.add(Test0ModBlocks.DATA_BLOCK_0);
            itemGroup.add(Test0ModBlocks.PACKAGE_BLOCK);
            itemGroup.add(Test0ModBlocks.COLOR_BLOCK_0);
            itemGroup.add(Test0ModBlocks.FOUR_SIDED_FURNACE);
            itemGroup.add(Test0ModBlocks.RECORD_PLAYER_BLOCK);
            itemGroup.add(Test0ModBlocks.BOX_BLOCK);
            itemGroup.add(Test0ModBlocks.MAGIC_BLOCK);
            //植物
            itemGroup.add(Test0ModItems.RAW_IRON_TEA_SEEDS);

            itemGroup.add(Test0ModBlocks.PINK_GARNET_BLOCK);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_SLAB);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_STAIRS);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_FENCE);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_FENCE_GATE);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_WALL);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_DOOR);
            itemGroup.add(Test0ModBlocks.PINK_GARNET_TRAPDOOR);

            //自动机械
            itemGroup.add(Test0ModBlocks.AUTO_BREAK_MACHINE_BLOCK);
            itemGroup.add(Test0ModBlocks.ITEM_PIPE_BLOCK);
            itemGroup.add(Test0ModBlocks.ELECTRIC_FURNACE_BLOCK);
        });
    }
}

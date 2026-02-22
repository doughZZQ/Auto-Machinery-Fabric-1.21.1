package washer.test0mod.block;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import washer.test0mod.item.Test0ModItems;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModBlockKeys {
    public static final RegistryKey<Block> IRON_ORE = Registries.BLOCK.getKey(Blocks.IRON_ORE).isPresent() ?
            Registries.BLOCK.getKey(Blocks.IRON_ORE).get() : RegistryKey.of(RegistryKeys.BLOCK, Identifier.ofVanilla("iron_ore"));

    public static final RegistryKey<Item> RAW_IRON_TEA_SEEDS = Registries.ITEM.getKey(Test0ModItems.RAW_IRON_TEA_SEEDS).isPresent() ?
            Registries.ITEM.getKey(Test0ModItems.RAW_IRON_TEA_SEEDS).get() : RegistryKey.of(RegistryKeys.ITEM, Identifier.ofVanilla("raw_iron_tea_seeds"));
}

package washer.test0mod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryWrapper;
import washer.test0mod.block.Test0ModBlocks;

import java.util.concurrent.CompletableFuture;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModLootTableProvider extends FabricBlockLootTableProvider {

    public Test0ModLootTableProvider(FabricDataOutput dataOutput,
                                     CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup)
    {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(Test0ModBlocks.CONDENSED_DIRT);
        addDrop(Test0ModBlocks.OPAL_BLOCK);
        //addDrop(Test0ModBlocks.POLISHED_ANDESITE_VERTICAL_SLAB, slabDrops(Test0ModBlocks.POLISHED_ANDESITE_VERTICAL_SLAB));

        addDrop(Test0ModBlocks.PINK_GARNET_BLOCK);
        addDrop(Test0ModBlocks.PINK_GARNET_DOOR, doorDrops(Test0ModBlocks.PINK_GARNET_DOOR));
        addDrop(Test0ModBlocks.PINK_GARNET_SLAB, slabDrops(Test0ModBlocks.PINK_GARNET_SLAB));
        addDrop(Test0ModBlocks.PINK_GARNET_FENCE);
        addDrop(Test0ModBlocks.PINK_GARNET_FENCE_GATE);
        addDrop(Test0ModBlocks.PINK_GARNET_STAIRS);
        addDrop(Test0ModBlocks.PINK_GARNET_WALL);
        addDrop(Test0ModBlocks.PINK_GARNET_TRAPDOOR);

        addDrop(Test0ModBlocks.ITEM_PIPE_BLOCK);
        addDrop(Test0ModBlocks.AUTO_BREAK_MACHINE_BLOCK);
    }
}

package washer.test0mod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import washer.test0mod.block.Test0ModBlocks;

import java.util.concurrent.CompletableFuture;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {

    public Test0ModBlockTagProvider(FabricDataOutput output,
                                    CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture)
    {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(Test0ModBlocks.BATTERY_BLOCK)
                .add(Test0ModBlocks.COLOR_BLOCK_0)
                .add(Test0ModBlocks.DATA_BLOCK_0)
                .add(Test0ModBlocks.OPAL_BLOCK)
                .add(Test0ModBlocks.POLISHED_ANDESITE_VERTICAL_SLAB)
                .add(Test0ModBlocks.FOUR_SIDED_FURNACE)
                .add(Test0ModBlocks.MAGIC_BLOCK)
                .add(Test0ModBlocks.PINK_GARNET_BLOCK)
                .add(Test0ModBlocks.PINK_GARNET_DOOR)
                .add(Test0ModBlocks.PINK_GARNET_SLAB)
                .add(Test0ModBlocks.PINK_GARNET_FENCE)
                .add(Test0ModBlocks.PINK_GARNET_FENCE_GATE)
                .add(Test0ModBlocks.PINK_GARNET_STAIRS)
                .add(Test0ModBlocks.PINK_GARNET_WALL)
                .add(Test0ModBlocks.PINK_GARNET_TRAPDOOR);

        getOrCreateTagBuilder(BlockTags.DOORS)
                .add(Test0ModBlocks.PINK_GARNET_DOOR);
        getOrCreateTagBuilder(BlockTags.SLABS)
                .add(Test0ModBlocks.PINK_GARNET_SLAB);
        getOrCreateTagBuilder(BlockTags.FENCES)
                .add(Test0ModBlocks.PINK_GARNET_FENCE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(Test0ModBlocks.PINK_GARNET_FENCE_GATE);
        getOrCreateTagBuilder(BlockTags.STAIRS)
                .add(Test0ModBlocks.PINK_GARNET_STAIRS);
        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(Test0ModBlocks.PINK_GARNET_WALL);
        getOrCreateTagBuilder(BlockTags.TRAPDOORS)
                .add(Test0ModBlocks.PINK_GARNET_TRAPDOOR);

        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .add(Test0ModBlocks.BOX_BLOCK)
                .add(Test0ModBlocks.PACKAGE_BLOCK);

        getOrCreateTagBuilder(BlockTags.SHOVEL_MINEABLE)
                .add(Test0ModBlocks.CONDENSED_DIRT);
    }
}

package washer.test0mod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.*;
import net.minecraft.util.Identifier;
import washer.test0mod.block.Test0ModBlocks;
import washer.test0mod.item.Test0ModItems;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModModelProvider extends FabricModelProvider {

    public Test0ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        BlockStateModelGenerator.BlockTexturePool pinkGarnetPool =
                blockStateModelGenerator.registerCubeAllModelTexturePool(Test0ModBlocks.PINK_GARNET_BLOCK);

        pinkGarnetPool.wall(Test0ModBlocks.PINK_GARNET_WALL);
        pinkGarnetPool.stairs(Test0ModBlocks.PINK_GARNET_STAIRS);
        pinkGarnetPool.fence(Test0ModBlocks.PINK_GARNET_FENCE);
        pinkGarnetPool.slab(Test0ModBlocks.PINK_GARNET_SLAB);
        pinkGarnetPool.fenceGate(Test0ModBlocks.PINK_GARNET_FENCE_GATE);
        blockStateModelGenerator.registerDoor(Test0ModBlocks.PINK_GARNET_DOOR);
        blockStateModelGenerator.registerTrapdoor(Test0ModBlocks.PINK_GARNET_TRAPDOOR);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(Test0ModItems.CUSTOM_ITEM, Models.GENERATED);
        itemModelGenerator.register(Test0ModItems.CAULIFLOWER, Models.GENERATED);
        itemModelGenerator.register(Test0ModItems.GUIDITE_HELMET, Models.GENERATED);
        itemModelGenerator.register(Test0ModItems.GUIDITE_CHESTPLATE, Models.GENERATED);
        itemModelGenerator.register(Test0ModItems.GUIDITE_LEGGINGS, Models.GENERATED);
        itemModelGenerator.register(Test0ModItems.GUIDITE_BOOTS, Models.GENERATED);

        itemModelGenerator.register(Test0ModItems.CHISEL, Models.HANDHELD);
        itemModelGenerator.register(Test0ModItems.ENDER_STEEL_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(Test0ModItems.LIGHTNING_STICK, Models.HANDHELD);
    }
}

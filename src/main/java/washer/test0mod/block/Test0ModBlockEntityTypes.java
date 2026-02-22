package washer.test0mod.block;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import washer.test0mod.block.custom_block_entitys.*;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModBlockEntityTypes {

    public static final BlockEntityType<TextBlockEntity> TEXT_BLOCK_ENTITY_TYPE = register("text_block",
            BlockEntityType.Builder.create(TextBlockEntity::new, Test0ModBlocks.TEXT_BLOCK).build());

    public static final BlockEntityType<DataBlockEntity0> DATA_BLOCK_0_ENTITY_TYPE = register("data_block_0",
            BlockEntityType.Builder.create(DataBlockEntity0::new, Test0ModBlocks.DATA_BLOCK_0).build());

    public static final BlockEntityType<PackageBlockEntity> PACKAGE_BLOCK_ENTITY_TYPE = register("package_block",
            BlockEntityType.Builder.create(PackageBlockEntity::new, Test0ModBlocks.PACKAGE_BLOCK).build());

    public static final BlockEntityType<ColorBlock0Entity> COLOR_BLOCK_0_ENTITY_TYPE = register("color_block_0",
            BlockEntityType.Builder.create(ColorBlock0Entity::new, Test0ModBlocks.COLOR_BLOCK_0).build());

    public static final BlockEntityType<RecordPlayerBlockEntity> RECORD_PLAYER_BLOCK_ENTITY_TYPE = register("record_player",
            BlockEntityType.Builder.create(RecordPlayerBlockEntity::new, Test0ModBlocks.RECORD_PLAYER_BLOCK).build());

    public static final BlockEntityType<BoxBlockEntity> BOX_BLOCK_ENTITY_TYPE = register("box_block",
            BlockEntityType.Builder.create(BoxBlockEntity::new, Test0ModBlocks.BOX_BLOCK).build());

    //============================================
    public static final BlockEntityType<AutoBreakMachineBlockEntity> AUTO_BREAK_MACHINE_BLOCK_ENTITY_TYPE = register("auto_break_machine",
            BlockEntityType.Builder.create(AutoBreakMachineBlockEntity::new, Test0ModBlocks.AUTO_BREAK_MACHINE_BLOCK).build());

    public static final BlockEntityType<ItemPipeBlockEntity> ITEM_PIPE_BLOCK_ENTITY_TYPE = register("item_pipe",
            BlockEntityType.Builder.create(ItemPipeBlockEntity::new, Test0ModBlocks.ITEM_PIPE_BLOCK).build());

    public static final BlockEntityType<ElectricFurnaceBlockEntity> ELECTRIC_FURNACE_BLOCK_ENTITY_TYPE = register("electric_furnace_block",
            BlockEntityType.Builder.create(ElectricFurnaceBlockEntity::new, Test0ModBlocks.ELECTRIC_FURNACE_BLOCK).build());

    public static final BlockEntityType<CoalGeneratorBlockEntity> COAL_GENERATOR_BLOCK_ENTITY_TYPE = register("coal_generator",
            BlockEntityType.Builder.create(CoalGeneratorBlockEntity::new, Test0ModBlocks.COAL_GENERATOR_BLOCK).build());
    //============================================

    public static <T extends BlockEntityType<?>> T register(String path, T blockEntityType) {
        return Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("test0mod", path), blockEntityType);
    }

//    public static BlockEntityTicker<AutoBreakMachineBlockEntity> getTicker(World world,
//                                                                         BlockState state,
//                                                                         BlockEntityType<AutoBreakMachineBlockEntity> type)
//    {
//        return world.isClient ?
//                (w, pos, s, blockEntity) -> blockEntity.tick()
//                : null;
//    }

    public static void initialize() {

    }
}

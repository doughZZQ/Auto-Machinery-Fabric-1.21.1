package washer.test0mod.block.custom_block_entitys;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import washer.test0mod.block.Test0ModBlockEntityTypes;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class RecordPlayerBlockEntity extends BlockEntity {

    public RecordPlayerBlockEntity(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.RECORD_PLAYER_BLOCK_ENTITY_TYPE, pos, state);
    }
}

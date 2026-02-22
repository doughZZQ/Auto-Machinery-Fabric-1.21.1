package washer.test0mod.block.custom_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.custom_block_entitys.RecordPlayerBlockEntity;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class RecordPlayerBlock extends BlockWithEntity {

    public RecordPlayerBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(RecordPlayerBlock::new);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new RecordPlayerBlockEntity(pos, state);
    }
}

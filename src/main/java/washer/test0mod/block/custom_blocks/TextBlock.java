package washer.test0mod.block.custom_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.custom_block_entitys.TextBlockEntity;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class TextBlock extends BlockWithEntity {

    public TextBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(TextBlock::new);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new TextBlockEntity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                            BlockEntityType<T> type)
    {
        if (world.isClient) return null;

        return validateTicker(type, Test0ModBlockEntityTypes.TEXT_BLOCK_ENTITY_TYPE, TextBlockEntity::tick);
    }
}

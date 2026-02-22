package washer.test0mod.block.custom_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.custom_block_entitys.DataBlockEntity0;
import washer.test0mod.data_component.Test0ModDataComponentTypes;

import java.util.List;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class DataBlock0 extends BlockWithEntity {

    private DataBlockEntity0 dataBlockEntity0;

    public DataBlock0(Settings settings) {
        super(settings);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient){
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if (blockEntity instanceof DataBlockEntity0 dataBlockEntity_0) {
                dataBlockEntity_0.number++;
                player.sendMessage(Text.literal("数字是" + dataBlockEntity_0.number));
                dataBlockEntity_0.markDirty();
            }
        }

        return ActionResult.SUCCESS;
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        final Integer number = stack.get(Test0ModDataComponentTypes.NUMBER);
        if (number == null) return;
        tooltip.add(Text.literal("数字：" + number));
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(DataBlock0::new);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        dataBlockEntity0 = new DataBlockEntity0(pos, state);
        return dataBlockEntity0;
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
}

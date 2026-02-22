package washer.test0mod.block.custom_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.custom_block_entitys.ColorBlock0Entity;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ColorBlock0 extends BlockWithEntity {

    public ColorBlock0(Settings settings) {
        super(settings);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos,
                                             PlayerEntity player, Hand hand, BlockHitResult hit)
    {
        if (stack.getItem() instanceof DyeItem dyeItem) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if (blockEntity instanceof ColorBlock0Entity colorBlock0Entity) {
                final int newColor = dyeItem.getColor().getEntityColor();
                final int originalColor = colorBlock0Entity.color;
                if (newColor != colorBlock0Entity.lastColor) {
                    colorBlock0Entity.color = ColorHelper.Argb.averageArgb(newColor, originalColor);
                    stack.decrementUnlessCreative(1, player);
                    colorBlock0Entity.markDirty();
                    world.updateListeners(pos, state, state, 0);

                    colorBlock0Entity.lastColor = newColor;
                }
            }
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(ColorBlock0::new);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new ColorBlock0Entity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
}

package washer.test0mod.block.custom_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.custom_block_entitys.PackageBlockEntity;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class PackageBlock extends BlockWithEntity {

    public static final BooleanProperty OPEN = BooleanProperty.of("open");

    public PackageBlock(Settings settings) {
        super(settings);
        setDefaultState(getDefaultState().with(OPEN, false));
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {

        player.playSound(SoundEvents.BLOCK_BARREL_OPEN, 1, 1);

        if (world.isClient) return ItemActionResult.SUCCESS;

        if (!(world.getBlockEntity(pos) instanceof PackageBlockEntity packageBlockEntity_)) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (!player.getStackInHand(hand).isEmpty()) {
            if (packageBlockEntity_.getStack(0).isEmpty()) {
                packageBlockEntity_.setStack(0, player.getStackInHand(hand).copy());
                player.getStackInHand(hand).setCount(0);
            }
            else if (packageBlockEntity_.getStack(1).isEmpty()) {
                packageBlockEntity_.setStack(1, player.getStackInHand(hand).copy());
                player.getStackInHand(hand).setCount(0);
            }
            else if (packageBlockEntity_.getStack(2).isEmpty()) {
                packageBlockEntity_.setStack(2, player.getStackInHand(hand).copy());
                player.getStackInHand(hand).setCount(0);
            }
            else {
                // 如果物品栏满，提醒玩家
                player.sendMessage(Text.literal("物品栏满！第一个槽位是")
                        .append(packageBlockEntity_.getStack(0).getName())
                        .append("，第二个槽位是")
                        .append(packageBlockEntity_.getStack(1).getName())
                        .append("，第三个槽位是")
                        .append(packageBlockEntity_.getStack(2).getName()));
            }
        }
        else {
            // 如果玩家手中没有东西，就依次给玩家方块实体中的物品
            // 找到第一个有物品的槽位，并给玩家
            if (!packageBlockEntity_.getStack(2).isEmpty()) {
                player.getInventory().offerOrDrop(packageBlockEntity_.getStack(2));
                packageBlockEntity_.removeStack(2);
            }
            else if (!packageBlockEntity_.getStack(1).isEmpty()) {
                // 给玩家物品栏中的物品堆
                player.getInventory().offerOrDrop(packageBlockEntity_.getStack(1));
                // 从物品栏移除物品堆
                packageBlockEntity_.removeStack(1);
            }
            else if (!packageBlockEntity_.getStack(0).isEmpty()) {
                player.getInventory().offerOrDrop(packageBlockEntity_.getStack(0));
                packageBlockEntity_.removeStack(0);
            }
            else {
                return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            }
        }

        return ItemActionResult.SUCCESS;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(OPEN);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(PackageBlock::new);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new PackageBlockEntity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
}

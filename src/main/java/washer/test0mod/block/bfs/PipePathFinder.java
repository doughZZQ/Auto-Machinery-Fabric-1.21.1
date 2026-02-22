package washer.test0mod.block.bfs;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.custom_block_entitys.ElectricFurnaceBlockEntity;
import washer.test0mod.block.custom_block_entitys.ItemPipeBlockEntity;
import washer.test0mod.block.custom_blocks.ItemPipeBlock;
import washer.test0mod.block.enums_.PipePortMode;

import java.util.*;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public final class PipePathFinder {

    //private record Node(BlockPos pos, Direction from) {}

    @Nullable
    public static ItemPipeData0 findPath(
            World world,
            BlockPos start,
            ItemStack itemStack
    ) {
        Stack<BlockPos> stack_ = new Stack<>();
        Map<BlockPos, BlockPos> cameFrom = new HashMap<>();
        Map<BlockPos, Integer> di_tu = new HashMap<>();

        stack_.push(start);
        cameFrom.put(start, null);
        di_tu.put(start, 1);

        boolean isFind;
        while (!stack_.isEmpty()) {
            isFind = false;
            BlockPos current = stack_.peek();
            PipePortMode mode = world.getBlockState(current).get(ItemPipeBlock.PIPE_PORT);

            if (mode == PipePortMode.OUTPUT) {
                for (Direction dir : Direction.values()) {
                    BlockPos next = current.offset(dir);
                    BlockEntity be = world.getBlockEntity(next);
                    // ✅ 找到接收容器
                    if (be instanceof Inventory inv) {
                        if (inv instanceof ElectricFurnaceBlockEntity electricFurnaceBlockEntity_) {
                            DefaultedList<ItemStack> stacks = electricFurnaceBlockEntity_.getHeldStacks();
                            ItemStack inputSlot = stacks.get(electricFurnaceBlockEntity_.getInputSlotIndex());
                            if (canInsert(inputSlot, itemStack)) {
                                return new ItemPipeData0(reconstructPath(cameFrom, start, current, dir), electricFurnaceBlockEntity_);
                            }
                        }
                        else if (canInsert(inv, itemStack)) {
                            return new ItemPipeData0(reconstructPath(cameFrom, start, current, dir), inv);
                        }
                    }
                }
            }

            for (Direction dir : Direction.values()) {
                if (!canTravel(world, current, dir)) continue;

                BlockPos next = current.offset(dir);
                //如果可以输送
                if (di_tu.containsKey(next) && (di_tu.get(next) == 1 || di_tu.get(next) == -1)) continue;

                BlockEntity next_be = world.getBlockEntity(next);

                // 继续走管道
                if (next_be instanceof ItemPipeBlockEntity) { //&& ip_be.getInTransitItem() == null) {
                    stack_.push(next);
                    cameFrom.put(next, current);
                    di_tu.put(next, 1);
                    isFind = true;
                    break;
                }
            }

            if (!isFind) {
                stack_.pop();
                cameFrom.remove(current);
                di_tu.put(current, -1);
            }
        }
        return null;
    }

    private static List<Direction> reconstructPath(
            Map<BlockPos, BlockPos> cameFrom,
            BlockPos start,
            BlockPos lastPipe,
            Direction finalDir
    ) {
        List<Direction> result = new ArrayList<>();
        result.add(finalDir);

        BlockPos current = lastPipe;

        while (!current.equals(start)) {
            BlockPos prev = cameFrom.get(current);
            result.add(directionFrom(prev, current));
            current = prev;
        }

        Collections.reverse(result);
        return result;
    }

    private static boolean canTravel(World world, BlockPos pos, Direction dir) {
//        BlockState state = world.getBlockState(pos);
        BlockState nextState = world.getBlockState(pos.offset(dir));
//        BlockEntity nextBe = world.getBlockEntity(pos.offset(dir));
//        PipePortMode mode = state.get(ItemPipeBlock.PIPE_PORT);
        PipePortMode nextMode = nextState.getOrEmpty(ItemPipeBlock.PIPE_PORT).orElse(PipePortMode.DISABLED);
//        if (nextBe instanceof Inventory) {
//            if (mode == PipePortMode.OUTPUT)
//                return true;
//        }
        return nextMode == PipePortMode.OUTPUT || nextMode == PipePortMode.BOTH;
    }

    private static boolean canInsert(Inventory inv, ItemStack stack) {

        for (int i = 0; i < inv.size(); i++) {
            ItemStack slot_ = inv.getStack(i);
            if (slot_.isEmpty()) {
                return true;
            }
            if (ItemStack.areItemsAndComponentsEqual(slot_, stack) && slot_.getCount() < slot_.getMaxCount()) {
                return true;
            }
        }

        return false;
    }

    private static boolean canInsert(ItemStack slot_, ItemStack stack) {
        if (slot_.isEmpty()) {
            return true;
        }

        if (ItemStack.areItemsAndComponentsEqual(slot_, stack) && slot_.getCount() < slot_.getMaxCount()) {
            return true;
        }

        return false;
    }

    private static Direction directionFrom(BlockPos from, BlockPos to) {
        for (Direction dir : Direction.values()) {
            if (from.offset(dir).equals(to)) return dir;
        }
        throw new IllegalStateException("Invalid path");
    }

}

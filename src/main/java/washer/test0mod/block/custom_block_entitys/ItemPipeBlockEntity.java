package washer.test0mod.block.custom_block_entitys;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.bfs.InTransitItem;
import washer.test0mod.block.bfs.ItemPipeData0;
import washer.test0mod.block.bfs.PipePathFinder;
import washer.test0mod.block.custom_blocks.ItemPipeBlock;
import washer.test0mod.block.enums_.PipePortMode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ItemPipeBlockEntity extends BlockEntity {

    private InTransitItem inTransitItem;
    private Inventory originalInv, targetInv;
    //private ItemStack extractedItem;
    private int cooldown = 0;
    private int maxCooldown = 10;

    public ItemPipeBlockEntity(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.ITEM_PIPE_BLOCK_ENTITY_TYPE, pos, state);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
//        if (!inTransitItem.stack.isEmpty()) {
//            nbt.put("Item", inTransitItem.stack.encode(registryLookup));
//        }
        if (inTransitItem != null) {
            NbtList pathList = new NbtList();
            for (Direction dir : inTransitItem.path) {
                pathList.add(NbtInt.of(dir.getId()));
            }
            nbt.put("Path", pathList);
        }
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);

        List<Direction> path = new ArrayList<>();
        if (nbt.contains("Path", NbtElement.LIST_TYPE)) {
            NbtList list = nbt.getList("Path", NbtElement.INT_TYPE);
            for (int i = 0; i < list.size(); i++) {
                path.add(Direction.byId(list.getInt(i)));
            }
        }

        inTransitItem = new InTransitItem(path);
    }

    public static void tick(World world, BlockPos pos, BlockState state, ItemPipeBlockEntity pipe) {
//        if (pipe.inTransitItem != null && pipe.inTransitItem.stack.isEmpty()) {
//            pipe.inTransitItem = null;
//        }
        if (!world.isClient) {
            if (pipe.cooldown > 0) {
                pipe.cooldown--;
                return;
            }

            if (pipe.inTransitItem == null || pipe.pipeIsDisconnect(world, pos) || pipe.originalInv == null ||
                    pipe.targetInv == null || invIsFull(pipe.targetInv))
            {
                pipe.tryExtract(world, pos, state);
            }
            else {
                pipe.tryAdvance(world, pos, state);
            }
        }
    }

    private void tryExtract(World world, BlockPos pos, BlockState state) {
        if (!isInput(state)) return;

        for (Direction dir : Direction.values()) {

            BlockPos fromPos = pos.offset(dir);
            BlockEntity be = world.getBlockEntity(fromPos);

            if (!(be instanceof Inventory inv)) continue;

            ItemStack extracted = getInvItem(inv);
            if (extracted.isEmpty()) continue;

            // 🔥 BFS：从“当前管道”出发，找接收容器
            ItemPipeData0 data = PipePathFinder.findPath(world, pos, extracted);

            if (data == null) {
                // 找不到路 → 放回去
                return;
            }

            this.inTransitItem = new InTransitItem(data.pathList);
            this.originalInv = inv;
            this.targetInv = data.targetInv;
            this.cooldown = maxCooldown;
            markDirty();
            return;
        }
    }

    private static boolean replaceItem(Inventory inv, ItemStack extracted) {
        if (inv instanceof ElectricFurnaceBlockEntity electricFurnaceBlockEntity_) {
            DefaultedList<ItemStack> stacks = electricFurnaceBlockEntity_.getHeldStacks();

            ItemStack inputSlot = stacks.get(electricFurnaceBlockEntity_.getInputSlotIndex());

            if (inputSlot.isEmpty()) {
                stacks.set(electricFurnaceBlockEntity_.getInputSlotIndex(), extracted);
                return true;
            }

            if (ItemStack.areItemsAndComponentsEqual(inputSlot, extracted) &&
                    (inputSlot.getCount() + extracted.getCount() <= inputSlot.getMaxCount()))
            {
                stacks.set(electricFurnaceBlockEntity_.getInputSlotIndex(),
                        new ItemStack(extracted.getItem(), inputSlot.getCount() + extracted.getCount()));
                return true;
            }

        }
        else {
            if (inv.isEmpty()) {
                inv.setStack(0, extracted);
                return true;
            }

            for (int i = 0; i < inv.size(); i++) {
                ItemStack slot = inv.getStack(i);
                if (slot.isEmpty()) {
                    inv.setStack(i, extracted);
                    return true;
                }
                if (ItemStack.areItemsAndComponentsEqual(slot, extracted) && (slot.getCount() + extracted.getCount() <= slot.getMaxCount())) {
                    inv.setStack(i, new ItemStack(extracted.getItem(), slot.getCount() + extracted.getCount()));
                    return true;
                }
            }

        }
        return false;
    }

    private static boolean isInput(BlockState state) {
        PipePortMode mode = state.get(ItemPipeBlock.PIPE_PORT);
        return mode == PipePortMode.INPUT;// || mode == PipePortMode.BOTH;
    }

    //从容器抽 1 个物品（安全写法）
    private static ItemStack getInvItem(Inventory inv) {
        for (int i = 0; i < inv.size(); i++) {
            ItemStack stack = inv.getStack(i);
            if (!stack.isEmpty()) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    private void tryAdvance(World world, BlockPos pos, BlockState state) {
        if (originalInv != null && targetInv != null) {
            if (originalInv.isEmpty()) {
                originalInv = null;
                targetInv = null;
                return;
            }

            if (originalInv instanceof ElectricFurnaceBlockEntity electricFurnaceBlockEntity_) {
                DefaultedList<ItemStack> stacks = electricFurnaceBlockEntity_.getHeldStacks();
                ItemStack outputSlot = stacks.get(electricFurnaceBlockEntity_.getOutputSlotIndex());
                if (!outputSlot.isEmpty()) {
                    ItemStack itemStack_ = outputSlot.split(1);
                    if (!replaceItem(targetInv, itemStack_)) {
                        outputSlot.increment(1);
                    } else {
                        this.cooldown = maxCooldown;
                        return;
                    }
                    this.cooldown = maxCooldown;
                    originalInv.markDirty();
                    targetInv.markDirty();
                }
            }
            else {
                for (int i = 0; i < originalInv.size(); i++) {
                    ItemStack slot = originalInv.getStack(i);
                    if (!slot.isEmpty()) {
                        ItemStack itemStack_ = slot.split(1);
                        if (!replaceItem(targetInv, itemStack_)) {
                            slot.increment(1);
                        } else {
                            this.cooldown = maxCooldown;
                            return;
                        }
                        this.cooldown = maxCooldown;
                        originalInv.markDirty();
                        targetInv.markDirty();
                    }
                }
            }
        }
        else {
            originalInv = null;
            targetInv = null;
        }
//        if (!inTransitItem.hasNext()) {
//            // 已到终点（理论上不会发生）
//            return;
//        }
//
//        Direction dir = inTransitItem.next();
//
//        BlockPos nextPos = pos.offset(dir);
//        BlockEntity be = world.getBlockEntity(nextPos);
//        // 到达容器
//        if (be instanceof Inventory inv) {
//            PipePortMode mode = state.get(ItemPipeBlock.PIPE_PORT);
//            if (mode == PipePortMode.OUTPUT) {
//                if (insertOne(inv, inTransitItem.stack)) {
//                    inTransitItem = null;
//                    cooldown = 5;
//                    markDirty();
//                    return;
//                }
//            }
//        }
//        // 推给下一个管道
//        if (be instanceof ItemPipeBlockEntity other && other.inTransitItem == null) {
//            other.inTransitItem = this.inTransitItem;
//            this.inTransitItem = null;
//
//            other.cooldown = 5;
//            cooldown = 5;
//
//            other.markDirty();
//            markDirty();
//        }
    }

    private boolean pipeIsDisconnect(World world, BlockPos pos) {
        for (int i = 0; i < this.inTransitItem.pathSize(); i++) {
            Direction dir = this.inTransitItem.getPathElement(i);
            pos = pos.offset(dir);
            BlockEntity be_ = world.getBlockEntity(pos);
            if (!((be_ instanceof ItemPipeBlockEntity) || (be_ instanceof Inventory))) {
                originalInv = null;
                targetInv = null;
                return true;
            }
        }

        return false;
    }

    private static boolean invIsFull(Inventory inv) {
        if (inv instanceof ElectricFurnaceBlockEntity electricFurnaceBlockEntity_) {
            DefaultedList<ItemStack> stacks = electricFurnaceBlockEntity_.getHeldStacks();
            ItemStack inputSlot = stacks.get(electricFurnaceBlockEntity_.getInputSlotIndex());
            if (inputSlot.isEmpty()) return false;

            return inputSlot.getCount() >= inputSlot.getMaxCount();
        }
        else {
            for (int i = 0; i < inv.size(); i++) {
                ItemStack slot = inv.getStack(i);
                if (slot.isEmpty()) return false;

                if (slot.getCount() < slot.getMaxCount()) {
                    return false;
                }
            }
        }

        return true;
    }

    //插入容器（1 个）
//    private static boolean insertOne(Inventory inv, ItemStack stack) {
//        for (int i = 0; i < inv.size(); i++) {
//            ItemStack slot = inv.getStack(i);
//
//            if (slot.isEmpty()) {
//                inv.setStack(i, stack.split(1));
//                inv.markDirty();
//                return true;
//            }
//
//            if (ItemStack.areItemsEqual(slot, stack) && slot.getCount() < slot.getMaxCount()) {
//                slot.increment(1);
//                stack.decrement(1);
//                inv.markDirty();
//                return true;
//            }
//        }
//        return false;
//    }

//    private static boolean isOutput(BlockState state, Direction dir) {
//        PipePortMode mode = state.get(ItemPipeBlock.PIPE_PORT);
//        return mode == PipePortMode.OUTPUT;// || mode == PipePortMode.BOTH;
//    }

//    public void dropContents() {
//        if (world == null || world.isClient) return;
//
//        if (inTransitItem != null && !inTransitItem.stack.isEmpty()) {
//            ItemScatterer.spawn(
//                    world,
//                    pos.getX(),
//                    pos.getY(),
//                    pos.getZ(),
//                    inTransitItem.stack
//            );
//
//            inTransitItem = null;
//            markDirty();
//        }
//    }
}

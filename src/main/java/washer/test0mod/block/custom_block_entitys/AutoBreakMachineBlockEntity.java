package washer.test0mod.block.custom_block_entitys;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.interfaces_.ImplementedInventory;
import washer.test0mod.screen.block.AutoBreakMachineScreenHandler;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class AutoBreakMachineBlockEntity extends BlockEntity implements NamedScreenHandlerFactory, ImplementedInventory {

    public static final int SCAN_INTERVAL = 20 * 2; // 每 3 秒扫描一次
    public static final int MINE_INTERVAL = 10;     // 每 0.5 秒挖 1 个

    private int scanCooldown = SCAN_INTERVAL;
    private int mineCooldown = MINE_INTERVAL;

    private int range = 1; // 1,3,5,7,9

    private final Queue<BlockPos> oreQueue = new ArrayDeque<>();


    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);

    public int timer = 0;

    private final PropertyDelegate propertyDelegate = new PropertyDelegate() {
        @Override
        public int get(int index) {
            return index == 0 ? range : 0;
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) {
                cycleRange();
            }
        }

        @Override
        public int size() {
            return 1;
        }
    };

    public PropertyDelegate getPropertyDelegate() {
        return propertyDelegate;
    }

    public AutoBreakMachineBlockEntity(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.AUTO_BREAK_MACHINE_BLOCK_ENTITY_TYPE, pos, state);
    }

    public void cycleRange() {
        range = switch (range) {
            case 1 -> 3;
            case 3 -> 5;
            case 5 -> 7;
            case 7 -> 9;
            default -> 1;
        };
        markDirty();
    }

    public static void tick(World world, BlockPos pos, BlockState state, AutoBreakMachineBlockEntity blockEntity) {

        if (world.isClient) {
            blockEntity.timer++;
        }
        else {
            if (invIsFull(blockEntity)) {
                return;
            }

            if (--blockEntity.scanCooldown <= 0) {
                blockEntity.scanForOres();
                blockEntity.scanCooldown = SCAN_INTERVAL;
            }

            if (--blockEntity.mineCooldown <= 0) {
                blockEntity.mineOneOre();
                blockEntity.mineCooldown = MINE_INTERVAL;
                blockEntity.markDirty();
            }
        }
    }

    private void scanForOres() {
        oreQueue.clear();

        BlockPos center = pos.down();
        int r = range / 2;

        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                BlockPos checkPos = center.add(dx, 0, dz);
                BlockState state = world.getBlockState(checkPos);

                if (isOre(state)) {
                    oreQueue.add(checkPos.toImmutable());
                }
            }
        }
    }

    private void mineOneOre() {
        if (oreQueue.isEmpty()) return;

        BlockPos target = oreQueue.poll();

        BlockState state = world.getBlockState(target);

        if (!isOre(state)) return; // 已被挖掉 or 被替换

        // 掉落物
        List<ItemStack> drops = Block.getDroppedStacks(
                state,
                (ServerWorld) world,
                target,
                world.getBlockEntity(target)
        );

        // 放进自身容器
        for (ItemStack stack : drops) {
            if (!tryInsertStack(stack)) {
                ItemScatterer.spawn(world, pos.getX(), pos.getY(), pos.getZ(), stack);
            }
        }

        // 粒子
        spawnBreakParticles((ServerWorld) world, target, state);

        // 破坏方块
        world.breakBlock(target, false);
    }

    public boolean tryInsertStack(ItemStack stack) {
        for (int i = 0; i < size(); i++) {
            ItemStack slot = getStack(i);
            // 合并
            if (!slot.isEmpty() && ItemStack.areItemsAndComponentsEqual(slot, stack)) {
                int space = slot.getMaxCount() - slot.getCount();
                if (space > 0) {
                    int move = Math.min(space, stack.getCount());
                    slot.increment(move);
                    stack.decrement(move);
                    if (stack.isEmpty()) return true;
                }
            }
        }

        // 放入空槽
        for (int i = 0; i < size(); i++) {
            ItemStack slot = getStack(i);
            if (slot.isEmpty()) {
                setStack(i, stack.copy());
                stack.setCount(0);
                return true;
            }
        }

        return false; // 放不下
    }

    private static boolean invIsFull(Inventory inv) {
        for (int i = 0; i < inv.size(); i++) {
            ItemStack slot = inv.getStack(i);
            if (slot.isEmpty()) return false;

            if (slot.getCount() < slot.getMaxCount()) {
                return false;
            }
        }

        return true;
    }

    private void spawnBreakParticles(ServerWorld world, BlockPos pos, BlockState state) {
        world.spawnParticles(
                new BlockStateParticleEffect(ParticleTypes.BLOCK, state),
                pos.getX() + 0.5,
                pos.getY() + 0.5,
                pos.getZ() + 0.5,
                20,
                0.25, 0.25, 0.25,
                0.05
        );
    }

    private boolean isOre(BlockState state) {
        return state.isIn(BlockTags.COAL_ORES) ||
                state.isIn(BlockTags.COPPER_ORES) ||
                state.isIn(BlockTags.DIAMOND_ORES) ||
                state.isIn(BlockTags.EMERALD_ORES) ||
                state.isIn(BlockTags.IRON_ORES) ||
                state.isIn(BlockTags.GOLD_ORES) ||
                state.isIn(BlockTags.LAPIS_ORES) ||
                state.isIn(BlockTags.REDSTONE_ORES);
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    // 这些方法来自 NamedScreenHandlerFactory 接口
    // createMenu 会创建 ScreenHandler 自身
    // getDisplayName 会提供名称，名称通常显示在顶部
    @Override
    public Text getDisplayName() {
        return Text.translatable(getCachedState().getBlock().getTranslationKey());
    }

    @Override
    public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new AutoBreakMachineScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }

    // 以下两个方法，旧版本请移除参数 `registryLookup`。
    @Override
    public void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        Inventories.readNbt(nbt, this.inventory, registryLookup);
        range = nbt.getInt("range");
    }

    @Override
    public void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        Inventories.writeNbt(nbt, this.inventory, registryLookup);
        nbt.putInt("range", range);
    }
}

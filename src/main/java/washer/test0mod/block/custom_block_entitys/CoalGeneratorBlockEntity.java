package washer.test0mod.block.custom_block_entitys;

import com.google.common.collect.Maps;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.util.Util;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.interfaces_.ImplementedInventory;

import java.util.Map;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class CoalGeneratorBlockEntity extends BlockEntity implements ImplementedInventory {
    private int energy = 0;
    private final int MAX_CAPACITY = 100000;
    private int burnTime = 0; // 当前燃料剩余燃烧时间
    private int maxBurnTime = 0; // 燃料总燃烧时间

    protected final PropertyDelegate propertyDelegate = new PropertyDelegate() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> CoalGeneratorBlockEntity.this.energy;
                case 1 -> CoalGeneratorBlockEntity.this.burnTime;
                case 2 -> CoalGeneratorBlockEntity.this.maxBurnTime;
                case 3 -> CoalGeneratorBlockEntity.this.MAX_CAPACITY;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0:
                    CoalGeneratorBlockEntity.this.energy = value;
                    break;
                case 1:
                    CoalGeneratorBlockEntity.this.burnTime = value;
                    break;
                case 2:
                    CoalGeneratorBlockEntity.this.maxBurnTime = value;
                    break;
//                case 3:
//                    CoalGeneratorBlockEntity.this.maxCapacity = value;
            }
        }

        @Override
        public int size() {
            return 4;
        }
    };

    @Nullable
    private static volatile Map<Item, Integer> fuelTimes;

    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(1, ItemStack.EMPTY);

    public CoalGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.COAL_GENERATOR_BLOCK_ENTITY_TYPE, pos, state);
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    public static void tick(World world, BlockPos pos, BlockState state, CoalGeneratorBlockEntity coalGeneratorBlockEntity_) {
        if (world.isClient) return;

        // 1. 如果正在燃烧，产生能量
        if (coalGeneratorBlockEntity_.burnTime > 0) {
            coalGeneratorBlockEntity_.burnTime--;
            // 假设每 tick 产生 10E
            coalGeneratorBlockEntity_.energy = Math.min(coalGeneratorBlockEntity_.MAX_CAPACITY, coalGeneratorBlockEntity_.energy + 10);
            markDirty(world, pos, state);
        }

        // 2. 如果能量不满且没有在燃烧，尝试消耗燃料
        if (coalGeneratorBlockEntity_.energy < coalGeneratorBlockEntity_.MAX_CAPACITY && coalGeneratorBlockEntity_.burnTime <= 0) {
            ItemStack fuel = coalGeneratorBlockEntity_.getStack(0); // 获取输入槽物品
            if (!fuel.isEmpty() && !fuel.isOf(Items.LAVA_BUCKET)) { // 排除岩浆桶
                int time = getFuelTime(fuel);
                if (time > 0) {
                    coalGeneratorBlockEntity_.maxBurnTime = time;
                    coalGeneratorBlockEntity_.burnTime = time;
                    fuel.decrement(1);

                    coalGeneratorBlockEntity_.markDirty();
                }
            }
        }

        // 3. 能量向周围方块传输逻辑 (需调用 Energy API)
    }

    private static int getFuelTime(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        } else {
            Item item = stack.getItem();
            return createFuelTimeMap().getOrDefault(item, 0);
        }
    }

    public static Map<Item, Integer> createFuelTimeMap() {
        Map<Item, Integer> map = fuelTimes;
        if (map != null) {
            return map;
        } else {
            Map<Item, Integer> map2 = Maps.<Item, Integer>newLinkedHashMap();
            addFuel(map2, Items.LAVA_BUCKET, 20000);
            addFuel(map2, Blocks.COAL_BLOCK, 16000);
            addFuel(map2, Items.BLAZE_ROD, 2400);
            addFuel(map2, Items.COAL, 1600);
            addFuel(map2, Items.CHARCOAL, 1600);
            addFuel(map2, ItemTags.LOGS, 300);
            addFuel(map2, ItemTags.BAMBOO_BLOCKS, 300);
            addFuel(map2, ItemTags.PLANKS, 300);
            addFuel(map2, Blocks.BAMBOO_MOSAIC, 300);
            addFuel(map2, ItemTags.WOODEN_STAIRS, 300);
            addFuel(map2, Blocks.BAMBOO_MOSAIC_STAIRS, 300);
            addFuel(map2, ItemTags.WOODEN_SLABS, 150);
            addFuel(map2, Blocks.BAMBOO_MOSAIC_SLAB, 150);
            addFuel(map2, ItemTags.WOODEN_TRAPDOORS, 300);
            addFuel(map2, ItemTags.WOODEN_PRESSURE_PLATES, 300);
            addFuel(map2, ItemTags.WOODEN_FENCES, 300);
            addFuel(map2, ItemTags.FENCE_GATES, 300);
            addFuel(map2, Blocks.NOTE_BLOCK, 300);
            addFuel(map2, Blocks.BOOKSHELF, 300);
            addFuel(map2, Blocks.CHISELED_BOOKSHELF, 300);
            addFuel(map2, Blocks.LECTERN, 300);
            addFuel(map2, Blocks.JUKEBOX, 300);
            addFuel(map2, Blocks.CHEST, 300);
            addFuel(map2, Blocks.TRAPPED_CHEST, 300);
            addFuel(map2, Blocks.CRAFTING_TABLE, 300);
            addFuel(map2, Blocks.DAYLIGHT_DETECTOR, 300);
            addFuel(map2, ItemTags.BANNERS, 300);
            addFuel(map2, Items.BOW, 300);
            addFuel(map2, Items.FISHING_ROD, 300);
            addFuel(map2, Blocks.LADDER, 300);
            addFuel(map2, ItemTags.SIGNS, 200);
            addFuel(map2, ItemTags.HANGING_SIGNS, 800);
            addFuel(map2, Items.WOODEN_SHOVEL, 200);
            addFuel(map2, Items.WOODEN_SWORD, 200);
            addFuel(map2, Items.WOODEN_HOE, 200);
            addFuel(map2, Items.WOODEN_AXE, 200);
            addFuel(map2, Items.WOODEN_PICKAXE, 200);
            addFuel(map2, ItemTags.WOODEN_DOORS, 200);
            addFuel(map2, ItemTags.BOATS, 1200);
            addFuel(map2, ItemTags.WOOL, 100);
            addFuel(map2, ItemTags.WOODEN_BUTTONS, 100);
            addFuel(map2, Items.STICK, 100);
            addFuel(map2, ItemTags.SAPLINGS, 100);
            addFuel(map2, Items.BOWL, 100);
            addFuel(map2, ItemTags.WOOL_CARPETS, 67);
            addFuel(map2, Blocks.DRIED_KELP_BLOCK, 4001);
            addFuel(map2, Items.CROSSBOW, 300);
            addFuel(map2, Blocks.BAMBOO, 50);
            addFuel(map2, Blocks.DEAD_BUSH, 100);
            addFuel(map2, Blocks.SCAFFOLDING, 50);
            addFuel(map2, Blocks.LOOM, 300);
            addFuel(map2, Blocks.BARREL, 300);
            addFuel(map2, Blocks.CARTOGRAPHY_TABLE, 300);
            addFuel(map2, Blocks.FLETCHING_TABLE, 300);
            addFuel(map2, Blocks.SMITHING_TABLE, 300);
            addFuel(map2, Blocks.COMPOSTER, 300);
            addFuel(map2, Blocks.AZALEA, 100);
            addFuel(map2, Blocks.FLOWERING_AZALEA, 100);
            addFuel(map2, Blocks.MANGROVE_ROOTS, 300);
            fuelTimes = map2;
            return map2;
        }
    }

    private static void addFuel(Map<Item, Integer> fuelTimes, TagKey<Item> tag, int fuelTime) {
        for (RegistryEntry<Item> registryEntry : Registries.ITEM.iterateEntries(tag)) {
            if (!isNonFlammableWood(registryEntry.value())) {
                fuelTimes.put(registryEntry.value(), fuelTime);
            }
        }
    }

    private static void addFuel(Map<Item, Integer> fuelTimes, ItemConvertible item, int fuelTime) {
        Item item2 = item.asItem();
        if (isNonFlammableWood(item2)) {
            if (SharedConstants.isDevelopment) {
                throw Util.throwOrPause(
                        new IllegalStateException(
                                "A developer tried to explicitly make fire resistant item " + item2.getName(null).getString() + " a furnace fuel. That will not work!"
                        )
                );
            }
        } else {
            fuelTimes.put(item2, fuelTime);
        }
    }

    private static boolean isNonFlammableWood(Item item) {
        return item.getRegistryEntry().isIn(ItemTags.NON_FLAMMABLE_WOOD);
    }
}

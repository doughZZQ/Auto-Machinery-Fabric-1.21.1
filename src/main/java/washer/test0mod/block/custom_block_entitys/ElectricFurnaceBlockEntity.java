package washer.test0mod.block.custom_block_entitys;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.recipe.*;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.custom_blocks.ElectricFurnaceBlock;
import washer.test0mod.screen.block.ElectricFurnaceScreenHandler;

import java.util.List;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ElectricFurnaceBlockEntity extends LockableContainerBlockEntity implements SidedInventory, RecipeUnlocker, RecipeInputProvider {

    protected static final int INPUT_SLOT_INDEX = 0;
    protected static final int OUTPUT_SLOT_INDEX = 1;
    private static final int[] TOP_SLOTS = new int[] {0};
    private static final int[] BOTTOM_SLOTS = new int[] {1};
    private static final int[] SIDE_SLOTS = new int[] {1};
    //public static final int BURN_TIME_PROPERTY_INDEX = 0;
    public static final int ENERGY_QUANTITY_TOTAL_PROPERTY_INDEX = 0;
    public static final int ENERGY_QUANTITY_PROPERTY_INDEX = 1; //能量属性索引
    public static final int COOK_TIME_PROPERTY_INDEX = 2;
    public static final int COOK_TIME_TOTAL_PROPERTY_INDEX = 3;
    public static final int PROPERTY_COUNT = 4;
    public static final int DEFAULT_COOK_TIME = 80;
    public static final int MAX_ENERGY_QUANTITY = 4000;
    protected DefaultedList<ItemStack> inventory = DefaultedList.ofSize(2, ItemStack.EMPTY);
    //int burnTime;
    int energyQuantity;
    int energyQuantityTotal;
    int cookTime;
    int cookTimeTotal = DEFAULT_COOK_TIME;;
    protected final PropertyDelegate propertyDelegate = new PropertyDelegate() {
        @Override
        public int get(int index) {
            switch (index) {
                case 0:
                    return ElectricFurnaceBlockEntity.this.MAX_ENERGY_QUANTITY;
                case 1:
                    return ElectricFurnaceBlockEntity.this.energyQuantity;
                case 2:
                    return ElectricFurnaceBlockEntity.this.cookTime;
                case 3:
                    return ElectricFurnaceBlockEntity.this.cookTimeTotal;
                default:
                    return 0;
            }
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0:
                    ElectricFurnaceBlockEntity.this.energyQuantityTotal = value;
                    break;
                case 1:
                    ElectricFurnaceBlockEntity.this.energyQuantity = value;
                    break;
                case 2:
                    ElectricFurnaceBlockEntity.this.cookTime = value;
                    break;
                case 3:
                    ElectricFurnaceBlockEntity.this.cookTimeTotal = value;
            }
        }

        @Override
        public int size() {
            return 4;
        }
    };
    private final Object2IntOpenHashMap<Identifier> recipesUsed = new Object2IntOpenHashMap<>();
    private final RecipeManager.MatchGetter<SingleStackRecipeInput, ? extends AbstractCookingRecipe> matchGetter;

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState state)
    {
        super(Test0ModBlockEntityTypes.ELECTRIC_FURNACE_BLOCK_ENTITY_TYPE, pos, state);
        this.matchGetter = RecipeManager.createCachedMatchGetter(RecipeType.SMELTING);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        this.inventory = DefaultedList.ofSize(this.size(), ItemStack.EMPTY);
        Inventories.readNbt(nbt, this.inventory, registryLookup);
        //this.burnTime = nbt.getShort("BurnTime");
        this.cookTime = nbt.getShort("CookTime");
        this.cookTimeTotal = nbt.getShort("CookTimeTotal");
        if (this.cookTimeTotal == 0) {
            this.cookTimeTotal = DEFAULT_COOK_TIME;
        }
        this.energyQuantity = nbt.getInt("EnergyQuantity");
        NbtCompound nbtCompound = nbt.getCompound("RecipesUsed");

        for (String string : nbtCompound.getKeys()) {
            this.recipesUsed.put(Identifier.of(string), nbtCompound.getInt(string));
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        //nbt.putShort("BurnTime", (short)this.burnTime);
        nbt.putShort("CookTime", (short)this.cookTime);
        nbt.putShort("CookTimeTotal", (short)this.cookTimeTotal);
        nbt.putInt("EnergyQuantity", this.energyQuantity);
        Inventories.writeNbt(nbt, this.inventory, registryLookup);
        NbtCompound nbtCompound = new NbtCompound();
        this.recipesUsed.forEach((identifier, count) -> nbtCompound.putInt(identifier.toString(), count));
        nbt.put("RecipesUsed", nbtCompound);
    }

    public static void tick(World world, BlockPos pos, BlockState state, ElectricFurnaceBlockEntity blockEntity) {
        boolean bl = blockEntity.hasEnergy();
        boolean bl2 = false;
        ItemStack itemStack2 = blockEntity.inventory.get(INPUT_SLOT_INDEX);
        boolean bl3 = !itemStack2.isEmpty();

        if (bl3 && blockEntity.hasEnergy() ) {
            blockEntity.energyQuantity--;
        }

        if (blockEntity.hasEnergy() || bl3) {
            RecipeEntry<?> recipeEntry;
            if (bl3) {
                recipeEntry = (RecipeEntry<?>)blockEntity.matchGetter.getFirstMatch(new SingleStackRecipeInput(itemStack2), world).orElse(null);
            }
            else {
                recipeEntry = null;
            }

            int i = blockEntity.getMaxCountPerStack();
//            if (!blockEntity.isBurning() && canAcceptRecipeOutput(world.getRegistryManager(), recipeEntry, blockEntity.inventory, i)) {
//                blockEntity.burnTime = blockEntity.getFuelTime(itemStack);
//                blockEntity.fuelTime = blockEntity.burnTime;
//                if (blockEntity.isBurning()) {
//                    bl2 = true;
//                    if (bl4) {
//                        Item item = itemStack.getItem();
//                        itemStack.decrement(1);
//                        if (itemStack.isEmpty()) {
//                            Item item2 = item.getRecipeRemainder();
//                            blockEntity.inventory.set(1, item2 == null ? ItemStack.EMPTY : new ItemStack(item2));
//                        }
//                    }
//                }
//            }
            if (blockEntity.hasEnergy() && canAcceptRecipeOutput(world.getRegistryManager(), recipeEntry, blockEntity.inventory, i)) {
                blockEntity.cookTime++;
                if (blockEntity.cookTime == blockEntity.cookTimeTotal) {
                    blockEntity.cookTime = 0;
                    blockEntity.cookTimeTotal = DEFAULT_COOK_TIME;
                    if (craftRecipe(world.getRegistryManager(), recipeEntry, blockEntity.inventory, i)) {
                        blockEntity.setLastRecipe(recipeEntry);
                    }
                    bl2 = true;
                }
            }
            else {
                blockEntity.cookTime = 0;
            }
        }
        else if (!blockEntity.hasEnergy() && blockEntity.cookTime > 0) {
            blockEntity.cookTime = MathHelper.clamp(blockEntity.cookTime - 2, 0, blockEntity.cookTimeTotal);
        }

        // 确定当前是否应该处于亮起状态：有能量 且 正在烧制(cookTime > 0)
        // 或者如果你希望只要有能量就亮，则保留 blockEntity.hasEnergy()
        boolean shouldBeLit = blockEntity.hasEnergy() && blockEntity.cookTime > 0;

        if (state.get(ElectricFurnaceBlock.LIT) != shouldBeLit) {
            bl2 = true;
            // 更新状态并替换
            state = state.with(ElectricFurnaceBlock.LIT, shouldBeLit);
            world.setBlockState(pos, state, Block.NOTIFY_ALL);
        }

        if (bl2) {
            blockEntity.markDirty();
        }
//        if (bl2) {
//            markDirty(world, pos, state);
//        }
    }

    private boolean hasEnergy() {
        return this.energyQuantity > 0;
    }

    private static boolean craftRecipe(DynamicRegistryManager registryManager, @Nullable RecipeEntry<?> recipe,
                                       DefaultedList<ItemStack> slots, int count) {
        if (recipe != null && canAcceptRecipeOutput(registryManager, recipe, slots, count)) {
            ItemStack itemStack = slots.get(INPUT_SLOT_INDEX);
            ItemStack itemStack2 = recipe.value().getResult(registryManager);
            ItemStack itemStack3 = slots.get(OUTPUT_SLOT_INDEX);
            if (itemStack3.isEmpty()) {
                slots.set(OUTPUT_SLOT_INDEX, itemStack2.copy());
            } else if (ItemStack.areItemsAndComponentsEqual(itemStack3, itemStack2)) {
                itemStack3.increment(1);
            }
            itemStack.decrement(1);
            return true;
        }
        else {
            return false;
        }
    }

    private static boolean canAcceptRecipeOutput(DynamicRegistryManager registryManager, @Nullable RecipeEntry<?> recipe,
                                                 DefaultedList<ItemStack> slots, int count)
    {
        if (!slots.get(INPUT_SLOT_INDEX).isEmpty() && recipe != null) {
            ItemStack itemStack = recipe.value().getResult(registryManager);
            if (itemStack.isEmpty()) {
                return false;
            } else {
                ItemStack itemStack2 = slots.get(OUTPUT_SLOT_INDEX);
                if (itemStack2.isEmpty()) {
                    return true;
                } else if (!ItemStack.areItemsAndComponentsEqual(itemStack2, itemStack)) {
                    return false;
                } else {
                    return itemStack2.getCount() < count && itemStack2.getCount() < itemStack2.getMaxCount() || itemStack2.getCount() < itemStack.getMaxCount();
                }
            }
        } else {
            return false;
        }
    }

    @Override
    protected Text getContainerName() {
        return null;
    }

    @Override
    protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
        this.inventory = inventory;
    }

    @Override
    public void setStack(int slot, ItemStack stack) {
        ItemStack itemStack = this.inventory.get(slot);
        boolean bl = !stack.isEmpty() && ItemStack.areItemsAndComponentsEqual(itemStack, stack);
        this.inventory.set(slot, stack);
        stack.capCount(this.getMaxCount(stack));
        if (slot == INPUT_SLOT_INDEX && !bl) {
            this.cookTimeTotal = DEFAULT_COOK_TIME;
            this.cookTime = 0;
            this.markDirty();
        }
    }

    @Override
    public DefaultedList<ItemStack> getHeldStacks() {
        return this.inventory;
    }

    @Override
    protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
        return null;
    }

    @Override
    public int[] getAvailableSlots(Direction side) {
        if (side == Direction.DOWN) {
            return BOTTOM_SLOTS;
        } else {
            return side == Direction.UP ? TOP_SLOTS : SIDE_SLOTS;
        }
    }

    @Override
    public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
        return this.isValid(slot, stack);
    }

    @Override
    public boolean canExtract(int slot, ItemStack stack, Direction dir) {
        return !this.isValid(slot, stack);
    }

    public int getInputSlotIndex() {
        return INPUT_SLOT_INDEX;
    }

    public int getOutputSlotIndex() {
        return OUTPUT_SLOT_INDEX;
    }

    @Override
    public boolean isValid(int slot, ItemStack stack) {
        return slot != OUTPUT_SLOT_INDEX;
    }

    @Override
    public int size() {
        return this.inventory.size();
    }

    @Override
    public void provideRecipeInputs(RecipeMatcher finder) {
        for (ItemStack itemStack : this.inventory) {
            finder.addInput(itemStack);
        }
    }

    @Override
    public void setLastRecipe(@Nullable RecipeEntry<?> recipe) {
        if (recipe != null) {
            Identifier identifier = recipe.id();
            this.recipesUsed.addTo(identifier, 1);
        }
    }

    @Override
    public @Nullable RecipeEntry<?> getLastRecipe() {
        return null;
    }

    @Override
    public void unlockLastRecipe(PlayerEntity player, List<ItemStack> ingredients) {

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
        System.out.println("ElectricFurnaceBlockEntity 中的 createMenu 方法被调用~");
        return new ElectricFurnaceScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }

    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        return createNbt(registryLookup);
    }
}

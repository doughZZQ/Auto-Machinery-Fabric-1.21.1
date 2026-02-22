package washer.test0mod.screen.block;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

import washer.test0mod.screen.Test0ModScreenHandler;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ElectricFurnaceScreenHandler extends AbstractRecipeScreenHandler<SingleStackRecipeInput, AbstractCookingRecipe> {
    protected static final int INPUT_SLOT_INDEX = 0;
    protected static final int OUTPUT_SLOT_INDEX = 1;

    private final Inventory inventory;
    private final PropertyDelegate propertyDelegate;
    protected final World world;
    private final RecipeType<? extends AbstractCookingRecipe> recipeType;
    private final RecipeBookCategory category;

    public ElectricFurnaceScreenHandler(int syncId, PlayerInventory playerInventory)
    {
        this(syncId, playerInventory, new SimpleInventory(2), new ArrayPropertyDelegate(4));
    }

    public ElectricFurnaceScreenHandler(int syncId,
                                        PlayerInventory playerInventory,
                                        Inventory inventory,
                                        PropertyDelegate propertyDelegate)
    {
        super(Test0ModScreenHandler.ELECTRIC_FURNACE_SCREEN_HANDLER, syncId);
        this.recipeType = RecipeType.SMELTING;
        this.category = RecipeBookCategory.FURNACE;
        checkSize(inventory, 2);
        checkDataCount(propertyDelegate, 4);
        this.inventory = inventory;
        this.propertyDelegate = propertyDelegate;
        this.world = playerInventory.player.getWorld();
        this.addSlot(new Slot(inventory, INPUT_SLOT_INDEX, 54, 29));
        this.addSlot(new Slot(inventory, OUTPUT_SLOT_INDEX, 114, 30));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }

        for (int i = 0; i < 9; i++) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
        System.out.println("ElectricFurnaceScreenHandler 构造器被调用~");
        inventory.onOpen(playerInventory.player);
        this.addProperties(propertyDelegate);
    }

    @Override
    public void populateRecipeFinder(RecipeMatcher finder) {
        if (this.inventory instanceof RecipeInputProvider) {
            ((RecipeInputProvider)this.inventory).provideRecipeInputs(finder);
        }
    }

    @Override
    public void clearCraftingSlots() {
        this.getSlot(INPUT_SLOT_INDEX).setStackNoCallbacks(ItemStack.EMPTY);
        this.getSlot(OUTPUT_SLOT_INDEX).setStackNoCallbacks(ItemStack.EMPTY);
    }

    @Override
    public boolean matches(RecipeEntry<AbstractCookingRecipe> recipe) {
        return recipe.value().matches(new SingleStackRecipeInput(this.inventory.getStack(INPUT_SLOT_INDEX)), this.world);
    }

    @Override
    public int getCraftingResultSlotIndex() {
        return OUTPUT_SLOT_INDEX;
    }

    @Override
    public int getCraftingWidth() {
        return 1;
    }

    @Override
    public int getCraftingHeight() {
        return 1;
    }

    @Override
    public int getCraftingSlotCount() {
        return 2;
    }

    @Override
    public RecipeBookCategory getCategory() {
        return this.category;
    }

    @Override
    public boolean canInsertIntoSlot(int index) {
        return true;
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slot) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot2 = this.slots.get(slot);
        if (slot2 != null && slot2.hasStack()) {
            ItemStack itemStack2 = slot2.getStack();
            itemStack = itemStack2.copy();
            if (slot == 1) {
                if (!this.insertItem(itemStack2, 2, 38, true)) {
                    return ItemStack.EMPTY;
                }

                slot2.onQuickTransfer(itemStack2, itemStack);
            }
            else if (slot != 0) {
                if (this.isSmeltable(itemStack2)) {
                    if (!this.insertItem(itemStack2, 0, 1, false)) {
                        return ItemStack.EMPTY;
                    }
                }
                else if (slot >= 2 && slot < 29) {
                    if (!this.insertItem(itemStack2, 29, 38, false)) {
                        return ItemStack.EMPTY;
                    }
                }
                else if (slot >= 29 && slot < 38 && !this.insertItem(itemStack2, 2, 29, false)) {
                    return ItemStack.EMPTY;
                }
            }
            else if (!this.insertItem(itemStack2, 2, 38, false)) {
                return ItemStack.EMPTY;
            }

            if (itemStack2.isEmpty()) {
                slot2.setStack(ItemStack.EMPTY);
            }
            else {
                slot2.markDirty();
            }

            if (itemStack2.getCount() == itemStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot2.onTakeItem(player, itemStack2);
        }

        return itemStack;
    }

    protected boolean isSmeltable(ItemStack itemStack) {
        return this.world.getRecipeManager().getFirstMatch(this.recipeType, new SingleStackRecipeInput(itemStack), this.world).isPresent();
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return this.inventory.canPlayerUse(player);
    }

    public float getCookProgress() {
        int i = this.propertyDelegate.get(2);
        int j = this.propertyDelegate.get(3);
        return j != 0 && i != 0 ? MathHelper.clamp((float)i / j, 0.0F, 1.0F) : 0.0F;
    }

    public float getEnergyProgress() {
        int i = this.propertyDelegate.get(1);
        int j = this.propertyDelegate.get(0);
        return j != 0 && i != 0 ? MathHelper.clamp((float)i / j, 0.0F, 1.0F) : 0.0F;
    }

    public boolean isBurning() {
        return this.propertyDelegate.get(1) > 0;
    }

    public int getEnergy() {
        return this.propertyDelegate.get(1);
    }

    public int getTotalEnergy() {
        return this.propertyDelegate.get(0);
    }

    public void addEnergy(int amount) {
        this.propertyDelegate.set(1, this.propertyDelegate.get(1) + amount);

        if (this.propertyDelegate.get(1) > this.propertyDelegate.get(0)) {
            this.propertyDelegate.set(1, this.propertyDelegate.get(0));
        }
    }
}

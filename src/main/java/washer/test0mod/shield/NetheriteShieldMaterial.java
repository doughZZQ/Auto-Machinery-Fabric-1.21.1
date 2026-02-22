package washer.test0mod.shield;

import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.TagKey;
import washer.test0mod.item.Test0ModItems;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class NetheriteShieldMaterial implements ToolMaterial {
    @Override
    public int getDurability() {
        return 2500;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return 0.0f;
    }

    @Override
    public float getAttackDamage() {
        return 0.0f;
    }

    @Override
    public TagKey<Block> getInverseTag() {
        return null;
    }

    @Override
    public int getEnchantability() {
        return 13;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(Test0ModItems.CUSTOM_ITEM);
    }
}

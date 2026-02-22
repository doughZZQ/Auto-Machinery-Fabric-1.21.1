package washer.test0mod.item;

import net.fabricmc.fabric.api.registry.FuelRegistry;
//import net.minecraft.component.DataComponentTypes;
//import net.minecraft.component.type.UnbreakableComponent;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.PickaxeItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import washer.test0mod.Test0Mod;
import washer.test0mod.armor.Test0ModArmorMaterials;
import washer.test0mod.block.Test0ModBlocks;
import washer.test0mod.item.custom_Items.Chisel;
import washer.test0mod.item.custom_Items.CustomItem0;
import washer.test0mod.item.custom_Items.LightningStick;
import washer.test0mod.tool.EnderSteelToolMaterial;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModItems {

    //物品
    public static final CustomItem0 CUSTOM_ITEM = registerItem("custom_item", new CustomItem0(new Item.Settings()
            .maxCount(16)));//.component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))));

    public static final LightningStick LIGHTNING_STICK = registerItem("lightning_stick", new LightningStick(new Item.Settings()));

    public static final Item CAULIFLOWER = registerItem("cauliflower", new Item(new Item.Settings()
            .food(Test0ModFoodComponents.CAULIFLOWER)));

    //盔甲
    public static final Item GUIDITE_HELMET = registerItem( "guidite_helmet", new ArmorItem(Test0ModArmorMaterials.GUIDITE, ArmorItem.Type.HELMET,
            new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(Test0ModArmorMaterials.GUIDITE_DURABILITY_MULTIPLIER))));

    public static final Item GUIDITE_CHESTPLATE = registerItem("guidite_chestplate", new ArmorItem(Test0ModArmorMaterials.GUIDITE, ArmorItem.Type.CHESTPLATE,
            new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(Test0ModArmorMaterials.GUIDITE_DURABILITY_MULTIPLIER))));

    public static final Item GUIDITE_LEGGINGS = registerItem("guidite_leggings", new ArmorItem(Test0ModArmorMaterials.GUIDITE, ArmorItem.Type.LEGGINGS,
            new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(Test0ModArmorMaterials.GUIDITE_DURABILITY_MULTIPLIER))));

    public static final Item GUIDITE_BOOTS = registerItem("guidite_boots", new ArmorItem(Test0ModArmorMaterials.GUIDITE, ArmorItem.Type.BOOTS,
            new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(Test0ModArmorMaterials.GUIDITE_DURABILITY_MULTIPLIER))));

    //工具
    public static final EnderSteelToolMaterial ENDER_STEEL_MATERIAL_INSTANCE = new EnderSteelToolMaterial();

    public static final Item ENDER_STEEL_PICKAXE = registerItem("ender_steel_pickaxe",
            new PickaxeItem(ENDER_STEEL_MATERIAL_INSTANCE, new Item.Settings()));

    public static final Chisel CHISEL = registerItem("chisel",
            new Chisel(new Item.Settings().maxCount(1).maxDamage(120)));

    //植物
    public static final Item RAW_IRON_TEA_SEEDS = registerItem("raw_iron_tea_seeds",
            new AliasedBlockItem(Test0ModBlocks.RAW_IRON_TEA_SEED, new Item.Settings()));



    private static <T extends Item> T registerItem(String path, T item) {
        return Registry.register(Registries.ITEM, Identifier.of(Test0Mod.MOD_ID, path), item);
    }

    public static void initialize() {

    }

    public static void registerFuels() {
        FuelRegistry.INSTANCE.add(CUSTOM_ITEM, 300);
    }

}

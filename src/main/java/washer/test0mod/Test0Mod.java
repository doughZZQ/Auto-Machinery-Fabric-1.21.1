package washer.test0mod;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import washer.test0mod.armor.Test0ModArmorMaterials;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.Test0ModBlocks;
import washer.test0mod.data_component.Test0ModDataComponentTypes;
import washer.test0mod.enchantment.effect.Test0ModEnchantmentEffects;
import washer.test0mod.item.Test0ModItemGroups;
import washer.test0mod.item.Test0ModItems;
import washer.test0mod.network.Test0ModNetworking;
import washer.test0mod.screen.Test0ModScreenHandler;

public class Test0Mod implements ModInitializer {
	public static final String MOD_ID = "test0mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        Test0ModArmorMaterials.initialize();
        Test0ModItems.initialize();
        Test0ModItems.registerFuels();
        Test0ModBlocks.initialize();
        Test0ModBlockEntityTypes.initialize();
        Test0ModEnchantmentEffects.registerModEnchantmentEffects();
        Test0ModDataComponentTypes.initialize();
        Test0ModItemGroups.initialize();
        Test0ModScreenHandler.initialize();
        Test0ModNetworking.initialize();
        //==================================
	}
}

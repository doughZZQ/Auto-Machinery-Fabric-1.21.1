package washer.test0mod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import washer.test0mod.datagen.*;

public class Test0ModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(Test0ModBlockTagProvider::new);
        pack.addProvider(Test0ModItemTagProvider::new);
        pack.addProvider(Test0ModLootTableProvider::new);
        pack.addProvider(Test0ModModelProvider::new);
        pack.addProvider(Test0ModRecipeProvider::new);
	}
}

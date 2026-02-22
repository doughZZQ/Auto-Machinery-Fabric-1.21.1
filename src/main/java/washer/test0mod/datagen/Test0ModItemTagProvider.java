package washer.test0mod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import washer.test0mod.util.ModTags;

import java.util.concurrent.CompletableFuture;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public Test0ModItemTagProvider(FabricDataOutput output,
                                   CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture)
    {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

    }
}

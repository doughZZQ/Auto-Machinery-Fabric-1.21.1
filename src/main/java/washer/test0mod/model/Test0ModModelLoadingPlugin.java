package washer.test0mod.model;

import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.util.Identifier;
import washer.test0mod.model.custom_models.FourSidedFurnaceModel;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModModelLoadingPlugin implements ModelLoadingPlugin {

    public static final ModelIdentifier FOUR_SIDED_FURNACE_MODEL =
            new ModelIdentifier(Identifier.of("test0mod", "four_sided_furnace"), "");

    public static final ModelIdentifier FOUR_SIDED_FURNACE_MODEL_ITEM =
            new ModelIdentifier(Identifier.of("test0mod", "four_sided_furnace"), "inventory");

    @Override
    public void onInitializeModelLoader(Context pluginContext) {
        // 我们需要在模型被加载时添加模型
        pluginContext.modifyModelOnLoad().register((original, context) -> {
            // 这个每次加载模型时都会调用，所以确保我们只针对我们的
            final ModelIdentifier id = context.topLevelId();
            if(id != null && (id.equals(FOUR_SIDED_FURNACE_MODEL) || id.equals(FOUR_SIDED_FURNACE_MODEL_ITEM))) {
                return new FourSidedFurnaceModel();
            } else {
                // 如果不修改模型，就照样返回原来的
                return original;
            }
        });
    }
}

package washer.test0mod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.Test0ModBlocks;
import washer.test0mod.block.block_entity_renderer.AutoBreakMachineBlockEntityRenderer;
import washer.test0mod.block.block_entity_renderer.RecordPlayerBlockEntityRenderer;
import washer.test0mod.model.Test0ModModelLoadingPlugin;
import washer.test0mod.screen.Test0ModScreenHandler;
import washer.test0mod.screen.block.AutoBreakMachineScreen;
import washer.test0mod.screen.block.BoxBlockScreen;
import washer.test0mod.screen.block.ElectricFurnaceScreen;

public class Test0ModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        BlockRenderLayerMap.INSTANCE.putBlock(Test0ModBlocks.PINK_GARNET_DOOR, RenderLayer.getCutout());

        ColorProviderRegistry.BLOCK.register((state, view, pos, tintIndex) -> {
                    return (view != null && view.getBlockEntityRenderData(pos) instanceof Integer integer) ?
                            integer : 0x3495eb;
                },
                Test0ModBlocks.COLOR_BLOCK_0);

        ModelLoadingPlugin.register(new Test0ModModelLoadingPlugin());

        BlockEntityRendererFactories.register(Test0ModBlockEntityTypes.RECORD_PLAYER_BLOCK_ENTITY_TYPE,
                RecordPlayerBlockEntityRenderer::new);

        BlockEntityRendererFactories.register(Test0ModBlockEntityTypes.AUTO_BREAK_MACHINE_BLOCK_ENTITY_TYPE,
                AutoBreakMachineBlockEntityRenderer::new);

        HandledScreens.register(Test0ModScreenHandler.BOX_SCREEN_HANDLER, BoxBlockScreen::new);
        HandledScreens.register(Test0ModScreenHandler.AUTO_BREAK_MACHINE_SCREEN_HANDLER, AutoBreakMachineScreen::new);
        HandledScreens.register(Test0ModScreenHandler.ELECTRIC_FURNACE_SCREEN_HANDLER, ElectricFurnaceScreen::new);

        BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(), Test0ModBlocks.RAW_IRON_TEA_SEED);
    }
}

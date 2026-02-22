package washer.test0mod.block.block_entity_renderer;

import net.minecraft.block.TintedGlassBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import washer.test0mod.block.Test0ModBlocks;
import washer.test0mod.block.custom_block_entitys.AutoBreakMachineBlockEntity;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class AutoBreakMachineBlockEntityRenderer implements BlockEntityRenderer<AutoBreakMachineBlockEntity> {


    public AutoBreakMachineBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) { }

    @Override
    public void render(AutoBreakMachineBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay)
    {
        System.out.println("AutoBreakMachineBlockEntityRenderer render()");

//        int worldLight = WorldRenderer.getLightmapCoordinates(
//                entity.getWorld(),
//                entity.getPos()
//        );

        int worldLight = WorldRenderer.getLightmapCoordinates(entity.getWorld(), entity.getPos().up());

        matrices.push();

        // 渲染底座（不动）
        MinecraftClient.getInstance()
                .getBlockRenderManager()
                .renderBlockAsEntity(
                        Test0ModBlocks.AUTO_BREAK_MACHINE_BLOCK_BASE.getDefaultState(),
                        matrices,
                        vertexConsumers,
                        worldLight,
                        overlay
                );

        // 渲染水晶（单独动画）
        matrices.push();

        // 移到中心点（非常关键）
        matrices.translate(0.5, 0.5, 0.5);

        float angle = (entity.timer + tickDelta) * 39f;
        matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(angle)
        );

        matrices.translate(-0.5, -0.5, -0.5);

        MinecraftClient.getInstance()
                .getBlockRenderManager()
                .renderBlockAsEntity(
                        Test0ModBlocks.AUTO_BREAK_MACHINE_BLOCK_ZUAN_TOU.getDefaultState(),
                        matrices,
                        vertexConsumers,
                        worldLight,
                        overlay
                );

        matrices.pop();
        matrices.pop();
    }

}

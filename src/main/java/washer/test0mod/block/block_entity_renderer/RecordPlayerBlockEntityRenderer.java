package washer.test0mod.block.block_entity_renderer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.RotationAxis;
import washer.test0mod.block.custom_block_entitys.RecordPlayerBlockEntity;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class RecordPlayerBlockEntityRenderer implements BlockEntityRenderer<RecordPlayerBlockEntity> {
    // 唱片机物品堆
    private static ItemStack stack = new ItemStack(Items.JUKEBOX, 1);

    public RecordPlayerBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

    @Override
    public void render(RecordPlayerBlockEntity blockEntity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay)
    {
        matrices.push();
        // 计算当前y值的偏移
        double offset = Math.sin((blockEntity.getWorld().getTime() + tickDelta) / 8.0) / 4.0;
        // 移动物品
        matrices.translate(0.5, 1.25 + offset, 0.5);

        // 旋转物品
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((blockEntity.getWorld().getTime() + tickDelta) * 4));

        int lightAbove = WorldRenderer.getLightmapCoordinates(blockEntity.getWorld(), blockEntity.getPos().up());
        MinecraftClient.getInstance().getItemRenderer().renderItem(stack, ModelTransformationMode.GROUND,
                lightAbove, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, blockEntity.getWorld(), 0);

        // GL 调用之后的必要调用
        matrices.pop();
    }
}

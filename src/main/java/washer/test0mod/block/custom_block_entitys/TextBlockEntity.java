package washer.test0mod.block.custom_block_entitys;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.client.render.block.entity.ShulkerBoxBlockEntityRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import washer.test0mod.block.Test0ModBlockEntityTypes;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class TextBlockEntity extends BlockEntity {

    private int timer;

    public TextBlockEntity(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.TEXT_BLOCK_ENTITY_TYPE, pos, state);
        timer = 0;
    }

    public static void tick(World world, BlockPos pos, BlockState state, TextBlockEntity blockEntity) {

        if (world.isClient) return;

        blockEntity.timer++;
        if (blockEntity.timer >= 20) {
            for (PlayerEntity player : world.getPlayers()) {
                player.sendMessage(Text.literal("TextBlock every second: Hello world!"), false);
            }

            blockEntity.timer = 0;
        }

    }
}

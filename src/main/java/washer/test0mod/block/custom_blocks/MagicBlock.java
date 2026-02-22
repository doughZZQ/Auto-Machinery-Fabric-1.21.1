package washer.test0mod.block.custom_blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Map;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class MagicBlock extends Block {

    private static final Map<Item, Item> MAGIC_BLOCK_MAP = Map.of(
            Items.COAL, Items.DIAMOND
    );

    public MagicBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if (entity instanceof ItemEntity itemEntity) {
            if (MAGIC_BLOCK_MAP.containsKey(itemEntity.getStack().getItem())) {
                if (!world.isClient) {
                    itemEntity.setStack(new ItemStack(MAGIC_BLOCK_MAP.get(itemEntity.getStack().getItem()),
                            itemEntity.getStack().getCount()));

                    world.playSound(null, pos, SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.VOICE);
                }
            }
        }

        super.onSteppedOn(world, pos, state, entity);
    }

}

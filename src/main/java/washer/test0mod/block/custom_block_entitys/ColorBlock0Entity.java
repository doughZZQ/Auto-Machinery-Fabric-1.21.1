package washer.test0mod.block.custom_block_entitys;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ColorBlock0Entity extends BlockEntity {

    public int color = 0x3495eb;
    public int lastColor = 0;

    public ColorBlock0Entity(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.COLOR_BLOCK_0_ENTITY_TYPE, pos, state);
    }

    // 以下两个方块指定了颜色数据的序列化。
    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);

        // 对于 1.21.5 之前的版本，请直接使用 nbt.getInt("color");
        color = nbt.getInt("color");
        lastColor = nbt.getInt("last_color");

        // 当数据通过“/data”命令修改，或者放置了有“block_entity_data”组件的物品时，需要同步更新。
        if (world != null) {
            world.updateListeners(pos, getCachedState(), getCachedState(), 0);
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        nbt.putInt("color", color);
        nbt.putInt("last_color", lastColor);
    }

    @Nullable
    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        return createNbt(registryLookup);
    }

    @Override
    public @Nullable Object getRenderData() {
        // 这是来自 `RenderDataBlockEntity` 类的方法。
        return color;
    }
}

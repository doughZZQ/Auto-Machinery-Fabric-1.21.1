package washer.test0mod.block.custom_block_entitys;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.data_component.Test0ModDataComponentTypes;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class DataBlockEntity0 extends BlockEntity {

    public int number = 0;

    public DataBlockEntity0(BlockPos pos, BlockState state) {
        super(Test0ModBlockEntityTypes.DATA_BLOCK_0_ENTITY_TYPE, pos, state);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        nbt.putInt("number", number);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        number = nbt.getInt("number");
    }

    @Override
    protected void readComponents(ComponentsAccess components) {
        super.readComponents(components);
        this.number = components.getOrDefault(Test0ModDataComponentTypes.NUMBER, 0);
    }

    @Override
    protected void addComponents(ComponentMap.Builder componentMapBuilder) {
        super.addComponents(componentMapBuilder);
        componentMapBuilder.add(Test0ModDataComponentTypes.NUMBER, number);
    }

    @Override
    public @Nullable Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        return createNbt(registryLookup);
    }
}

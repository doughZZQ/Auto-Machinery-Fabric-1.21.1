package washer.test0mod.network.payloads;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public record AutoBreakMachineRangePayload() implements CustomPayload {
    public static final Id<AutoBreakMachineRangePayload> ID =
            new Id<>(Identifier.of("test0mod", "auto_break_machine_range"));

    public static final PacketCodec<PacketByteBuf, AutoBreakMachineRangePayload> CODEC =
            PacketCodec.unit(new AutoBreakMachineRangePayload());

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}

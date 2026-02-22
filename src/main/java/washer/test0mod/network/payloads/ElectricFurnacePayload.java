package washer.test0mod.network.payloads;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public record ElectricFurnacePayload(int energy) implements CustomPayload {

    public static final Id<ElectricFurnacePayload> ID = new Id<>(Identifier.of("test0mod", "electric_furnace"));

    public static final PacketCodec<PacketByteBuf, ElectricFurnacePayload> CODEC =
            PacketCodec.of(
                    (payload, buf) -> buf.writeInt(payload.energy),
                    buf -> new ElectricFurnacePayload(buf.readInt())
            );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}

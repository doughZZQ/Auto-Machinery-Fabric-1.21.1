package washer.test0mod.data_component;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import washer.test0mod.Test0Mod;

import java.util.function.UnaryOperator;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModDataComponentTypes {

    public static final ComponentType<Integer> NUMBER = register("number", builder ->
            builder.codec(Codec.INT).packetCodec(PacketCodecs.INTEGER));

    public static <T> ComponentType<T> register(String path, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE,
                Identifier.of(Test0Mod.MOD_ID, path),
                builderOperator.apply(ComponentType.builder()).build());
    }

    public static void initialize() {

    }

}

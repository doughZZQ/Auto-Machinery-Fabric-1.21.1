package washer.test0mod.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import washer.test0mod.network.payloads.AutoBreakMachineRangePayload;
import washer.test0mod.network.payloads.ElectricFurnacePayload;
import washer.test0mod.screen.block.AutoBreakMachineScreenHandler;
import washer.test0mod.screen.block.ElectricFurnaceScreenHandler;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModNetworking {

    public static void initialize() {

        // 👇 注册 客户端 → 服务端 的 Payload 类型
        PayloadTypeRegistry.playC2S().register(
                AutoBreakMachineRangePayload.ID,
                AutoBreakMachineRangePayload.CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(
                AutoBreakMachineRangePayload.ID,
                (payload, context) -> {
                    context.server().execute(() -> {
                        var player = context.player();

                        if (player.currentScreenHandler instanceof AutoBreakMachineScreenHandler sh) {
                            sh.cycleRange();
                        }
                    });
                }
        );


        PayloadTypeRegistry.playC2S().register(
                ElectricFurnacePayload.ID,
                ElectricFurnacePayload.CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(
                ElectricFurnacePayload.ID,
                (payload, context) -> {
                    context.server().execute(() -> {
                        var player = context.player();

                        if (player.currentScreenHandler instanceof ElectricFurnaceScreenHandler sh) {
                            sh.addEnergy(payload.energy());
                        }
                    });
                }
        );
    }
}

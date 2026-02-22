package washer.test0mod.screen.block;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import washer.test0mod.network.Test0ModNetworkingConstants;
import washer.test0mod.network.payloads.AutoBreakMachineRangePayload;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class AutoBreakMachineScreen extends HandledScreen<AutoBreakMachineScreenHandler> {
    // GUI 纹理的路径，本例中使用发射器中的纹理
    private static final Identifier TEXTURE = Identifier.of("test0mod", "textures/gui/auto_block/auto_break_machine_gui.png");

    private ButtonWidget rangeButton;

    public AutoBreakMachineScreen(AutoBreakMachineScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        backgroundWidth = 176;
        backgroundHeight = 166;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexProgram);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;
        context.drawTexture(TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    protected void init() {
        super.init();
        // 将标题居中
        titleX = 10;

        rangeButton = ButtonWidget.builder(
                Text.literal("Range"),
                button -> changeRange()
        ).dimensions(
                x + backgroundWidth - 60,
                y + 6,
                64,
                16
        ).build();

        addDrawableChild(rangeButton);
    }

    @Override
    public void handledScreenTick() {
        super.handledScreenTick();
        rangeButton.setMessage(
                Text.literal("Range: " + handler.getRange() + "×" + handler.getRange())
        );
    }

    private void changeRange() {
        //PacketByteBuf buf = PacketByteBufs.create();
        ClientPlayNetworking.send(new AutoBreakMachineRangePayload());
    }

}

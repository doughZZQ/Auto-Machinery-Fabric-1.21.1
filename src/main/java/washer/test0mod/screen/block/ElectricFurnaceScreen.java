package washer.test0mod.screen.block;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import washer.test0mod.network.payloads.ElectricFurnacePayload;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ElectricFurnaceScreen extends HandledScreen<ElectricFurnaceScreenHandler> {

    private final Identifier BACKGROUND = Identifier.of("test0mod", "textures/gui/auto_block/electric_furnace_gui.png");
    private final Identifier BURN_PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/burn_progress");
    private final Identifier FIRE_TEXTURE = Identifier.of("test0mod", "textures/gui/auto_block/electric_furnace_fire.png");
    private final Identifier ENERGY_QUANTITY_TEXTURE = Identifier.of("test0mod", "textures/gui/auto_block/energy_quantity.png");

    private ButtonWidget addEnergyButton;
    //private TextWidget energyProgressText;

    public ElectricFurnaceScreen(ElectricFurnaceScreenHandler handler, PlayerInventory inventory, Text title)
    {
        super(handler, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        this.titleX = (this.backgroundWidth - this.textRenderer.getWidth(this.title)) / 2;

        addEnergyButton = ButtonWidget.builder(
                        Text.literal("+360e"),
                        button -> addEnergy(360)
                )
                .dimensions(x + 10, y + 2, 36, 16) // 稍微下移并调整宽度
                .build();

//        energyProgressText = new TextWidget(x + 40, y + 80, 24, 12,
//                Text.literal("Energy:"), textRenderer);

        addDrawableChild(addEnergyButton);
    }

    private void addEnergy(int amount) {
        ClientPlayNetworking.send(new ElectricFurnacePayload(amount));
    }

    @Override
    public void handledScreenTick() {
        super.handledScreenTick();
        //energyProgressText.setMessage(Text.literal("Energy:\n" + handler.getEnergy() + "\n/\n" + handler.getTotalEnergy()));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        context.drawTexture(this.BACKGROUND, x, y, 0, 0, this.backgroundWidth, this.backgroundHeight);

        if (this.handler.isBurning()) {
            int maxEnergyHeight = 32; // 满状态的高度
            int energyHeight = MathHelper.ceil(this.handler.getEnergyProgress() * (float)maxEnergyHeight);
            if (energyHeight > 0) {
                // 计算顶部缺失的高度
                int topOffset = maxEnergyHeight - energyHeight;
                context.drawTexture(this.ENERGY_QUANTITY_TEXTURE, x + 16, y + 23 + topOffset, 0, topOffset, 8, energyHeight, 8, 32);
            }
            context.drawTexture(this.FIRE_TEXTURE, x + 81, y + 52, 0, 0, 17, 17, 17, 17);
        }

        int l = MathHelper.ceil(this.handler.getCookProgress() * 24.0F);
        context.drawGuiTexture(this.BURN_PROGRESS_TEXTURE, 24, 16, 0, 0, x + 79, y + 29, l, 16);

        int offsetX = (width - backgroundWidth) / 2;
        int offsetY = (height - backgroundHeight) / 2;
        context.drawText(this.textRenderer, "E: " + handler.getEnergy() + "/" + handler.getTotalEnergy(), offsetX + 5, offsetY + 60, 0x323232, false);
    }
}

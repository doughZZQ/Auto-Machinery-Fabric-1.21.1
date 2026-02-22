package washer.test0mod.screen;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import washer.test0mod.screen.block.AutoBreakMachineScreenHandler;
import washer.test0mod.screen.block.BoxBlockScreenHandler;
import washer.test0mod.screen.block.CoalGeneratorScreenHandler;
import washer.test0mod.screen.block.ElectricFurnaceScreenHandler;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModScreenHandler {

    public static final ScreenHandlerType<BoxBlockScreenHandler> BOX_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of("test0mod", "box_block"),
                    new ScreenHandlerType<>(BoxBlockScreenHandler::new, FeatureSet.empty()));

    public static final ScreenHandlerType<AutoBreakMachineScreenHandler> AUTO_BREAK_MACHINE_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of("test0mod", "auto_break_machine"),
                    new ScreenHandlerType<>(AutoBreakMachineScreenHandler::new, FeatureSet.empty()));

    public static final ScreenHandlerType<ElectricFurnaceScreenHandler> ELECTRIC_FURNACE_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of("test0mod", "electric_furnace"),
                    new ScreenHandlerType<>(ElectricFurnaceScreenHandler::new, FeatureSet.empty()));

    public static final ScreenHandlerType<CoalGeneratorScreenHandler> COAL_GENERATOR_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of("test0mod", "coal_generator"),
                    new ScreenHandlerType<>(CoalGeneratorScreenHandler::new, FeatureSet.empty()));

    public static void initialize() {

    }
}

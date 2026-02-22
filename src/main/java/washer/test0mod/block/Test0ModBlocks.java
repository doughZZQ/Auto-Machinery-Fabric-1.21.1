package washer.test0mod.block;

import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import washer.test0mod.Test0Mod;
import washer.test0mod.block.custom_blocks.*;
import washer.test0mod.item.Test0ModItems;

import java.util.function.ToIntFunction;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class Test0ModBlocks {

    public static final Block CONDENSED_DIRT = registryBlock("condensed_dirt",
            new Block(Block.Settings.create()
                    .strength(1.0f, 4.0f)
                    .sounds(BlockSoundGroup.ROOTED_DIRT)));

    public static final OpalBlock OPAL_BLOCK = registryBlock("opal_block",
            new OpalBlock(Block.Settings.create()
                    .requiresTool()
                    .strength(3.0f, 12.0f)));

    public static final BatteryBlock BATTERY_BLOCK = registryBlock("battery_block",
            new BatteryBlock(Block.Settings.create()
                    .requiresTool()
                    .strength(4.0f, 14.0f)));

    public static final VerticalSlabBlock POLISHED_ANDESITE_VERTICAL_SLAB = registryBlock("polished_andesite_vertical_slab",
            new VerticalSlabBlock(Block.Settings.create()
                    .requiresTool()
                    .strength(1.5f, 6.0f)));

    public static final TextBlock TEXT_BLOCK = registryBlock("text_block",
            new TextBlock(Block.Settings.create()));

    public static final DataBlock0 DATA_BLOCK_0 = registryBlock("data_block_0",
            new DataBlock0(Block.Settings.create()
                    .strength(3.0f, 12.0f)));

    public static final PackageBlock PACKAGE_BLOCK = registryBlock("package_block",
            new PackageBlock(Block.Settings.create()
                    .strength(1.0f, 8.0f)));

    public static final ColorBlock0 COLOR_BLOCK_0 = registryBlock("color_block_0",
            new ColorBlock0(AbstractBlock.Settings.create()));

    public static final Block FOUR_SIDED_FURNACE = registryBlock("four_sided_furnace",
            new Block(AbstractBlock.Settings.copy(Blocks.FURNACE).luminance(l -> 15)));

    public static final RecordPlayerBlock RECORD_PLAYER_BLOCK = registryBlock("record_player_block",
            new RecordPlayerBlock(AbstractBlock.Settings.copy(Blocks.STONE)));

    public static final BoxBlock BOX_BLOCK = registryBlock("box_block",
            new BoxBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK)));

    public static final Block PINK_GARNET_BLOCK = registryBlock("pink_garnet_block",
            new Block(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK)));

    public static final MagicBlock MAGIC_BLOCK = registryBlock("magic_block",
            new MagicBlock(AbstractBlock.Settings.copy(Blocks.DIAMOND_BLOCK)));

    public static final Block PINK_GARNET_SLAB = registryBlock("pink_garnet_slab",
            new SlabBlock(AbstractBlock.Settings.create().strength(2f).requiresTool()));

    public static final Block PINK_GARNET_STAIRS = registryBlock("pink_garnet_stairs",
            new StairsBlock(PINK_GARNET_BLOCK.getDefaultState(), AbstractBlock.Settings.create()
                    .strength(2f).requiresTool()));

    public static final Block PINK_GARNET_FENCE = registryBlock("pink_garnet_fence",
            new FenceBlock(AbstractBlock.Settings.create().strength(2f).requiresTool()));

    public static final Block PINK_GARNET_FENCE_GATE = registryBlock("pink_garnet_fence_gate",
            new FenceGateBlock(WoodType.OAK, AbstractBlock.Settings.create().strength(2f).requiresTool()));

    public static final Block PINK_GARNET_WALL = registryBlock("pink_garnet_wall",
            new WallBlock(AbstractBlock.Settings.create().strength(2f).requiresTool()));

    public static final Block PINK_GARNET_DOOR = registryBlock("pink_garnet_door",
            new DoorBlock(BlockSetType.OAK, AbstractBlock.Settings.create().strength(2f).requiresTool().nonOpaque()));

    public static final Block PINK_GARNET_TRAPDOOR = registryBlock("pink_garnet_trapdoor",
            new TrapdoorBlock(BlockSetType.IRON, AbstractBlock.Settings.create().strength(2f).requiresTool().nonOpaque()));

    //=============================================
    public static final Block RAW_IRON_TEA_SEED = registryBlockOnly("raw_iron_tea_seed",
            new TeaSeedBlock(Test0ModBlockKeys.IRON_ORE,
                    Test0ModBlockKeys.RAW_IRON_TEA_SEEDS,
                    AbstractBlock.Settings.create()
                    .noCollision()
                    .ticksRandomly()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.STEM)
                    .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    //=============================================
    public static final AutoBreakMachineBlock AUTO_BREAK_MACHINE_BLOCK = registryBlock("auto_break_machine",
            new AutoBreakMachineBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.IRON_GRAY)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresTool()
                    .strength(4.0F)
                    .sounds(BlockSoundGroup.METAL)));

    public static final Block AUTO_BREAK_MACHINE_BLOCK_BASE = registryBlockOnly("auto_break_machine_base",
            new Block(AbstractBlock.Settings.create().strength(-1.0f).dropsNothing()));

    public static final Block AUTO_BREAK_MACHINE_BLOCK_ZUAN_TOU = registryBlockOnly("auto_break_machine_zuan_tou",
            new Block(AbstractBlock.Settings.create().strength(-1.0f).dropsNothing()));

    public static final ItemPipeBlock ITEM_PIPE_BLOCK = registryBlock("item_pipe_block",
            new ItemPipeBlock(AbstractBlock.Settings.create().strength(0.5f)));

    public static final ElectricFurnaceBlock ELECTRIC_FURNACE_BLOCK = registryBlock("electric_furnace_block",
            new ElectricFurnaceBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.IRON_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool()
                    .strength(4.0F)
                    .luminance(createLightLevelFromLitBlockState(14))
            ));

    public static final CoalGeneratorBlock COAL_GENERATOR_BLOCK = registryBlock("coal_generator_block",
            new CoalGeneratorBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.IRON_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresTool()
                    .strength(4.0F)
            ));
    //=============================================


    private static <T extends Block> T registryBlock(String path, T block) {
        Registry.register(Registries.BLOCK, Identifier.of(Test0Mod.MOD_ID, path), block);
        Registry.register(Registries.ITEM, Identifier.of(Test0Mod.MOD_ID, path),
                new BlockItem(block, new Item.Settings()));
        return block;
    }

    private static <T extends Block> T registryBlockOnly(String path, T block) {
        Registry.register(Registries.BLOCK, Identifier.of(Test0Mod.MOD_ID, path), block);
        return block;
    }

    public static ToIntFunction<BlockState> createLightLevelFromLitBlockState(int litLevel) {
        return state -> state.get(Properties.LIT) ? litLevel : 0;
    }

    public static void initialize() {

    }

}

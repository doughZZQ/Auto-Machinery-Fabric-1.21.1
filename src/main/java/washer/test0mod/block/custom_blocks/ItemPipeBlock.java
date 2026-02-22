package washer.test0mod.block.custom_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;
import washer.test0mod.block.Test0ModBlockEntityTypes;
import washer.test0mod.block.custom_block_entitys.ItemPipeBlockEntity;
import washer.test0mod.block.enums_.PipePortMode;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ItemPipeBlock extends BlockWithEntity {

    public static final BooleanProperty NORTH = Properties.NORTH;
    public static final BooleanProperty SOUTH = Properties.SOUTH;
    public static final BooleanProperty EAST = Properties.EAST;
    public static final BooleanProperty WEST = Properties.WEST;
    public static final BooleanProperty UP = Properties.UP;
    public static final BooleanProperty DOWN = Properties.DOWN;

    public static final EnumProperty<PipePortMode> PIPE_PORT = EnumProperty.of("pipe_port", PipePortMode.class);

    public ItemPipeBlock(Settings settings) {
        super(settings
                .nonOpaque()
                .solidBlock((state, world, pos) -> false));

        this.setDefaultState(this.stateManager.getDefaultState()
                .with(NORTH, false)
                .with(SOUTH, false)
                .with(EAST, false)
                .with(WEST, false)
                .with(UP, false)
                .with(DOWN, false)
                .with(PIPE_PORT, PipePortMode.BOTH)
        );
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(ItemPipeBlock::new);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(NORTH, SOUTH, EAST, WEST, UP, DOWN, PIPE_PORT);
    }

    //“是否允许连接”
    private boolean canConnectTo(WorldView world, BlockPos pos, Direction dir) {
        BlockPos neighborPos = pos.offset(dir);
        BlockState neighborBlockState = world.getBlockState(neighborPos);
        Block neighborBlock = neighborBlockState.getBlock();

        // 1. 同类管道
        if (neighborBlock instanceof ItemPipeBlock) {
            return true;
        }

        // 2. 容器（BlockEntity + Inventory）
        if (world.getBlockEntity(neighborPos) instanceof Inventory) {
            return true;
        }

        return false;
    }

//    //“这个方向是否开放”
//    private boolean isPortEnabled(BlockState state, Direction dir) {
//        PipePortMode mode = state.get(getPropertyFor(dir));
//        return mode != PipePortMode.DISABLED;
//    }
//
//    //最终连接条件（关键）
//    private boolean shouldRenderConnection(WorldView world, BlockPos pos, BlockState state, Direction dir) {
//        if (!isPortEnabled(state, dir)) return false;
//        return canConnectTo(world, pos, dir);
//    }

    public static BooleanProperty getPropertyFor(Direction dir) {
        return switch (dir) {
            case NORTH -> NORTH;
            case SOUTH -> SOUTH;
            case EAST -> EAST;
            case WEST -> WEST;
            case UP -> UP;
            case DOWN -> DOWN;
        };
    }

    @Override
    public @Nullable BlockState getPlacementState(ItemPlacementContext ctx) {
        WorldView world = ctx.getWorld();
        BlockPos pos = ctx.getBlockPos();

        return this.getDefaultState()
                .with(NORTH, canConnectTo(world, pos, Direction.NORTH))
                .with(SOUTH, canConnectTo(world, pos, Direction.SOUTH))
                .with(EAST, canConnectTo(world, pos, Direction.EAST))
                .with(WEST, canConnectTo(world, pos, Direction.WEST))
                .with(UP, canConnectTo(world, pos, Direction.UP))
                .with(DOWN, canConnectTo(world, pos, Direction.DOWN));

//        BlockState state = this.getDefaultState();
//
//        for (Direction dir : Direction.values()) {
//            if (!canConnectTo(world, pos, dir)) {
//                state = state.with(getPropertyFor(dir), PipePortMode.DISABLED);
//            }
//        }
//        return state;
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
                                                   WorldAccess world, BlockPos pos, BlockPos neighborPos) {
//        if (!canConnectTo(world, pos, direction)) {
//            return state.with(getPropertyFor(direction), PipePortMode.DISABLED);
//        }
//
//        return state;
        boolean connected = canConnectTo(world, pos, direction);

        return state.with(getPropertyFor(direction), connected);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {

        // 不是下蹲 → 什么都不做
        if (!player.isSneaking()) {
            return ActionResult.PASS;
        }

        if (world.isClient) return ActionResult.SUCCESS;

//        Direction side = hit.getSide();
//        EnumProperty<PipePortMode> prop = getPropertyFor(side);

        PipePortMode next = nextMode(state.get(PIPE_PORT));
//        world.setBlockState(pos, state.with(NORTH, next), Block.NOTIFY_ALL);
//        world.setBlockState(pos, state.with(SOUTH, next), Block.NOTIFY_ALL);
//        world.setBlockState(pos, state.with(WEST, next), Block.NOTIFY_ALL);
//        world.setBlockState(pos, state.with(EAST, next), Block.NOTIFY_ALL);
//        world.setBlockState(pos, state.with(UP, next), Block.NOTIFY_ALL);
//        world.setBlockState(pos, state.with(DOWN, next), Block.NOTIFY_ALL);
        world.setBlockState(pos, state.with(PIPE_PORT, next), Block.NOTIFY_ALL);

        player.sendMessage(Text.literal("该管道的状态现在为：" + sendMessageByPipePortMode(next)), false);

        return ActionResult.CONSUME;
    }

    private static PipePortMode nextMode(PipePortMode current) {
        return switch (current) {
            case DISABLED -> PipePortMode.INPUT;
            case INPUT -> PipePortMode.OUTPUT;
            case OUTPUT -> PipePortMode.BOTH;
            case BOTH -> PipePortMode.DISABLED;
        };
    }

    private static String sendMessageByPipePortMode(PipePortMode mode) {
        return switch (mode) {
            case DISABLED -> "关闭";
            case INPUT -> "抽取";
            case OUTPUT -> "推送";
            case BOTH -> "双端";
        };
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new ItemPipeBlockEntity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }

    // 这个方法能让方块破坏时物品全部掉落
//    @Override
//    protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
//
//        if (state.getBlock() != newState.getBlock()) {
//            BlockEntity be = world.getBlockEntity(pos);
//
//            if (be instanceof ItemPipeBlockEntity pipe) {
//                pipe.dropContents();
//            }
//        }
//
//        super.onStateReplaced(state, world, pos, newState, moved);
//    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return world.isClient ? null :
                validateTicker(type, Test0ModBlockEntityTypes.ITEM_PIPE_BLOCK_ENTITY_TYPE, ItemPipeBlockEntity::tick);
    }
}

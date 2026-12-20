package com.moigferdsrte.kaleidoscopesift.block.feast;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModEffects;
import com.moigferdsrte.kaleidoscopesift.SiftProgress;
import com.moigferdsrte.kaleidoscopesift.effect.TideSense;
import com.moigferdsrte.kaleidoscopesift.init.KSEffect;
import com.moigferdsrte.kaleidoscopesift.init.KSItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;

public class EightNoteFeastBlock extends HorizontalDirectionalBlock {
    private static final int SERVINGS = 8;
    private static final IntegerProperty BITES = IntegerProperty.create("bites", 0, SERVINGS);
    private static final VoxelShape NORTH_SOUTH = box(1, 0, 2, 15, 4, 14);
    private static final VoxelShape EAST_WEST = box(2, 0, 1, 14, 4, 15);

    public EightNoteFeastBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(BITES, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, BITES);
    }

    @Override
    public @NonNull BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite())
                .setValue(BITES, context.getItemInHand().is(KSItem.WILLOW_CADDY) ? SERVINGS : 0);
    }

    @Override
    protected @NonNull ItemStack getCloneItemStack(@NonNull LevelReader level, @NonNull BlockPos pos,
                                                   @NonNull BlockState state, boolean includeData) {
        return state.getValue(BITES) == SERVINGS
                ? new ItemStack(KSItem.WILLOW_CADDY)
                : super.getCloneItemStack(level, pos, state, includeData);
    }

    @Override
    protected @NonNull VoxelShape getShape(BlockState state, @NonNull BlockGetter level, @NonNull BlockPos pos, @NonNull CollisionContext context) {
        return state.getValue(FACING).getAxis() == Direction.Axis.Z ? NORTH_SOUTH : EAST_WEST;
    }

    @Override
    protected boolean canSurvive(@NonNull BlockState state, @NonNull LevelReader level, BlockPos pos) {
        return canSupportCenter(level, pos.below(), Direction.UP);
    }

    @Override
    protected @NonNull BlockState updateShape(@NonNull BlockState state, @NonNull LevelReader level, @NonNull ScheduledTickAccess ticks, @NonNull BlockPos pos,
                                              @NonNull Direction direction, @NonNull BlockPos neighborPos, @NonNull BlockState neighbor, @NonNull RandomSource random) {
        if (direction == Direction.DOWN && !canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
    }

    @Override
    protected void attack(BlockState state, @NonNull Level level, @NonNull BlockPos pos, @NonNull Player player) {
        int bites = state.getValue(BITES);
        if (bites > 0 && bites < SERVINGS && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.sendOverlayMessage(Component.translatable("message.kaleidoscope_sift.feast.loss", SERVINGS - bites));
        }
    }

    @Override
    protected @NonNull InteractionResult useWithoutItem(@NonNull BlockState state, @NonNull Level level, @NonNull BlockPos pos, Player player, @NonNull BlockHitResult hit) {
        if (!player.getMainHandItem().isEmpty()) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel server && player instanceof ServerPlayer diner && server.getBlockState(pos) == state) {
            int bites = state.getValue(BITES);
            if (diner.isShiftKeyDown()) {
                inspect(diner, bites);
            } else if (bites == SERVINGS) {
                if (server.removeBlock(pos, false)) {
                    diner.getInventory().placeItemBackInInventory(new ItemStack(KSItem.WILLOW_CADDY), Prediction.SERVER_ONLY);
                }
            } else if (!diner.getFoodData().needsFood()) {
                diner.sendOverlayMessage(Component.translatable("message.kaleidoscope_sift.feast.full"));
            } else if (server.setBlockAndUpdate(pos, state.setValue(BITES, bites + 1))) {
                serve(server, pos, state.getValue(FACING), diner, bites);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static void inspect(ServerPlayer diner, int bites) {
        Component next = Component.translatable(switch (bites) {
            case 0, 1 -> KSItem.STEAMED_CHARD_ROLL.getDescriptionId();
            case 2, 3, 4 -> KSItem.SWEET_AND_SOUR_SLABBER.getDescriptionId();
            case 5, 6, 7 -> KSItem.SNOWCAP_NUZZLE_POT.getDescriptionId();
            default -> "message.kaleidoscope_sift.feast.collect";
        });
        diner.sendOverlayMessage(Component.translatable("message.kaleidoscope_sift.feast.inspect",
                SERVINGS - bites, next, TideSense.describe(diner)));
    }

    private static void serve(ServerLevel level, BlockPos pos, Direction front, ServerPlayer diner, int bite) {
        int course = bite < 2 ? 0 : bite < 5 ? 1 : 2;
        boolean homecoming = diner.hasEffect(KSEffect.TIDE_SENSE) && diner.hasEffect(KSEffect.HEARTH_ECHO);
        diner.getFoodData().eat(3, course == 0 ? 0.55F : 0.60F);
        diner.addEffect(switch (course) {
            case 0 -> new MobEffectInstance(KSEffect.TIDE_SENSE, 45 * 20);
            case 1 -> new MobEffectInstance(ModEffects.VIGOR, 45 * 20);
            default -> new MobEffectInstance(ModEffects.WARMTH, 60 * 20);
        });
        level.gameEvent(diner, GameEvent.EAT, pos);
        FeastMusic.play(level, pos, front, course, bite);
        if (homecoming) {
            FeastMusic.playGlass(diner, pos, bite);
            diner.sendOverlayMessage(Component.translatable("message.kaleidoscope_sift.feast.homecoming", bite + 1));
            SiftProgress.grant(diner, "homecoming");
        }
        if (bite + 1 == SERVINGS) {
            SiftProgress.grant(diner, "last_note");
        }
    }
}

package com.barlinc.unusual_prehistory.blocks.egg;

import com.barlinc.unusual_prehistory.blocks.entity.ExtraDataBlockEntity;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.registry.UP2BlockEntities;
import com.barlinc.unusual_prehistory.registry.UP2Particles;
import com.barlinc.unusual_prehistory.utils.UP2ParticleUtils;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class RaftEggBlock extends EggBlock {

    private static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 1.5D, 16.0D);

    private final Supplier<net.minecraft.world.entity.EntityType<?>> hatchedEntity;
    private final int hatchAmount;

    public RaftEggBlock(Properties properties, Supplier<net.minecraft.world.entity.EntityType<?>> hatchedEntity, int hatchAmount) {
        super(properties, hatchedEntity, 16, 2, false);
        this.hatchedEntity = hatchedEntity;
        this.hatchAmount = hatchAmount;
    }

    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter blockGetter, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return SHAPE;
    }

    @Override
    public boolean canSurvive(@NotNull BlockState state, @NotNull LevelReader level, @NotNull BlockPos pos) {
        return mayPlaceOn(level, pos.below());
    }

    @Override
    public @NotNull BlockState updateShape(@NotNull BlockState state, @NotNull Direction direction, @NotNull BlockState neighborState, @NotNull LevelAccessor level, @NotNull BlockPos pos, @NotNull BlockPos neighborPos) {
        return !this.canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public void onPlace(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide) {
            boolean boosted = isBubbleColumnBelow(level, pos);
            if (boosted) {
                UP2ParticleUtils.queueParticlesOnBlockFaces(level, pos, net.minecraft.core.particles.ParticleTypes.HAPPY_VILLAGER, UniformInt.of(3, 6));
            }
            if (!this.canHatch(level, pos)) {
                UP2ParticleUtils.queueParticlesOnBlockFaces(level, pos, UP2Particles.SNOWFLAKE.get(), UniformInt.of(3, 6));
            }
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof ExtraDataBlockEntity eggData && eggData.getHatchTime() <= 0) {
                int hatchTime = boosted ? 12000 : 24000;
                eggData.setHatchTime(hatchTime);
                eggData.setTotalHatchTime(hatchTime);
            }
        }
        level.gameEvent(net.minecraft.world.level.gameevent.GameEvent.BLOCK_PLACE, pos, net.minecraft.world.level.gameevent.GameEvent.Context.of(state));
    }

    @Override
    protected int getMobsBornFrom(BlockState state) {
        return this.hatchAmount;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ExtraDataBlockEntity blockEntity) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        if (!(state.getBlock() instanceof RaftEggBlock eggBlock) || !eggBlock.canHatch(level, pos)) {
            return;
        }
        int time = blockEntity.getHatchTime();
        if (time <= 0) {
            return;
        }
        time--;
        blockEntity.setHatchTime(time);
        if (time <= 0) {
            eggBlock.spawnEntity(serverLevel, pos, state, level.getRandom());
        }
    }

    @Override
    public void spawnEntity(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (!(blockEntity instanceof ExtraDataBlockEntity eggData)) {
            return;
        }
        java.util.UUID placer = eggData.getOwner();
        level.playSound(null, pos, SoundEvents.FROGSPAWN_HATCH, SoundSource.BLOCKS, 0.7F, 0.9F + random.nextFloat() * 0.2F);
        level.destroyBlock(pos, false);
        int count = this.getMobsBornFrom(state);
        if (random.nextInt(5) == 0) {
            count++;
        }
        for (int i = 0; i < count; i++) {
            Entity entity = this.hatchedEntity.get().create(level);
            if (entity instanceof Mob mob) {
                if (entity instanceof Animal animal) {
                    animal.setBaby(true);
                }
                if (entity instanceof PrehistoricMob prehistoricMob) {
                    prehistoricMob.setFromEgg(true);
                }
                if (placer != null) {
                    Player player = level.getPlayerByUUID(placer);
                    if (player instanceof ServerPlayer serverPlayer) {
                        CriteriaTriggers.SUMMONED_ENTITY.trigger(serverPlayer, entity);
                    }
                }
                entity.moveTo(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, Mth.wrapDegrees(random.nextFloat() * 360.0F), 0.0F);
                level.addFreshEntity(entity);
                ForgeEventFactory.onFinalizeSpawn(mob, level, level.getCurrentDifficultyAt(pos), MobSpawnType.NATURAL, null, null);
            }
        }
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        return level.isClientSide ? null : createTickerHelper(type, UP2BlockEntities.EXTRA_DATA_BLOCK_ENTITY.get(), RaftEggBlock::serverTick);
    }

    private static boolean isBubbleColumnBelow(BlockGetter level, BlockPos pos) {
        return level.getBlockState(pos.below()).getBlock() instanceof BubbleColumnBlock;
    }

    private static boolean mayPlaceOn(BlockGetter level, BlockPos pos) {
        FluidState fluidState = level.getFluidState(pos);
        FluidState aboveFluidState = level.getFluidState(pos.above());
        return fluidState.getType() == Fluids.WATER && aboveFluidState.getType() == Fluids.EMPTY;
    }
}
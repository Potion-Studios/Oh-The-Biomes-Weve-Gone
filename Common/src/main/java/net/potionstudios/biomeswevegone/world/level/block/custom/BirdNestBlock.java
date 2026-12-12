package net.potionstudios.biomeswevegone.world.level.block.custom;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.potionstudios.biomeswevegone.client.particle.BWGParticles;
import net.potionstudios.biomeswevegone.config.configs.BWGMiscConfig;
import net.potionstudios.biomeswevegone.sounds.BWGSounds;
import net.potionstudios.biomeswevegone.tags.BWGItemTags;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class BirdNestBlock extends Block {

	public static final BooleanProperty SHEARED = BooleanProperty.create("sheared");

	public BirdNestBlock(Properties properties) {
		super(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.DESTROY).noCollission().noOcclusion().sound(SoundType.CHERRY_WOOD).mapColor(MapColor.COLOR_BROWN));
		this.registerDefaultState(this.stateDefinition.any().setValue(SHEARED, false));
	}

	@Override
	public @NotNull VoxelShape getCollisionShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
		return Block.box(1.0D, 0.0D, 1.0D, 15.0D, 4.0D, 15.0D);
	}

	@Override
	public @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
		return Block.box(1.0D, 0.0D, 1.0D, 15.0D, 4.0D, 15.0D);
	}

	@Override
	public boolean isRandomlyTicking(BlockState state) {
		return true;
	}

	@Override
	public void randomTick(BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
		super.randomTick(state, level, pos, random);

		if (random.nextFloat() < 1.0F) {
			SoundEvent sound = switch (random.nextInt(6)) {
				case 0 -> BWGSounds.BIRD_AMBIENT.get();
				case 1 -> BWGSounds.BIRD_AMBIENT2.get();
				case 2 -> BWGSounds.BIRD_AMBIENT3.get();
				case 3 -> BWGSounds.BIRD_AMBIENT4.get();
				case 4 -> BWGSounds.BIRD_AMBIENT5.get();
				default -> BWGSounds.BIRD_AMBIENT6.get();
			};

			level.playSound(null, pos, sound, SoundSource.BLOCKS, 0.5F, 1.0F);
		}
	}

	@Override
	protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack stack, @NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hitResult) {
		if (stack.is(BWGItemTags.SHEARS) && !state.getValue(SHEARED)) {
			level.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
			if (!level.isClientSide()) {

				level.setBlockAndUpdate(pos, state.setValue(SHEARED, true));

				stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
				level.gameEvent(player, GameEvent.SHEAR, pos);
				player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
			}
			return ItemInteractionResult.sidedSuccess(level.isClientSide());
		}
		return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
	}

	@Override
	public void animateTick(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull RandomSource random) {
		if (state.getValue(SHEARED)) return;
		if (random.nextDouble() > 0.05) return;
		BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();

		mutableBlockPos.set(pos.getX() + random.nextInt(-3, 4), pos.getY() + random.nextInt(-1, 3), pos.getZ() + random.nextInt(-3, 4));
		if (!level.getBlockState(mutableBlockPos).isCollisionShapeFullBlock(level, mutableBlockPos)) {
			level.addParticle(
					BWGParticles.BIRD.get(),
					(double)mutableBlockPos.getX() + random.nextDouble(),
					(double)mutableBlockPos.getY() + random.nextDouble(),
					(double)mutableBlockPos.getZ() + random.nextDouble(),
					0.0,
					0.0,
					0.0
			);
		}
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(SHEARED);
	}
}

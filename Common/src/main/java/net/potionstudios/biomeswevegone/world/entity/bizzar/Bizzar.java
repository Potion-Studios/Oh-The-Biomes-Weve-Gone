package net.potionstudios.biomeswevegone.world.entity.bizzar;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.potionstudios.biomeswevegone.client.particle.BWGParticles;
import net.potionstudios.biomeswevegone.config.configs.BWGMobSpawnConfig;
import net.potionstudios.biomeswevegone.sounds.BWGSounds;
import net.potionstudios.biomeswevegone.tags.BWGBlockTags;
import net.potionstudios.biomeswevegone.tags.BWGItemTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;
import java.util.List;
import java.util.UUID;

public class Bizzar extends TamableAnimal implements NeutralMob, GeoEntity {
	private final AnimatableInstanceCache animatableInstanceCache = GeckoLibUtil.createInstanceCache(this);

	private static final RawAnimation SIT_IDLE_1 = RawAnimation.begin().thenLoop("sit_idle1");
	private static final RawAnimation SIT_IDLE_2 = RawAnimation.begin().thenLoop("sit_idle2");
	private static final RawAnimation SIT_IDLE_3 = RawAnimation.begin().thenLoop("sit_idle3");
	private static final RawAnimation IDLE_1 = RawAnimation.begin().then("idle1", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation IDLE_2 = RawAnimation.begin().then("idle2", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation IDLE_3 = RawAnimation.begin().then("idle3", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation IDLE_4 = RawAnimation.begin().then("idle4", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation IDLE_5 = RawAnimation.begin().then("idle5", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation IDLE_6 = RawAnimation.begin().then("idle6", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation HOP = RawAnimation.begin().then("hop", Animation.LoopType.PLAY_ONCE);
	private static final RawAnimation WALK = RawAnimation.begin().thenLoop("walk");
	private static final RawAnimation TWIRL = RawAnimation.begin().thenPlay("twirl_transin").thenLoop("twirl");
	private static final RawAnimation SUMMON = RawAnimation.begin().thenPlay("summon");

	private static final EntityDataAccessor<Byte> DATA_DYE_ID = SynchedEntityData.defineId(Bizzar.class, EntityDataSerializers.BYTE);
	private static final EntityDataAccessor<Boolean> DATA_COLOR_SET = SynchedEntityData.defineId(Bizzar.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> BLIZZARD = SynchedEntityData.defineId(Bizzar.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> BLIZZARD_COOLDOWN = SynchedEntityData.defineId(Bizzar.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> DATA_HOPPING = SynchedEntityData.defineId(Bizzar.class, EntityDataSerializers.BOOLEAN);

	/** Makes the take-off and landing of the hop animation match the timing in {@link BizzarMoveControl} */
	private static final double HOP_ANIMATION_SPEED = 0.65D;

	@Nullable private BizzarBlizzardGoal blizzardGoal;

	private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
	@Nullable
	private UUID persistentAngerTarget;

	public Bizzar(EntityType<? extends TamableAnimal> entityType, Level level) {
		super(entityType, level);
		this.moveControl = new BizzarMoveControl(this);
		this.xpReward = 6;
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(1, new FloatGoal(this));
		this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));

		this.blizzardGoal = new BizzarBlizzardGoal(this);
		this.goalSelector.addGoal(3, this.blizzardGoal);

		this.goalSelector.addGoal(4, new FollowOwnerGoal(this, 1.0F, 6.0F, 2.0F));
		this.goalSelector.addGoal(7, new BreedGoal(this, 1.0F));
		this.goalSelector.addGoal(8, new TemptGoal(this, 1.25D, this::isFood, false));
		this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 0.5F));
		this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));

		this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
		this.targetSelector.addGoal(3, new HurtByTargetGoal(this).setAlertOthers());
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
		super.defineSynchedData(builder);
		builder.define(DATA_DYE_ID, (byte) 0);
		builder.define(DATA_COLOR_SET, false);
		builder.define(BLIZZARD, false);
		builder.define(BLIZZARD_COOLDOWN, false);
		builder.define(DATA_HOPPING, false);
	}

	@Override
	public void addAdditionalSaveData(@NotNull CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		compound.putByte("Color", (byte)this.getColor().getId());
		compound.putBoolean("ColorSet", this.hasColorBeenSet());
	}

	@Override
	public void readAdditionalSaveData(@NotNull CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		this.setColor(DyeColor.byId(compound.getByte("Color")));
		this.entityData.set(DATA_COLOR_SET, compound.contains("ColorSet") ? compound.getBoolean("ColorSet") : this.getColor() != DyeColor.WHITE);
	}

	public static boolean checkBizzarSpawnRules(EntityType<? extends Bizzar> entity, LevelAccessor world, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
		return BWGMobSpawnConfig.INSTANCE.bizzar && world.getBlockState(pos.below()).is(BWGBlockTags.BIZZAR_SPAWNABLE_ON);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return TamableAnimal.createLivingAttributes().add(Attributes.FOLLOW_RANGE).add(Attributes.MOVEMENT_SPEED, 0.5);
	}

	public DyeColor getColor() {
		return DyeColor.byId(this.entityData.get(DATA_DYE_ID) & 15);
	}

	public void setColor(DyeColor dyeColor) {
		byte b = this.entityData.get(DATA_DYE_ID);
		this.entityData.set(DATA_DYE_ID, (byte)(b & 240 | dyeColor.getId() & 15));
		this.entityData.set(DATA_COLOR_SET, true);
	}

	public boolean hasColorBeenSet() {
		return this.entityData.get(DATA_COLOR_SET);
	}

	@Override
	public boolean isFood(@NotNull ItemStack stack) {
		return stack.is(BWGItemTags.BIZZAR_FOOD);
	}

	@Override
	public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
		ItemStack itemStack = player.getItemInHand(hand);
		if (itemStack.getItem() instanceof DyeItem dyeItem) {
			if (this.getColor() != dyeItem.getDyeColor() && this.isAlive() && ((this.isTame() && this.getOwner().is(player)) || !this.isTame())) {
				level().playSound(player, this, SoundEvents.DYE_USE, SoundSource.PLAYERS, 1.0f, 1.0f);
				if (!level().isClientSide()) {
					this.setColor(dyeItem.getDyeColor());
					itemStack.shrink(1);
				}
				return InteractionResult.sidedSuccess(level().isClientSide());
			}
		} else if (!isTame() && isFood(itemStack) && !this.isAngry()) {
			itemStack.consume(1, player);

			if (!this.level().isClientSide())
				this.tryToTame(player);

			return InteractionResult.sidedSuccess(this.level().isClientSide());
		}

		InteractionResult interactionResult = super.mobInteract(player, hand);

		if (!interactionResult.consumesAction() && this.isOwnedBy(player) && !isBlizzarding()) {
			this.setOrderedToSit(!this.isOrderedToSit());
			this.jumping = false;
			this.navigation.stop();
			this.setTarget(null);
			return InteractionResult.SUCCESS_NO_ITEM_USED;
		} else return interactionResult;
	}

	private void tryToTame(Player player) {
		if (this.random.nextInt(3) == 0) {
			this.tame(player);
			this.navigation.stop();
			this.setTarget(null);
			this.setOrderedToSit(true);
			this.level().broadcastEntityEvent(this, (byte)7);
		} else {
			this.level().broadcastEntityEvent(this, (byte)6);
		}
	}

	@Override
	public @Nullable AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob otherParent) {
		return null;
	}

	@Nullable
	@Override
	protected SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
		return BWGSounds.BIZZAR_HURT.get();
	}

	@Nullable
	@Override
	protected SoundEvent getDeathSound() {
		return BWGSounds.BIZZAR_DEATH.get();
	}

	@Nullable
	@Override
	protected SoundEvent getAmbientSound() {
		return getRandom().nextBoolean() ? BWGSounds.BIZZAR_AMBIENT.get() : BWGSounds.BIZZAR_AMBIENT2.get();
	}

	@Override
	public int getRemainingPersistentAngerTime() {
		return 0;
	}

	@Override
	public void setRemainingPersistentAngerTime(int remainingPersistentAngerTime) {

	}

	@Override
	public @Nullable UUID getPersistentAngerTarget() {
		return this.persistentAngerTarget;
	}

	@Override
	public void setPersistentAngerTarget(@Nullable UUID persistentAngerTarget) {
		this.persistentAngerTarget = persistentAngerTarget;
	}

	@Override
	public void startPersistentAngerTimer() {
		this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.getRandom()));
	}

	@Override
	public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
		controllers.add(new AnimationController<GeoAnimatable>(
				this, "controller", 0, this::predicate).triggerableAnim("summon", SUMMON)
				.setAnimationSpeedHandler(animatable -> this.isHopping() ? HOP_ANIMATION_SPEED : 1.0D));
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {
		return animatableInstanceCache;
	}

	private <E extends GeoAnimatable> PlayState predicate(@NotNull AnimationState<E> event) {
		if (this.isBlizzarding())
			return event.setAndContinue(TWIRL);

		AnimationController<E> controller = event.getController();
		RawAnimation currentAnimation = controller.getCurrentRawAnimation();

		boolean finished = controller.hasAnimationFinished() || currentAnimation == null;

		// Sitting animations
		if (this.isInSittingPose()) {
			if (finished || (
					!currentAnimation.equals(SIT_IDLE_1) &&
							!currentAnimation.equals(SIT_IDLE_2) &&
							!currentAnimation.equals(SIT_IDLE_3)
			)) {
				return switch (this.getRandom().nextInt(25)) {
					case 1, 2, 3, 4, 5 -> event.setAndContinue(SIT_IDLE_3);
					case 11, 12, 13, 14, 15 -> event.setAndContinue(SIT_IDLE_2);
					default -> event.setAndContinue(SIT_IDLE_1);
				};
			}

			return PlayState.CONTINUE;
		}

		// Hopping
		if (this.isHopping())
			return event.setAndContinue(HOP);

		// Walking
		if (event.isMoving())
			return event.setAndContinue(WALK);

		// Standing idle animations
		if (finished || (
				!currentAnimation.equals(IDLE_1) &&
						!currentAnimation.equals(IDLE_2) &&
						!currentAnimation.equals(IDLE_3) &&
						!currentAnimation.equals(IDLE_4) &&
						!currentAnimation.equals(IDLE_5) &&
						!currentAnimation.equals(IDLE_6)
		)) {
			return switch (this.getRandom().nextInt(50)) {
				case 0 -> event.setAndContinue(IDLE_6);
				case 1, 2, 3, 4, 5 -> event.setAndContinue(IDLE_5);
				case 6, 7, 8, 9, 10 -> event.setAndContinue(IDLE_4);
				case 11, 12, 13, 14, 15 -> event.setAndContinue(IDLE_3);
				case 16, 17, 18, 19, 20 -> event.setAndContinue(IDLE_2);
				default -> event.setAndContinue(IDLE_1);
			};
		}

		return PlayState.CONTINUE;
	}

	@Override
	public void tryToTeleportToOwner() {
		double oldX = this.getX();
		double oldY = this.getY();
		double oldZ = this.getZ();

		super.tryToTeleportToOwner();

		// Only trigger if the teleport actually succeeded.
		if (this.distanceToSqr(oldX, oldY, oldZ) > 1.0D) {
			((BizzarMoveControl)this.moveControl).stopHop();
			this.setDeltaMovement(Vec3.ZERO);
			this.triggerAnim("controller", "summon");
		}
	}

	public boolean isBlizzardOnCooldown() {
		return this.entityData.get(BLIZZARD_COOLDOWN);
	}

	public void setBlizzardOnCooldown(boolean cooldown) {
		this.entityData.set(BLIZZARD_COOLDOWN, cooldown);
	}

	public boolean isBlizzarding() {
		return this.entityData.get(BLIZZARD);
	}

	public void setBlizzarding(boolean blizzarding) {
		this.entityData.set(BLIZZARD, blizzarding);
	}

	public boolean isHopping() {
		return this.entityData.get(DATA_HOPPING);
	}

	public void setHopping(boolean hopping) {
		this.entityData.set(DATA_HOPPING, hopping);
	}

	private void freezeWaterAround() {
		int radius = 4;
		BlockPos center = this.blockPosition();
		for (BlockPos pos : BlockPos.betweenClosed(center.offset(-radius, -1, -radius), center.offset(radius, -1, radius)))
			if (pos.closerToCenterThan(this.position(), radius)
					&& this.level().getBlockState(pos).is(Blocks.WATER)
					&& this.level().getBlockState(pos.above()).isAir()
					&& this.level().isUnobstructed(Blocks.FROSTED_ICE.defaultBlockState(), pos, CollisionContext.empty()))
				this.level().setBlockAndUpdate(pos, Blocks.FROSTED_ICE.defaultBlockState());
	}

	@Override
	public void tick() {
		super.tick();

		if (!this.level().isClientSide()) {
			if (this.onGround() && this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-6D)
				this.freezeWaterAround();
		}

		// Blizzard cooldown particles
		if (this.level().isClientSide() && this.isBlizzardOnCooldown()) {
			if (this.random.nextInt(12) == 0) {
				this.level().addParticle(
						ParticleTypes.END_ROD,
						this.getX() + (this.random.nextDouble() - 0.5D) * 0.2D,
						this.getY() + this.getBbHeight() + 0.15D,
						this.getZ() + (this.random.nextDouble() - 0.5D) * 0.2D,
						0.0D,
						0.015D,
						0.0D
				);
			}
		}

		// Blizzard attack particles
		if (this.level().isClientSide() && this.isBlizzarding()) {
			AABB area = this.getBoundingBox().inflate(9.0D);
			double minX = area.minX;
			double maxX = area.maxX;
			double minY = this.getY();
			double maxY = this.getY() + 9.0D;
			double minZ = area.minZ;
			double maxZ = area.maxZ;

			for (int i = 0; i < 9; i++) {
				double x = minX + this.random.nextDouble() * (maxX - minX);
				double y = minY + this.random.nextDouble() * (maxY - minY);
				double z = minZ + this.random.nextDouble() * (maxZ - minZ);

				double velocityX = (this.random.nextDouble() - 0.5D) * 0.7D;
				double velocityY = -0.1D - (this.random.nextDouble() * 0.12D);
				double velocityZ = (this.random.nextDouble() - 0.5D) * 0.7D;

				this.level().addParticle(
						BWGParticles.BOREALIS_GLINT.get(),
						x, y, z,
						velocityX, velocityY, velocityZ
				);

				if (i % 3 == 0) {
					this.level().addParticle(
							BWGParticles.WHITE_ALLIUM_POLLEN.get(),
							x, y, z,
							velocityX * 0.5D, -0.02D, velocityZ * 0.5D
					);
				}
			}
		}
	}

	@Override
	protected float tickHeadTurn(float yRot, float animStep) {
		// Already turn while crouching, the body would only follow once it moves otherwise
		if (this.isHopping()) {
			this.yBodyRot = this.getYRot();
			return animStep;
		}

		return super.tickHeadTurn(yRot, animStep);
	}

	private void facePoint(double x, double z) {
		this.setYRot((float)(Mth.atan2(z - this.getZ(), x - this.getX()) * 180.0F / (float)Math.PI) - 90.0F);
	}

	@Override
	public boolean isPushable() {
		// There is no friction during a hop, others would push it way off its course
		return super.isPushable() && !this.isHopping();
	}

	@Override
	public boolean hurt(@NotNull DamageSource source, float amount) {
		boolean hurt = super.hurt(source, amount);
		// The knockback would never slow down in the middle of a hop
		if (hurt && !this.level().isClientSide())
			((BizzarMoveControl)this.moveControl).stopHop();
		return hurt;
	}

	@Override
	protected int calculateFallDamage(float fallDistance, float damageMultiplier) {
		// Same as the Frog, its own hops shouldn't hurt it
		return super.calculateFallDamage(fallDistance, damageMultiplier) - 5;
	}

	@Override
	public boolean isAlliedTo(@NotNull Entity entity) {
		return entity instanceof Bizzar || super.isAlliedTo(entity);
	}

	/**
	 * Walks half of the time and spends the other half hopping along the path.
	 * A hop works like the long jump of a Frog, it crouches, flies in an arc without any friction and stops where it lands.
	 */
	private static class BizzarMoveControl extends MoveControl {
		private static final int CROUCH_TICKS = 9;
		/** The same for every hop to stay in sync with the animation, long enough to take off about as steep as a Frog */
		private static final int AIR_TICKS = 15;
		private static final int LAND_TICKS = 8;
		private static final int REST_TICKS = 4;
		private static final int HOP_TICKS = CROUCH_TICKS + AIR_TICKS + LAND_TICKS;
		private static final int RETRY_TICKS = 10;
		private static final double MIN_HOP_DISTANCE = 1.5D;
		private static final double MAX_HOP_DISTANCE = 4.5D;
		private static final double MAX_HOP_HEIGHT = 2.0D;

		private final Bizzar bizzar;
		private Vec3 landing = Vec3.ZERO;
		/** Remaining time of the current hop, not counting the time in the air */
		private int hopTicks;
		/** Remaining time in the air until it stops waiting for the landing */
		private int airTicks;
		/** Remaining time to walk until the next hop, negative if there was no room to hop when it was over */
		private int walkTicks;

		private BizzarMoveControl(Bizzar bizzar) {
			super(bizzar);
			this.bizzar = bizzar;
		}

		@Override
		public void tick() {
			if (this.bizzar.isBlizzarding())
				this.stopHop();
			else if (this.hopTicks > 0)
				this.tickHop();
			else if (this.operation == Operation.WAIT || --this.walkTicks > 0 || this.walkTicks % RETRY_TICKS != 0 || !this.startHop()) {
				super.tick();
				return;
			}

			this.bizzar.setSpeed(0.0F);
			this.operation = Operation.WAIT;
		}

		private boolean canHop() {
			return this.bizzar.onGround() && !this.bizzar.isInLiquid() && !this.bizzar.isPassenger() && !this.bizzar.isOrderedToSit();
		}

		/** Starts hopping to the farthest point of the path that is in reach */
		private boolean startHop() {
			Path path = this.bizzar.getNavigation().getPath();
			// Can't take off from inside of something that slows it down, like a berry bush
			if (path == null || !this.canHop() || this.bizzar.stuckSpeedMultiplier.lengthSqr() > 0.0D)
				return false;

			for (int i = path.getNodeCount() - 1; i >= path.getNextNodeIndex(); i--) {
				Vec3 pos = path.getEntityPosAtNode(this.bizzar, i);
				Vec3 landing = new Vec3(pos.x, WalkNodeEvaluator.getFloorLevel(this.bizzar.level(), path.getNodePos(i)), pos.z);
				if (path.getNode(i).type == PathType.WALKABLE && this.canReach(landing)) {
					this.landing = landing;
					this.hopTicks = CROUCH_TICKS + LAND_TICKS + REST_TICKS;
					// As long as a hop on average, walking for too long before counts towards it
					this.walkTicks = Math.max(this.walkTicks, -HOP_TICKS * 2) + this.bizzar.getRandom().nextInt(HOP_TICKS * 2);
					this.bizzar.facePoint(landing.x, landing.z);
					this.bizzar.setDeltaMovement(0.0D, this.bizzar.getDeltaMovement().y, 0.0D);
					this.bizzar.setHopping(true);
					return true;
				}
			}

			return false;
		}

		private void tickHop() {
			if (this.bizzar.shouldDiscardFriction()) {
				// Still in the air
				if (!this.bizzar.onGround() && !this.bizzar.isInLiquid() && !this.bizzar.isPassenger() && --this.airTicks > 0)
					return;
				this.land();
			} else if (!this.canHop()) {
				this.stopHop();
				return;
			}

			if (--this.hopTicks == LAND_TICKS + REST_TICKS)
				this.leap();
			else if (this.hopTicks == REST_TICKS)
				this.bizzar.setHopping(false);
		}

		private void leap() {
			this.airTicks = AIR_TICKS * 2;
			this.bizzar.setDiscardFriction(true);
			this.bizzar.setDeltaMovement(this.getLeap(this.landing));
			this.bizzar.hasImpulse = true;
		}

		private void land() {
			this.bizzar.setDiscardFriction(false);
			this.bizzar.setDeltaMovement(this.bizzar.getDeltaMovement().multiply(0.1D, 1.0D, 0.1D));

			// Don't go back for the part of the path that it jumped over
			Path path = this.bizzar.getNavigation().getPath();
			if (path == null)
				return;

			for (int i = path.getNodeCount() - 1; i > path.getNextNodeIndex(); i--)
				if (path.getNodePos(i).closerToCenterThan(this.bizzar.position(), 1.0D)) {
					path.setNextNodeIndex(i);
					return;
				}
		}

		private void stopHop() {
			this.hopTicks = 0;
			this.bizzar.setDiscardFriction(false);
			this.bizzar.setHopping(false);
		}

		/** The movement it has to take off with to be at the landing spot after {@link #AIR_TICKS} */
		private Vec3 getLeap(Vec3 landing) {
			Vec3 offset = landing.subtract(this.bizzar.position());
			// Aims a bit below the surface to make sure that it touches the ground in the last tick
			double y = (offset.y - 0.1D) / AIR_TICKS + this.bizzar.getGravity() * (AIR_TICKS - 1) / 2.0D;
			return new Vec3(offset.x / AIR_TICKS, y, offset.z / AIR_TICKS);
		}

		private boolean canReach(Vec3 landing) {
			Vec3 offset = landing.subtract(this.bizzar.position());
			double distance = offset.horizontalDistance();
			if (distance < MIN_HOP_DISTANCE || distance > MAX_HOP_DISTANCE || Math.abs(offset.y) > MAX_HOP_HEIGHT)
				return false;

			Vec3 movement = this.getLeap(landing);
			AABB box = this.bizzar.getBoundingBox();
			for (int i = 1; i < AIR_TICKS; i++) {
				// Entities move vertically first, it would get caught on edges if this didn't do the same
				box = box.move(0.0D, movement.y, 0.0D);
				if (!this.bizzar.level().noCollision(this.bizzar, box.expandTowards(movement.x, 0.0D, movement.z)))
					return false;
				box = box.move(movement.x, 0.0D, movement.z);
				movement = movement.subtract(0.0D, this.bizzar.getGravity(), 0.0D);
			}

			return true;
		}
	}

	private static class BizzarBlizzardGoal extends Goal {
		private final Bizzar bizzar;
		private int activeTicks = 0;
		private int cooldownTicks = 0;
		private int breezeSoundTimer = 0;
		private static final SoundEvent[] BLIZZARD_SOUNDS = {
				SoundEvents.BREEZE_IDLE_GROUND,
				SoundEvents.BREEZE_WHIRL
		};

		private BizzarBlizzardGoal(Bizzar bizzar) {
			this.bizzar = bizzar;
			this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
		}

		public boolean isOnCooldown() {
			return this.cooldownTicks > 0;
		}

		@Override
		public boolean canUse() {
			if (this.cooldownTicks > 0) {
				this.cooldownTicks--;

				if (this.cooldownTicks == 0)
					this.bizzar.setBlizzardOnCooldown(false);

				return false;
			}

			if (this.bizzar.isOrderedToSit())
				return false;

			return !getNearbyHostiles().isEmpty();
		}

		@Override
		public boolean canContinueToUse() {
			return this.activeTicks < 300 && !getNearbyHostiles().isEmpty();
		}

		@Override
		public void start() {
			this.activeTicks = 0;
			this.breezeSoundTimer = 20 + this.bizzar.getRandom().nextInt(21);

			this.bizzar.setBlizzarding(true);
			this.bizzar.getNavigation().stop();
			this.bizzar.setDeltaMovement(0.0D, this.bizzar.getDeltaMovement().y, 0.0D);
			this.bizzar.setJumping(false);
			this.bizzar.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300, 1, false, false, true));
			this.bizzar.playSound(BWGSounds.BIZZAR_BLIZZARD_START.get(), 1.0F, 1.0F);
			this.bizzar.playSound(BWGSounds.BIZZAR_BLIZZARD.get(), 1.5F, 1.0F);
		}

		@Override
		public void tick() {
			activeTicks++;

			// Occasional random breeze sound
			if (--this.breezeSoundTimer <= 0) {
				SoundEvent sound = BLIZZARD_SOUNDS[
						this.bizzar.getRandom().nextInt(BLIZZARD_SOUNDS.length)
						];

				this.bizzar.level().playSound(
						null,
						this.bizzar.blockPosition(),
						sound,
						SoundSource.AMBIENT,
						0.75F,
						0.85F + this.bizzar.getRandom().nextFloat() * 0.3F
				);

				this.breezeSoundTimer = 100 + this.bizzar.getRandom().nextInt(201);
			}

			for (Monster hostile : getNearbyHostiles()) {
				if (hostile.canFreeze()) {
					int required = hostile.getTicksRequiredToFreeze();
					hostile.setTicksFrozen(required + 4);
				}
			}
		}

		@Override
		public void stop() {
			this.activeTicks = 0;
			this.cooldownTicks = 500;

			this.bizzar.setBlizzarding(false);
			this.bizzar.setBlizzardOnCooldown(true);

			this.bizzar.removeEffect(MobEffects.DAMAGE_RESISTANCE);
		}

		private List<Monster> getNearbyHostiles() {
			AABB searchBox = this.bizzar.getBoundingBox().inflate(9.0D);
			return this.bizzar.level().getEntitiesOfClass(Monster.class, searchBox,
					hostile -> EntitySelector.NO_SPECTATORS.test(hostile)
							&& this.bizzar.getSensing().hasLineOfSight(hostile));
		}
	}
}

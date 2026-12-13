package net.potionstudios.biomeswevegone.world.entity.projectile;

import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.potionstudios.biomeswevegone.world.entity.BWGEntityType;
import net.potionstudios.biomeswevegone.world.item.BWGItems;
import net.potionstudios.biomeswevegone.world.item.custom.FrostedAmberBottleItem;
import org.jetbrains.annotations.NotNull;

public class ThrownFrostAmberBottle extends ThrowableItemProjectile {
	private static final double EFFECT_RADIUS = 4.0D;
	private static final double EFFECT_RADIUS_SQUARED = EFFECT_RADIUS * EFFECT_RADIUS;
	private static final int ICE_PARTICLE_COLOR = 0xADD8E6;

	public ThrownFrostAmberBottle(EntityType<? extends ThrownFrostAmberBottle> entityType, Level level) {
		super(entityType, level);
	}

	public ThrownFrostAmberBottle(Level level, LivingEntity owner) {
		super(BWGEntityType.FROST_AMBER_BOTTLE.get(), owner, level);
	}

	public ThrownFrostAmberBottle(Level level, double x, double y, double z) {
		super(BWGEntityType.FROST_AMBER_BOTTLE.get(), x, y, z, level);
	}

	@Override
	protected @NotNull Item getDefaultItem() {
		return BWGItems.FROST_AMBER_BOTTLE.get();
	}

	@Override
	protected void onHit(@NotNull HitResult hitResult) {
		Vec3 impactPosition = this.position();
		super.onHit(hitResult);
		if (this.level() instanceof ServerLevel serverLevel) {
			this.level().levelEvent(2002, this.blockPosition(), ICE_PARTICLE_COLOR);
			spawnLingeringParticles(serverLevel, impactPosition);
			AABB effectArea = new AABB(impactPosition, impactPosition).inflate(EFFECT_RADIUS);
			for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, effectArea, entity -> entity.distanceToSqr(impactPosition) <= EFFECT_RADIUS_SQUARED)) {
				if (!entity.getType().is(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES)) {
					FrostedAmberBottleItem.applyEffects(entity);
					entity.hurt(this.level().damageSources().magic(), 6.0F);
				}
			}
			this.discard();
		}
	}

	private void spawnLingeringParticles(ServerLevel level, Vec3 position) {
		ColorParticleOption particle = ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, ICE_PARTICLE_COLOR);
		for (int i = 0; i < 128; i++) {
			double angle = this.random.nextDouble() * Math.PI * 2.0D;
			double distance = Math.sqrt(this.random.nextDouble()) * EFFECT_RADIUS;
			double x = position.x() + Math.cos(angle) * distance;
			double y = position.y() + 0.1D + this.random.nextDouble() * 0.5D;
			double z = position.z() + Math.sin(angle) * distance;
			level.sendParticles(particle, x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
		}
	}
}
